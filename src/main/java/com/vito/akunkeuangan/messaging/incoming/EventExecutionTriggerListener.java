package com.vito.akunkeuangan.messaging.incoming;

import com.vito.akun.xemp.execption.XempException;
import com.vito.akunkeuangan.messaging.incoming.vcip.dailyschedule.EventExecutionTriggerObserver;
import com.vito.akunkeuangan.util.JmsUtil;
import com.vito.kryo.KryoSerializer;
import com.vito.vcip.api.messages.EventExecutionTriggerMsg;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import javax.jms.JMSException;
import javax.jms.Message;

@Component
public class EventExecutionTriggerListener {
    private static final Logger log = LoggerFactory.getLogger(EventExecutionTriggerListener.class);

    @Autowired
    private KryoSerializer kryoSerializer;
    @Autowired
    private EventExecutionTriggerObserver eventExecutionTriggerObserver;

    @JmsListener(destination = "dailyScheduleIncoming")
    public void receiveMessage(Message message) {
        try {
            JmsInfoParser msgInfo = new JmsInfoParser(message);
            log.info("Received DS Trigger: {}", msgInfo);
            EventExecutionTriggerMsg eventMessage = (EventExecutionTriggerMsg) this.kryoSerializer.decodeKryoMessage(JmsUtil.extractMessageBytes(message));
            if (eventMessage != null) {
                this.eventExecutionTriggerObserver.observe(eventMessage);
            } else {
                log.warn("Failed to decode EventExecutionTriggerMsg from message: {}", message);
            }
        } catch (Exception var4) {
            log.error("Failed to parse JMS message: {}", message, var4);
        }
    }
}
