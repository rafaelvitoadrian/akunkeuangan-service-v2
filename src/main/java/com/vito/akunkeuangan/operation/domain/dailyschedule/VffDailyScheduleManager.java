package com.vito.akunkeuangan.operation.domain.dailyschedule;



import com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution.EventExecutor;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingEvent;
import com.vito.dailyschedule.api.messages.EventExecutionStatus;
import com.vito.dailyschedule.message.ApplicationEvent;
import com.vito.dailyschedule.message.ScheduledEventStatus;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class VffDailyScheduleManager implements IDailyScheduleManager {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(VffDailyScheduleManager.class);
    @Autowired
    private EventExecutor eventExecutor;
//    @Autowired
//    private Event<UpdateDSStatus> eventBus;
    @Autowired
    private ApplicationEventPublisher eventBus;

    public VffDailyScheduleManager() {
    }

    public void runEvent(DailyScheduleEventData eventData, boolean forcedRun) {
        try {
            log.info("Running scheduled-event: {}", eventData.getUniqueName());
            ExecutingContext.set(ExecutingContext.createSystemContext(ExecutingEvent.createScheduledEvent(eventData.getUniqueName())));
            this.setEventStatus(eventData.getScheduledEventId(), ScheduledEventStatus.IN_PROGRESS, Optional.empty());
            this.eventExecutor.start(eventData);
        } catch (Exception var7) {
            this.setEventStatus(eventData.getScheduledEventId(), ScheduledEventStatus.FAILED, Optional.empty());
        } finally {
            ExecutingContext.clear();
        }

    }

    public void setEventStatus(long scheduledEventId, ScheduledEventStatus status, Optional<String> reason) {
        EventExecutionStatus executionStatus = null;
        switch (status) {
            case DONE:
                executionStatus = EventExecutionStatus.OK;
                break;
            case FAILED:
                executionStatus = EventExecutionStatus.FAIL;
                break;
            case IN_PROGRESS:
                executionStatus = EventExecutionStatus.IN_PROGRESS;
                break;
            case DELETED:
            case AWAITING_TRIGGER:
            case PENDING_DEPENDENCIES:
            default:
                log.warn("Trying to change not allowed event {} state {}", scheduledEventId, status);
        }

        UpdateDSStatus updateDSStatus = new UpdateDSStatus(scheduledEventId, executionStatus, reason);
        this.eventBus.publishEvent(updateDSStatus);
    }

    public void setEventStatusWithNewExecutingContext(long scheduledEventId, ScheduledEventStatus status, Optional<String> reason) {
        this.setEventStatus(scheduledEventId, status, reason);
    }

    public void performOnActiveScheduler(DailyScheduleAction action) {
        this.setEventStatus(action.getEventId(), action.getType() == DailyScheduleAction.Type.COMPLETE ? ScheduledEventStatus.DONE : ScheduledEventStatus.FAILED, Optional.ofNullable(action.getReason()));
    }

    public void accept(ApplicationEvent applicationEvent) {
    }

    public static final class UpdateDSStatus {

        private final long scheduledEventId;
        private final EventExecutionStatus result;
        private final Optional<String> resultMessage;

        public UpdateDSStatus(long scheduledEventId, EventExecutionStatus result, Optional<String> resultMessage) {
            this.scheduledEventId = scheduledEventId;
            this.result = Objects.requireNonNull(result, "result must not be null");
            this.resultMessage = resultMessage != null ? resultMessage : Optional.empty();
        }

        public long scheduledEventId() {
            return scheduledEventId;
        }

        public EventExecutionStatus result() {
            return result;
        }

        public Optional<String> resultMessage() {
            return resultMessage;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UpdateDSStatus)) {
                return false;
            }
            UpdateDSStatus that = (UpdateDSStatus) o;
            return scheduledEventId == that.scheduledEventId
                    && result.equals(that.result)
                    && resultMessage.equals(that.resultMessage);
        }

        @Override
        public String toString() {
            return "UpdateDSStatus{"
                    + "scheduledEventId=" + scheduledEventId
                    + ", result=" + result
                    + ", resultMessage=" + resultMessage
                    + '}';
        }
    }

}

