package com.vito.akunkeuangan.service.eventaction;

import com.vito.akunkeuangan.messaging.outgoing.OutgoingSeMessageSender;
import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;
import com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution.EventExecution;
import com.vito.se.messages.OperatingDateMsg;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component("DownTime")
public class DownTimeAction implements EventExecution {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(DownTimeAction.class);
    @Autowired
    private OutgoingSeMessageSender seMessageSender;
    public DownTimeAction() {
    }

    public void execute(DailyScheduleEventData eventData) {
        log.info("Starting downtime.");
        OperatingDateMsg operatingDateMsg = new OperatingDateMsg();
        operatingDateMsg.setOperatingDate(LocalDate.now());
        this.seMessageSender.encodeAndSend(operatingDateMsg);
    }
}
