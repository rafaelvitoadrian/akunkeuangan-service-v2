package com.vito.akunkeuangan.operation.domain.dailyschedule;

import java.util.Optional;

import com.vito.dailyschedule.message.ApplicationEvent;
import com.vito.dailyschedule.message.ScheduledEventStatus;
import java.util.function.Consumer;

public interface IDailyScheduleManager extends Consumer<ApplicationEvent> {
    void runEvent(DailyScheduleEventData var1, boolean var2);

    void setEventStatus(long var1, ScheduledEventStatus var3, Optional<String> var4);

    void setEventStatusWithNewExecutingContext(long var1, ScheduledEventStatus var3, Optional<String> var4);

    void performOnActiveScheduler(DailyScheduleAction var1);
}
