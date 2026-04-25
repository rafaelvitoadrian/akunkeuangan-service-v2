package com.vito.akunkeuangan.messaging.outgoing.vff.ds;

import com.vito.akunkeuangan.messaging.outgoing.OutgoingVcipDsMessageSender;
import com.vito.akunkeuangan.operation.domain.dailyschedule.VffDailyScheduleManager;
import com.vito.dailyschedule.api.messages.ScheduledEventResultMsg;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import java.util.Objects;
import java.util.Optional;

@Component
public class UpdateDSStatusSender {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UpdateDSStatusSender.class);
    @Autowired
    private OutgoingVcipDsMessageSender messageSender;

    public UpdateDSStatusSender() {
    }
    @EventListener
    public void sendUpdateDsStatus(VffDailyScheduleManager.UpdateDSStatus event) {
        ScheduledEventResultMsg scheduledEventResultMsg = new ScheduledEventResultMsg();
        scheduledEventResultMsg.setEventId(event.scheduledEventId());
        scheduledEventResultMsg.setExecutionStatus(event.result());
        Optional<String> var10000 = event.resultMessage();
        Objects.requireNonNull(scheduledEventResultMsg);
        event.resultMessage().ifPresent(scheduledEventResultMsg::setResultMessage);
        this.messageSender.encodeAndSend(scheduledEventResultMsg);
    }
}
