package com.vito.akunkeuangan.messaging.incoming;

import com.vito.akun.xemp.execption.XempException;
import com.vito.akun.xemp.generated.base.XempMessage;
import com.vito.akunkeuangan.messaging.outgoing.XempConverter;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingEvent;
import com.vito.akunkeuangan.util.JmsUtil;
import com.vito.akunkeuangan.util.Misc;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import javax.jms.JMSException;
import javax.jms.Message;
import java.util.Optional;

@Component
public class AkunMessageListener {
    @Autowired
    private XempConverter xempConverter;
    @Autowired
    private XempMessageHandler xempMessageHandler;
    @Autowired
    protected AkunLogger akunLogger;
    private static final Logger log = LoggerFactory.getLogger(AkunMessageListener.class);


    @JmsListener(destination = "swiftIncoming")
    public void receiveMessage(Message message) {
        log.debug("Received: {}", message);
        JmsInfoParser msgInfo = null;
        try {
            msgInfo = new JmsInfoParser(message);
            this.establishExecutingContext(msgInfo);
            log.info("Received: {}", msgInfo);
            try {
                processMessage(message, msgInfo);
            } catch (XempException e) {
                throw new RuntimeException(e);
            }
        } catch (JMSException e) {
            throw new RuntimeException(e);
        }finally {
            if (ExecutingContext.exists()) {
                this.akunLogger.eventStop();
                ExecutingContext.clear();
            }

            log.debug("Finished processing message: {}", msgInfo);
        }
    }

    private void establishExecutingContext(JmsInfoParser msgInfo) {
        ExecutingContext.set(ExecutingContext.createSystemContext(ExecutingEvent.createMessageEvent((String) msgInfo.getMessageClass().orElse("unknown jms message"), Optional.of(ExecutingEvent.JmsEventData.builder().jmsMessageId(msgInfo.getMessageId()).destination("/queue/swiftIncoming").build()))));
    }

    private void processMessage(Message message, JmsInfoParser msgInfo) throws XempException {
        Optional<String> businessMessageIdentifier = msgInfo.getBusinessMessageIdentifier();
        this.akunLogger.eventStart(Optional.of(msgInfo.toString()), businessMessageIdentifier);
        XempMessage msg = this.xempConverter.decode(JmsUtil.extractMessageBytes(message));
        log.debug("Received XEMP:{}{}", System.lineSeparator(), msg);
        this.akunLogger.eventReceiving(msg.toString(), Misc.optionalOf(() -> {
            return msg.getHeader().getBusinessMessageIdentifier();
        }));
        this.xempMessageHandler.onXempMessage(msg);
    }

}
