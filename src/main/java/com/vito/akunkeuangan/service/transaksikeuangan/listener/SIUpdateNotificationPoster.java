package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessagePostProcessor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.jms.DeliveryMode;
import javax.jms.JMSException;
import javax.jms.Message;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SIUpdateNotificationPoster {

    private static final Logger log =
            LoggerFactory.getLogger(SIUpdateNotificationPoster.class);

    private static final AtomicLong sequenceNumber = new AtomicLong(0L);

    private final JmsTemplate jmsTemplate;

    public SIUpdateNotificationPoster(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void post(TransaksiKeuanganPO entry) {

        MessagePostProcessor processor = message -> {
            message.setJMSDeliveryMode(DeliveryMode.NON_PERSISTENT);
            message.setLongProperty(
                    "SequenceNumber",
                    sequenceNumber.getAndIncrement()
            );
            return message;
        };

        jmsTemplate.convertAndSend(
                "siUpdateNotifications",
                entry,
                processor
        );

//        log.info("Posted SI update notification with sequence={}",sequenceNumber.get() - 1);
    }
}
