package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.transaksikeuangan.SIUpdateNotification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessagePostProcessor;
import org.springframework.stereotype.Service;

import javax.jms.DeliveryMode;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SIUpdateNotificationPoster {

    private static final Logger log =
            LoggerFactory.getLogger(SIUpdateNotificationPoster.class);

    private static final AtomicLong sequenceNumber = new AtomicLong(0L);

    private static final int MAX_SEND_ATTEMPTS = 3;
    private static final long SEND_RETRY_BACKOFF_MS = 250L;

    private final JmsTemplate jmsTemplate;

    public SIUpdateNotificationPoster(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void post(TransaksiKeuanganPO entry) {
        SIUpdateNotification notification = SIUpdateNotification.from(entry);
        MessagePostProcessor processor = message -> {
            message.setJMSDeliveryMode(DeliveryMode.NON_PERSISTENT);
            message.setLongProperty(
                    "SequenceNumber",
                    sequenceNumber.getAndIncrement()
            );
            return message;
        };

        for (int attempt = 1; attempt <= MAX_SEND_ATTEMPTS; attempt++) {
            try {
                jmsTemplate.convertAndSend("siUpdateNotifications", notification, processor);
                return;
            } catch (Exception e) {
                if (attempt == MAX_SEND_ATTEMPTS) {
                    log.error("Failed to post SI update notification for internalreference={} after {} attempts",
                            entry.getInternalreference(), MAX_SEND_ATTEMPTS, e);
                    return;
                }

                log.warn("Failed to post SI update notification for internalreference={} (attempt {}/{}): {}",
                        entry.getInternalreference(), attempt, MAX_SEND_ATTEMPTS, e.getMessage());
                sleepQuietly(SEND_RETRY_BACKOFF_MS * attempt);
            }
        }
    }

    private static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
