package com.vito.akunkeuangan.service.eventaction;

import com.vito.akunkeuangan.messaging.outgoing.OutgoingSeMessageSender;
import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;
import com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution.EventExecution;
import com.vito.se.messages.CreateBatchNotificationMsg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("RunSettlementBatch")
public class RunSettlementBatch implements EventExecution {
    @Autowired
    private OutgoingSeMessageSender seMessageSender;
    @Override
    public void execute(DailyScheduleEventData eventData) {
        CreateBatchNotificationMsg createBatchNotificationMsg = new CreateBatchNotificationMsg();
        createBatchNotificationMsg.setSettleOneNodeIndividually(false);
        createBatchNotificationMsg.setBypassOptionalProcessInitiationChecks(false);
        createBatchNotificationMsg.setOptimizationStepGroups(new String[]{"BASIC"});
        createBatchNotificationMsg.setSplitBatchIntoAdequateTransactions(false);
        createBatchNotificationMsg.setScheduledEventId(eventData.getScheduledEventId());
        this.seMessageSender.encodeAndSend(createBatchNotificationMsg);
    }

}
