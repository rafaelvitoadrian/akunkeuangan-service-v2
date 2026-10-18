package com.vito.akunkeuangan.config;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.Message;
import javax.jms.Session;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.RedeliveryPolicy;
import org.apache.activemq.command.ActiveMQQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.connection.CachingConnectionFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.util.ErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

/**
 * Central JMS wiring.
 *
 * <p>Historically this class had its {@code ConnectionFactory}/{@code JmsTemplate} beans commented
 * out, so Spring Boot's auto-configured (uncached) factory was used while
 * {@link com.vito.akunkeuangan.audit.repository.sql.AuditEventRepositorySql} still opened and closed
 * a brand new broker connection for every single audit entry. Under load that produced thousands of
 * short lived TCP connections per minute, which is exactly what shows up as "Socket closed" /
 * "Connection reset" while sending, and eventually exhausts ephemeral ports on the host.
 *
 * <p>Everything JMS related is now declared here:
 * <ul>
 *   <li>one shared {@link CachingConnectionFactory} per connection factory so sessions and producers
 *       are reused instead of being re-opened per message,</li>
 *   <li>synchronous sends, so a dead socket surfaces as an exception to the caller instead of being
 *       silently dropped in the transport buffer ({@code jms.useAsyncSend=true} swallowed them),</li>
 *   <li>bounded failover reconnect so a broker hiccup does not turn into a reconnect storm.</li>
 * </ul>
 */
@Configuration
public class JmsConfig {

    private static final Logger log = LoggerFactory.getLogger(JmsConfig.class);

    @Bean
    public Destination siUpdateNotificationsQueue() {
        return new ActiveMQQueue("siUpdateNotifications");
    }

    /**
     * Primary broker connection factory. Replaces the Spring Boot auto-configured one so the pool
     * settings below are actually honoured.
     */
    @Bean
    @Primary
    public ConnectionFactory jmsConnectionFactory(
            @Value("${spring.activemq.broker-url}") String brokerUrl,
            @Value("${spring.activemq.user}") String user,
            @Value("${spring.activemq.password}") String password,
            @Value("${spring.activemq.packages.trusted:}") String trustedPackages,
            @Value("${jms.session-cache-size:200}") int sessionCacheSize,
            @Value("${jms.send-timeout:10000}") int sendTimeout,
            @Value("${jms.close-timeout:5000}") int closeTimeout,
            @Value("${jms.connect-timeout:5000}") int connectTimeout) {

        ActiveMQConnectionFactory target =
                createActiveMqFactory(brokerUrl, user, password, trustedPackages, sendTimeout, closeTimeout, connectTimeout);
        return cacheConnectionFactory(target, sessionCacheSize);
    }

    @Bean
    public JmsTemplate jmsTemplate(ConnectionFactory jmsConnectionFactory,
                                   @Value("${jms.receive-timeout:10000}") long receiveTimeout) {
        JmsTemplate template = new JmsTemplate(jmsConnectionFactory);
        // Explicit QoS keeps the producer consistent across destinations.
        template.setExplicitQosEnabled(true);
        template.setDeliveryPersistent(true);
        template.setPriority(Message.DEFAULT_PRIORITY);
        template.setTimeToLive(Message.DEFAULT_TIME_TO_LIVE);
        template.setSessionTransacted(false);
        template.setSessionAcknowledgeMode(Session.AUTO_ACKNOWLEDGE);
        template.setReceiveTimeout(receiveTimeout);
        return template;
    }

    @Bean
    public DefaultJmsListenerContainerFactory jmsListenerContainerFactory(
            ConnectionFactory jmsConnectionFactory,
            @Value("${jms.listener.concurrency:1-10}") String concurrency) {
        DefaultJmsListenerContainerFactory factory = new DefaultJmsListenerContainerFactory();
        factory.setConnectionFactory(jmsConnectionFactory);
        factory.setConcurrency(concurrency);
        factory.setSessionTransacted(false);
        factory.setSessionAcknowledgeMode(Session.AUTO_ACKNOWLEDGE);
        factory.setErrorHandler(new LoggingErrorHandler());
        // Bounded exponential-free backoff: the container keeps retrying without spinning.
        factory.setBackOff(new FixedBackOff(5000L, FixedBackOff.UNLIMITED_ATTEMPTS));
        return factory;
    }

    /**
     * Builds an {@link ActiveMQConnectionFactory} with transport/reconnect tuning and safe defaults.
     * Shared by the main and the audit connection factory so both behave identically.
     */
    public static ActiveMQConnectionFactory createActiveMqFactory(String brokerUrl,
                                                                   String user,
                                                                   String password,
                                                                   String trustedPackages,
                                                                   int sendTimeout,
                                                                   int closeTimeout,
                                                                   int connectTimeout) {
        ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory(brokerUrl);

        if (user != null && !user.isEmpty()) {
            factory.setUserName(user);
        }
        if (password != null && !password.isEmpty()) {
            factory.setPassword(password);
        }

        factory.setTrustedPackages(parseTrustedPackages(trustedPackages));

        // An async send hands the write to a background task and returns before the broker has
        // acknowledged anything. When the socket dies the message is lost and the failure only shows
        // up later as an unrelated "Socket closed". Send synchronously - the pooled sessions keep
        // throughput high enough.
        factory.setUseAsyncSend(false);
        factory.setAlwaysSessionAsync(false);

        // Fail fast on a dead socket rather than blocking the caller forever.
        factory.setSendTimeout(sendTimeout);
        factory.setCloseTimeout(closeTimeout);
        factory.setConnectResponseTimeout(connectTimeout);

        RedeliveryPolicy redeliveryPolicy = new RedeliveryPolicy();
        redeliveryPolicy.setMaximumRedeliveries(6);
        redeliveryPolicy.setInitialRedeliveryDelay(1000L);
        redeliveryPolicy.setRedeliveryDelay(1000L);
        redeliveryPolicy.setUseExponentialBackOff(true);
        redeliveryPolicy.setBackOffMultiplier(2.0);
        factory.setRedeliveryPolicy(redeliveryPolicy);

        return factory;
    }

    /**
     * Wraps the target factory in a {@link CachingConnectionFactory}: one shared connection with a
     * cache of sessions/producers instead of one connection per message.
     */
    public static CachingConnectionFactory cacheConnectionFactory(ActiveMQConnectionFactory target,
                                                                  int sessionCacheSize) {
        CachingConnectionFactory caching = new CachingConnectionFactory(target);
        caching.setSessionCacheSize(sessionCacheSize);
        caching.setCacheProducers(true);
        caching.setCacheConsumers(false);
        caching.setReconnectOnException(true);
        log.info("JMS connection factory configured (broker={}, sessionCacheSize={}, asyncSend=false)",
                target.getBrokerURL(), sessionCacheSize);
        return caching;
    }

    static List<String> parseTrustedPackages(String trustedPackages) {
        if (trustedPackages == null || trustedPackages.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.stream(trustedPackages.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }

    private static final class LoggingErrorHandler implements ErrorHandler {

        private static final Logger handlerLog = LoggerFactory.getLogger(LoggingErrorHandler.class);

        @Override
        public void handleError(Throwable t) {
            handlerLog.error("JMS listener failed to process a message", t);
        }
    }
}