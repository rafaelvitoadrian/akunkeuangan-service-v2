package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.transaksikeuangan.SIUpdateNotification;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.util.JmsUtil;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingEvent;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.jms.Message;
import javax.jms.MessageListener;
import java.util.Optional;

@Component
public class TKUpdateNotificationListener implements MessageListener {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(TKUpdateNotificationListener.class);
    @Autowired
    private TKUpdateNotificationRouter tkUpdateNotificationRouter;
    @Autowired
    protected AkunLogger akunLogger;
    @Override
    public void onMessage(Message message) {
        // JMS worker threads do not inherit the HTTP ThreadLocal context.
        // Create a system context before routing or audit logging the message.
        try {
            ExecutingContext.set(ExecutingContext.createSystemContext(
                    ExecutingEvent.createMessageEvent(
                            TKUpdateNotificationListener.class.getSimpleName(),
                            Optional.of(ExecutingEvent.JmsEventData.builder()
                                    .jmsMessageId(message.getJMSMessageID())
                                    .destination("SI_UPDATE_NOTIFICATIONS")
                                    .build()))));
        } catch (Exception contextError) {
            log.warn("Could not initialize execution context for SI update notification", contextError);
            ExecutingContext.set(ExecutingContext.createSystemContext(
                    ExecutingEvent.createSystemEvent("SI_UPDATE_NOTIFICATIONS")));
        }
        try {
            Object messageObject = JmsUtil.extractMessageObject(message);
            if (messageObject instanceof SIUpdateNotification) {
                this.sendToRouter(((SIUpdateNotification) messageObject).toTransaction());
            } else if (messageObject instanceof TransaksiKeuanganPO) {
                // Compatibility with older messages that contain no Hibernate proxies.
                this.sendToRouter((TransaksiKeuanganPO) messageObject);
            } else {
                throw new IllegalArgumentException("Unsupported SI update notification payload: "
                        + (messageObject == null ? "null" : messageObject.getClass().getName()));
            }
        } catch (Exception var9) {
            DualLogger.of(this.akunLogger, log).logError("Failed to handle SI update notification", var9);
        } finally {
            ExecutingContext.clear();
        }
    }

    private void sendToRouter(TransaksiKeuanganPO pendingEntry) {
//        log.info("Send To Router {}",pendingEntry.getInternalreference());
        this.tkUpdateNotificationRouter.route(pendingEntry);
    }
}
