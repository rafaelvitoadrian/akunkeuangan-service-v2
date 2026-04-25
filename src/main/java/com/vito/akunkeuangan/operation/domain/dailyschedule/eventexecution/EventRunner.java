package com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution;

import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;
import com.vito.akunkeuangan.operation.domain.dailyschedule.eventdefinition.EventExecutionResolver;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EventRunner {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(EventRunner.class);
    @Autowired
    private EventExecutionResolver eventExecutionResolver;

    public EventRunner() {
    }

    public boolean runEvent(DailyScheduleEventData eventData) {
        return this.run(eventData);
    }

    private boolean run(DailyScheduleEventData eventData) {
        EventExecution eventExecution = this.eventExecutionResolver.resolve(eventData.getBeanName());
        eventExecution.execute(eventData);
        return eventExecution.isEventFinishedAfterExecution();
    }
}
