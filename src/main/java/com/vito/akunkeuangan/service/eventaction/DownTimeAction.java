package com.vito.akunkeuangan.service.eventaction;

import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;
import com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution.EventExecution;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component("DownTime")
public class DownTimeAction implements EventExecution {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(DownTimeAction.class);

    public DownTimeAction() {
    }

    public void execute(DailyScheduleEventData eventData) {
        log.info("Starting downtime.");
    }
}
