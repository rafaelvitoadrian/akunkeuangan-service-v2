package com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution;

import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;

public interface EventExecution {
    void execute(DailyScheduleEventData var1);

    default boolean isEventFinishedAfterExecution() {
        return true;
    }
}
