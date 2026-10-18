package com.vito.akunkeuangan.messaging.outgoing;

import com.vito.akun.xemp.generated.base.MessageProperty;
import com.vito.akun.xemp.generated.base.MessageProtocol;
import com.vito.akun.xemp.generated.base.Pagination;
import com.vito.akun.xemp.generated.base.XempMessage;
import com.vito.akun.xemp.utilis.XempUtils;
import com.vito.kryo.KryoSerializer;
import com.vito.vcip.messages.VitoNffBaseMessage;
import com.vito.vmh.message.registry.ProcessingChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;

import javax.jms.BytesMessage;
import javax.jms.Session;
import java.util.Collections;
import java.util.List;

public class AbstractVcipMessageSender {
    private static final Logger log = LoggerFactory.getLogger(AbstractXempMessageSender.class);
    private static final int MAX_SEND_ATTEMPTS = 3;
    private static final long SEND_RETRY_BACKOFF_MS = 250L;

    @Autowired
    protected JmsTemplate jmsTemplate;
    private final KryoSerializer serializer = KryoSerializer.newInstance();
    protected String destination = "dailyScheduleOutgoing"; // bisa dari config

    public void encodeAndSend(VitoNffBaseMessage nffBaseMessage) {
        if (nffBaseMessage != null) {
            this.sendToJms(nffBaseMessage);
        }
    }

    private Pagination createPaginationForSingleMessage() {
        Pagination pagination = new Pagination();
        pagination.setTotalNumberOfMessages(1);
        return pagination;
    }

    public void sendToJms(VitoNffBaseMessage message) {
        try {
            String businessMessageIdentifier = null;
            String messageClass = message.getClass().getSimpleName();
            String processingChannel = String.valueOf(message.getProcessingChannel());
            sendWithRetry(message, businessMessageIdentifier, messageClass);
            log.debug("Sending VCIP {}, businessMessageIdentifier={}, processingChannel={}", messageClass,
                    businessMessageIdentifier,processingChannel);
        } catch (Exception e) {
            log.error("Failed to send message", e);
        }
    }

    /**
     * Bounded retry on transient socket/JMS failures - see
     * {@link AbstractXempMessageSender#sendToJms(List)}.
     */
    private void sendWithRetry(VitoNffBaseMessage message,
                               String businessMessageIdentifier,
                               String messageClass) {
        for (int attempt = 1; attempt <= MAX_SEND_ATTEMPTS; attempt++) {
            try {
                jmsTemplate.send(getDestination(), session -> {
                    try {
                        return createMessage(session, message, businessMessageIdentifier, messageClass);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });
                return;
            } catch (Exception e) {
                if (attempt == MAX_SEND_ATTEMPTS || !isRetryable(e)) {
                    throw e;
                }

                log.warn("Failed to send VCIP {} to {} (attempt {}/{}): {}",
                        messageClass, getDestination(), attempt, MAX_SEND_ATTEMPTS, e.getMessage());
                AbstractXempMessageSender.sleepQuietly(SEND_RETRY_BACKOFF_MS * attempt);
            }
        }
    }

    private static boolean isRetryable(Throwable error) {
        Throwable current = error;
        while (current != null) {
            if (current instanceof javax.jms.JMSException
                    || current instanceof java.io.IOException) {
                return true;
            }
            current = current.getCause() == current ? null : current.getCause();
        }
        return false;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    private BytesMessage createMessage(Session session,
                                       VitoNffBaseMessage vcipMessage,
                                       String businessMessageIdentifier,
                                       String messageClass) throws Exception {
        BytesMessage message = session.createBytesMessage();
        message.writeBytes(serializer.encodeKryoMessage(vcipMessage));
        message.setStringProperty(MessageProperty.BUSINESS_MESSAGE_IDENTIFIER.name(), businessMessageIdentifier);
        message.setStringProperty(MessageProperty.MESSAGE_PROTOCOL.name(), MessageProtocol.VCIP.name());
        message.setStringProperty(MessageProperty.MESSAGE_CLASS.name(), messageClass);
        message.setStringProperty(MessageProperty.PROCESSING_CHANNEL
                .name(), vcipMessage.getProcessingChannel().name());
        return message;
    }
}
