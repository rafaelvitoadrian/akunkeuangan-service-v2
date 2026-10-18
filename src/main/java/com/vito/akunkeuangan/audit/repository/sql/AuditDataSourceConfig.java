package com.vito.akunkeuangan.audit.repository.sql;

import com.vito.akunkeuangan.config.JmsConfig;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.command.ActiveMQQueue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.connection.CachingConnectionFactory;

import javax.jms.ConnectionFactory;
import javax.jms.Queue;
import javax.sql.DataSource;

@Configuration
public class AuditDataSourceConfig {

    private static final Logger log = LoggerFactory.getLogger(AuditDataSourceConfig.class);

    // DataSource
    @Bean
    @AuditEventDataSource
    @ConfigurationProperties(prefix = "audit.datasource")
    public DataSource auditDataSource() {
        return DataSourceBuilder.create()
                .type(com.zaxxer.hikari.HikariDataSource.class)
                .build();
    }

    /**
     * JMS connection factory used for the audit fallback queue.
     *
     * <p>Previously this returned a bare {@link ActiveMQConnectionFactory}, so every audit entry that
     * needed to be queued opened a new TCP connection, started it, sent, and closed it again. Under
     * load that churn (open/close per message) is what exhausted sockets and produced intermittent
     * "Socket closed" failures. It is now wrapped in a {@link CachingConnectionFactory} so the
     * connection and its sessions are reused.
     */
    @Bean
    @AuditEventDataSource
    public ConnectionFactory connectionFactory(
            @Value("${spring.activemq.broker-url}") String brokerUrl,
            @Value("${spring.activemq.user}") String user,
            @Value("${spring.activemq.password}") String password,
            @Value("${spring.activemq.packages.trusted:}") String trustedPackages,
            @Value("${jms.session-cache-size:200}") int sessionCacheSize,
            @Value("${jms.send-timeout:10000}") int sendTimeout,
            @Value("${jms.close-timeout:5000}") int closeTimeout,
            @Value("${jms.connect-timeout:5000}") int connectTimeout
    ) {
        ActiveMQConnectionFactory target = JmsConfig.createActiveMqFactory(
                brokerUrl, user, password, trustedPackages, sendTimeout, closeTimeout, connectTimeout);
        CachingConnectionFactory caching = JmsConfig.cacheConnectionFactory(target, sessionCacheSize);
        log.info("Audit JMS connection factory configured (broker={})", brokerUrl);
        return caching;
    }

    // Queue
    @Bean
    @AuditEventQueue
    public Queue auditQueue() {
        return new ActiveMQQueue("auditEventQueue");
    }
}