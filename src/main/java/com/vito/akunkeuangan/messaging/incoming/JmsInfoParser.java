package com.vito.akunkeuangan.messaging.incoming;

import com.vito.akun.xemp.generated.base.MessageProperty;
import com.vito.akun.xemp.generated.base.MessageProtocol;
import com.vito.akun.xemp.utilis.XempProperties;
import java.util.Optional;
import javax.jms.JMSException;
import javax.jms.Message;

public class JmsInfoParser {
    private String messageId;

    private XempProperties xempProperties;

    public JmsInfoParser(Message message) throws JMSException {
        this.messageId = message.getJMSMessageID();
        this.xempProperties = xempPropertiesOf(message);
    }

    public static MessageProtocol parseMessageProtocol(Message message) {
        try {
            return MessageProtocol.valueOf(message.getStringProperty(MessageProperty.MESSAGE_PROTOCOL.name()));
        } catch (Exception e) {
            return MessageProtocol.UNKNOWN;
        }
    }

    public String getMessageId() {
        return this.messageId;
    }

    public MessageProtocol getMessageProtocol() {
        return this.xempProperties.getMessageProtocol();
    }

    public Optional<String> getMessageClass() {
        return this.xempProperties.getMessageClass();
    }

    public Optional<String> getProtocolVersion() {
        return this.xempProperties.getProtocolVersion();
    }

    public Optional<String> getBusinessMessageIdentifier() {
        return this.xempProperties.getBusinessMessageIdentifier();
    }

    public XempProperties getXempProperties() {
        return this.xempProperties;
    }

    public String toString() {
        return "JMS message[" + this.xempProperties + "] with message id:" + this.messageId;
    }

    public boolean isValidXempVersion() {
        return this.xempProperties.isValidXempVersion();
    }

    public static XempProperties xempPropertiesOf(Message message) throws JMSException {
        MessageProtocol messageProtocol = parseMessageProtocol(message);
        String messageClass = message.getStringProperty(MessageProperty.MESSAGE_CLASS.name());
        String protocolVersion = message.getStringProperty(MessageProperty.PROTOCOL_VERSION.name());
        String businessMessageIdentifier = message.getStringProperty(MessageProperty.BUSINESS_MESSAGE_IDENTIFIER.name());
        return new XempProperties(messageProtocol, messageClass, protocolVersion, businessMessageIdentifier);
    }
}
