package com.vito.akunkeuangan.service.transaksikeuangan;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;
import javax.jms.Session;

import com.vito.akunkeuangan.service.transaksikeuangan.listener.TKUpdateNotificationListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.listener.DefaultMessageListenerContainer;
import org.springframework.stereotype.Service;
import org.springframework.util.ErrorHandler;

@Service
public class TKUpdateNotificationManager {

    private static final Logger log =
            LoggerFactory.getLogger(TKUpdateNotificationManager.class);

    private final ConnectionFactory connectionFactory;
    private final TKUpdateNotificationListener listener;
    private final Destination siUpdateNotificationsQueue;

    private final int concurrentConsumers;
    private final int maxConcurrentConsumers;
    private final long recoveryIntervalMs;

    private DefaultMessageListenerContainer container;
    private volatile boolean active = false;

    public TKUpdateNotificationManager(
            @Qualifier("jmsConnectionFactory") ConnectionFactory connectionFactory,
            TKUpdateNotificationListener listener,
            Destination siUpdateNotificationsQueue,
            @Value("${jms.si-listener.concurrency:2}") int concurrentConsumers,
            @Value("${jms.si-listener.max-concurrency:8}") int maxConcurrentConsumers,
            @Value("${jms.si-listener.recovery-interval-ms:5000}") long recoveryIntervalMs) {
        this.connectionFactory = connectionFactory;
        this.listener = listener;
        this.siUpdateNotificationsQueue = siUpdateNotificationsQueue;
        this.concurrentConsumers = concurrentConsumers;
        this.maxConcurrentConsumers = maxConcurrentConsumers;
        this.recoveryIntervalMs = recoveryIntervalMs;
    }

    @PostConstruct
    public void init(){
        activate();
    }

    public synchronized void activate() {
        if (active) {
            log.warn("Trying to activate already started TKUpdateNotificationListener");
            return;
        }

        DefaultMessageListenerContainer newContainer = null;
        try {
            newContainer = new DefaultMessageListenerContainer();
            newContainer.setConnectionFactory(connectionFactory);
            newContainer.setDestination(siUpdateNotificationsQueue);
            newContainer.setMessageListener(listener);

            newContainer.setConcurrentConsumers(concurrentConsumers);
            newContainer.setMaxConcurrentConsumers(maxConcurrentConsumers);
            newContainer.setSessionTransacted(false);
            newContainer.setSessionAcknowledgeMode(Session.AUTO_ACKNOWLEDGE);

            newContainer.setRecoveryInterval(recoveryIntervalMs);
            newContainer.setErrorHandler(new ErrorHandler() {
                @Override
                public void handleError(Throwable t) {
                    log.error("SI update notification listener failed to process a message", t);
                }
            });

            newContainer.afterPropertiesSet();
            newContainer.start();

            container = newContainer;
            active = true;
            log.info("SI Update Notification listener activated (consumers={}..{})",
                    concurrentConsumers, maxConcurrentConsumers);
        } catch (Exception e) {
            log.error("Listener did not initialize properly", e);
            active = false;
            // Never leak a half-started container.
            if (newContainer != null) {
                try {
                    newContainer.shutdown();
                } catch (Exception shutdownError) {
                    log.debug("Error shutting down failed listener container", shutdownError);
                }
            }
            container = null;
        }
    }

    public synchronized void deactivate() {
        if (!active) {
            log.warn("Trying to deactivate inactive listener");
            return;
        }

        try {
            if (container != null) {
                container.stop();
                container.shutdown();
            }
            log.info("SI Update Notification listener deactivated");
        } catch (Exception e) {
            log.error("Error while shutting down listener", e);
        } finally {
            container = null;
            active = false;
        }
    }

    public boolean isActive() {
        return active;
    }

    @PreDestroy
    public void shutdown() {
        deactivate();
    }
}