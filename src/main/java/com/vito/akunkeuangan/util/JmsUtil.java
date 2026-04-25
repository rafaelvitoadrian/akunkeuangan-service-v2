package com.vito.akunkeuangan.util;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import javax.jms.BytesMessage;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.ObjectMessage;
import javax.jms.TextMessage;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JmsUtil {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(JmsUtil.class);

    private static final int MAX_JMSX_GROUPS = 1024;

    public static final String JMS_GROUPING_PROPERTY = "JMSXGroupID";

    public static final String GROUPING_PREFIX = "Group-";

    public static final String SEQUENCE_PROPERTY = "SequenceNumber";

    public static Object extractMessageObject(Message message) {
        try {
            if (message instanceof ObjectMessage)
                return ((ObjectMessage)message).getObject();
            return null;
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to extract message object from:" + message, e);
        }
    }

    public static String extractMessageText(Message message) {
        try {
            if (message instanceof TextMessage)
                return ((TextMessage)message).getText();
            return null;
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to extract message text from:" + message, e);
        }
    }

    public static byte[] extractMessageBytes(Message message) {
        try {
            if (message instanceof BytesMessage)
                return extractBytes((BytesMessage)message);
            return new byte[0];
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to extract message bytes from:" + message, e);
        }
    }

    public static String extractStringProperty(Message message, String propertyName) {
        try {
            return message.getStringProperty(propertyName);
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to extract string property[" + propertyName + "] from:" + message, e);
        }
    }

    public static String extractDestination(Message message) {
        try {
            return String.valueOf(message.getJMSDestination());
        } catch (JMSException e) {
            return "unknown";
        }
    }

    public static String extractMessageId(Message message) {
        try {
            return message.getJMSMessageID();
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to extract message id from:" + message, e);
        }
    }

    public static byte[] extractBytes(BytesMessage message) throws JMSException {
        byte[] bytes = new byte[(int)message.getBodyLength()];
        message.readBytes(bytes);
        return bytes;
    }

    public static Object extractContent(Message message) {
        try {
            if (message instanceof TextMessage)
                return ((TextMessage)message).getText();
            if (message instanceof ObjectMessage)
                return ((ObjectMessage)message).getObject();
            if (message instanceof BytesMessage)
                return extractBytes((BytesMessage)message);
            throw new IllegalStateException("Unhandled message type:" + (String)Misc.nullableOf(() -> message.getClass().getName()));
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to extract message content from:" + message, e);
        }
    }

    public static String calculateGroupId(long jmsGroupToken) {
        long groupId = jmsGroupToken % 1024L;
        return "Group-" + Math.abs(groupId);
    }

    public static String extractGrouping(Message message) {
        return extractStringProperty(message, "JMSXGroupID");
    }

    public static String extractSequenceNumber(Message message) {
        return extractStringProperty(message, "SequenceNumber");
    }

    public static void acknowledge(Message message) {
        try {
            message.acknowledge();
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to acknowledge message:" + message, e);
        }
    }

//    public static Map<String, Object> extractProperties(Message message) {
//        try {
//            return (Map<String, Object>)StreamUtils.streamOf(Collections.list(message.getPropertyNames()))
//                    .filter(Objects::nonNull)
//                    .collect(Collectors.toMap(n -> (String)n, n -> extractProperty(message, (String)n).orElse("null")));
//        } catch (JMSException e) {
//            throw new IllegalStateException("Unable to extract message properties from:" + message, e);
//        }
//    }

    public static Optional<Object> extractProperty(Message message, String propertyName) {
        try {
            return Optional.ofNullable(message.getObjectProperty(propertyName));
        } catch (JMSException e) {
            throw new IllegalStateException("Unable to extract property[" + propertyName + "] from:" + message, e);
        }
    }
}
