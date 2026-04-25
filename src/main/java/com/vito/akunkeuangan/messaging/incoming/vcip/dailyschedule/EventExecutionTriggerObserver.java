package com.vito.akunkeuangan.messaging.incoming.vcip.dailyschedule;

import com.vito.akunkeuangan.messaging.incoming.vcip.VcipMessageObserver;
import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;
import com.vito.akunkeuangan.operation.domain.dailyschedule.VffDailyScheduleManager;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingEvent;
import com.vito.vcip.api.messages.EventExecutionParameterMsg;
import com.vito.vcip.api.messages.EventExecutionTriggerMsg;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import java.util.Set;

@Component
public class EventExecutionTriggerObserver implements VcipMessageObserver<EventExecutionTriggerMsg> {
    @Autowired
    private VffDailyScheduleManager nffDailyScheduleManager;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(EventExecutionTriggerObserver.class);

    @Override
    public void observe(EventExecutionTriggerMsg trigger) {
        log.info("Handling NFF scheduler trigger {}", trigger.getBeanName());
        DailyScheduleEventData eventData = this.createDailyScheduleEventData(trigger);
        ExecutingContext.set(ExecutingContext.createSystemContext(ExecutingEvent.createScheduledEvent(eventData.getBeanName())));
        this.nffDailyScheduleManager.runEvent(eventData, false);
    }

    private DailyScheduleEventData createDailyScheduleEventData(EventExecutionTriggerMsg triggerMsg) {
        return DailyScheduleEventData.builder().scheduledEventId(triggerMsg.getScheduledEventId()).calendarId(triggerMsg.getCalendarId()).beanName(triggerMsg.getBeanName()).name(triggerMsg.getName()).uniqueName(triggerMsg.getUniqueName()).timeoutInSeconds(triggerMsg.getTimeoutInSeconds()).isNonTransactional(triggerMsg.isNonTransactional()).scheduledTime(triggerMsg.getScheduledTime()).day(triggerMsg.getDay()).latestScheduledDay(triggerMsg.getLatestScheduledDay()).parameters(this.mapParameters(triggerMsg.getParameters())).build();
    }

    private Set<DailyScheduleEventData.EventParameter> mapParameters(List<EventExecutionParameterMsg> parameters) {
        Set<DailyScheduleEventData.EventParameter> convertedParameters = new HashSet();
        Iterator var3 = parameters.iterator();

        while (var3.hasNext()) {
            EventExecutionParameterMsg parameter = (EventExecutionParameterMsg) var3.next();
            DailyScheduleEventData.EventParameter converted = DailyScheduleEventData.EventParameter.builder().name(parameter.getName()).value(parameter.getValue()).build();
            convertedParameters.add(converted);
        }

        return convertedParameters;
    }

}
