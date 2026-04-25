package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.util.JmsUtil;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.jms.Message;
import javax.jms.MessageListener;
import java.util.Iterator;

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
        try {
            Object messageObject = JmsUtil.extractMessageObject(message);
            if (messageObject instanceof TransaksiKeuanganPO) {
                TransaksiKeuanganPO entryList = (TransaksiKeuanganPO)messageObject;
                this.sendToRouter(entryList);
                }
        } catch (Exception var9) {
            DualLogger.of(this.akunLogger, log).logError("Failed to handle SI update notification", var9);
        } finally {
//            ExecutingContext.clear();
        }
    }

    private void sendToRouter(TransaksiKeuanganPO pendingEntry) {
//        log.info("Send To Router {}",pendingEntry.getInternalreference());
        this.tkUpdateNotificationRouter.route(pendingEntry);
    }
}
