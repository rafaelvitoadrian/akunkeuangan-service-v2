package com.vito.akunkeuangan.service.transaksikeuangan;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.jms.ConnectionFactory;
import javax.jms.Destination;

import com.vito.akunkeuangan.service.transaksikeuangan.listener.TKUpdateNotificationListener;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.listener.DefaultMessageListenerContainer;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TKUpdateNotificationManager {

    private static final Logger log =
            LoggerFactory.getLogger(TKUpdateNotificationManager.class);

    private final ConnectionFactory connectionFactory;
    private final TKUpdateNotificationListener listener;
    private final Destination siUpdateNotificationsQueue;

    private DefaultMessageListenerContainer container;
    private volatile boolean active = false;
    @PostConstruct
    public void init(){
        activate();
    }
    public synchronized void activate() {
        if (active) {
            log.warn("Trying to activate already started TKUpdateNotificationListener");
            return;
        }

        try {
            container = new DefaultMessageListenerContainer();
            container.setConnectionFactory(connectionFactory);
            container.setDestination(siUpdateNotificationsQueue);
            container.setMessageListener(listener);
            container.afterPropertiesSet();
            container.start();

            active = true;
            log.info("SI Update Notification listener activated");
        } catch (Exception e) {
            log.error("Listener did not initialize properly", e);
            active = false;
        }
    }

    public synchronized void deactivate() {
        if (!active) {
            log.warn("Trying to deactivate inactive listener");
            return;
        }

        try {
            container.stop();
            container.shutdown();
            log.info("SI Update Notification listener deactivated");
        } catch (Exception e) {
            log.error("Error while shutting down listener", e);
        }

        active = false;
    }

    public boolean isActive() {
        return active;
    }

    @PreDestroy
    public void shutdown() {
        deactivate();
    }
}
