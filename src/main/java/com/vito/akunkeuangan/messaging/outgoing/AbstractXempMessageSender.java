package com.vito.akunkeuangan.messaging.outgoing;

import com.vito.akun.xemp.generated.base.MessageProperty;
import com.vito.akun.xemp.generated.base.MessageProtocol;
import com.vito.akun.xemp.generated.base.Pagination;
import com.vito.akun.xemp.generated.base.XempMessage;
import com.vito.akun.xemp.utilis.XempUtils;
import com.vito.vmh.message.registry.ProcessingChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;

import javax.jms.BytesMessage;
import javax.jms.Session;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public abstract class AbstractXempMessageSender {
    private static final Logger log = LoggerFactory.getLogger(AbstractXempMessageSender.class);
    private static final int MAX_SEND_ATTEMPTS = 3;
    private static final long SEND_RETRY_BACKOFF_MS = 250L;

    @Autowired
    protected JmsTemplate jmsTemplate;
    @Autowired
    protected XempConverter xempEncoder;
    protected String destination = "swiftOutgoing"; // bisa dari config

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void encodeAndSendRefData(XempMessage xempMessage) {
        if (xempMessage != null) {
            xempMessage.getHeader().setPagination(this.createPaginationForSingleMessage());
            this.sendToJms(Collections.singletonList(xempMessage));
        }
    }

    private Pagination createPaginationForSingleMessage() {
        Pagination pagination = new Pagination();
        pagination.setTotalNumberOfMessages(1);
        return pagination;
    }

    public void sendToJms(List<XempMessage> xempMessages) {
        if (xempMessages == null || xempMessages.isEmpty()) {
            return;
        }

        for (XempMessage xempMessage : xempMessages) {
            try {
                String businessMessageIdentifier = XempUtils.getBusinessMessageIdentifier(xempMessage);
                String messageClass = xempMessage.getClass().getSimpleName();
                String processingChannel = ProcessingChannel.NMH.name();

                log.info("Sending Xemp {}, businessMessageIdentifier={}, processingChannel={}", messageClass,
                        businessMessageIdentifier,processingChannel);

                sendWithRetry(xempMessage, businessMessageIdentifier, messageClass, processingChannel);
            } catch (Exception e) {
                log.error("Failed to send message", e);
            }
        }
    }

    /**
     * Sends with a short bounded retry.
     *
     * <p>With async sends a broker/socket failure used to surface asynchronously and the message was
     * silently lost. Sends are now synchronous, and a transient socket error (typically the broker
     * being briefly unavailable during a reconnect) is retried a couple of times before giving up.
     * The payload is re-encoded per attempt, so each attempt gets a fresh {@link BytesMessage}.
     */
    private void sendWithRetry(XempMessage xempMessage,
                               String businessMessageIdentifier,
                               String messageClass,
                               String processingChannel) {
        for (int attempt = 1; attempt <= MAX_SEND_ATTEMPTS; attempt++) {
            try {
                jmsTemplate.send(getDestination(), session -> {
                    try {
                        return createMessage(session, xempMessage,
                                businessMessageIdentifier, messageClass, processingChannel);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                });
                return;
            } catch (Exception e) {
                if (attempt == MAX_SEND_ATTEMPTS || !isRetryable(e)) {
                    throw e;
                }

                log.warn("Failed to send Xemp {} to {} (attempt {}/{}): {}",
                        messageClass, getDestination(), attempt, MAX_SEND_ATTEMPTS, e.getMessage());
                sleepQuietly(SEND_RETRY_BACKOFF_MS * attempt);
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

    static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private BytesMessage createMessage(Session session,
                                       XempMessage xempMessage,
                                       String businessMessageIdentifier,
                                       String messageClass,
                                       String processingChannel) throws Exception {

        BytesMessage message = session.createBytesMessage();
        message.writeBytes(xempEncoder.encode(xempMessage));
        message.setStringProperty(MessageProperty.BUSINESS_MESSAGE_IDENTIFIER.name(), businessMessageIdentifier);
        message.setStringProperty(MessageProperty.MESSAGE_PROTOCOL.name(), MessageProtocol.XEMP.name());
        message.setStringProperty(MessageProperty.MESSAGE_CLASS.name(), messageClass);
        message.setStringProperty(MessageProperty.PROTOCOL_VERSION.name(), XempUtils.getXempVersion());
        return message;
    }
}
