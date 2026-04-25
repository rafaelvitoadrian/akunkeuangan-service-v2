package com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;
import com.vito.akunkeuangan.operation.domain.dailyschedule.VffDailyScheduleManager;
import com.vito.akunkeuangan.server.asynchronous.AsyncExecutor;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.util.TransactionUtil;
import com.vito.dailyschedule.message.ScheduledEventStatus;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.transaction.UserTransaction;
import lombok.Generated;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionStatus;

@Component
public class EventExecutor {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(EventExecutor.class);
    static final int TIME_FOR_CALLABLE_TIMEOUT_TO_FINISH = 3;
    @Autowired
    private VffDailyScheduleManager nffDailyScheduleManager;
    @Autowired
    private AsyncExecutor asyncExecutor;
    @Autowired
    private EventRunner eventRunner;
    @Autowired
    private TransactionUtil transactionUtil;

    public EventExecutor() {
    }

    public void start(DailyScheduleEventData eventData) {
        Runnable executionMonitor = ExecutingContext.wrapInSystemContext(ExecutingContext.get().event(), this.executionMonitorFor(eventData));
        this.asyncExecutor.runInNewThread(executionMonitor, "Monitor for " + eventData.getUniqueName());
    }

    Runnable executionMonitorFor(DailyScheduleEventData eventData) {
        return () -> {
            ExecutorService service = this.asyncExecutor.newSingleThreadService();

            try {
                Runnable eventExecution = ExecutingContext.wrapInSystemContext(ExecutingContext.get().event(), this.executionOf(eventData), "Event " + eventData.getUniqueName());
                service.submit(eventExecution).get((long) eventData.getTimeoutWithDefault(), TimeUnit.SECONDS);
            } catch (Exception var7) {
//                DualLogger.of(this.xcsdLogger, log).logError("Scheduled Event Execution failed.", eventData.getUniqueName(), var7);
                this.nffDailyScheduleManager.setEventStatus(eventData.getScheduledEventId(), ScheduledEventStatus.FAILED, Optional.empty());
            } finally {
                service.shutdownNow();
            }

        };
    }

    Runnable executionOf(DailyScheduleEventData eventData) {
        return () -> {
            TransactionStatus tx = null;
            Instant startTime = Instant.now();
            boolean isTransactionalEvent = !eventData.isNonTransactional();

            try {
                log.info("Started {}", eventData.getUniqueName());
                if (isTransactionalEvent) {
                    tx = this.transactionUtil.startTransaction(eventData.getTimeoutWithDefault() + 3);
                }

                boolean success = this.eventRunner.runEvent(eventData);
                if (isTransactionalEvent) {
                    log.info("Committing transaction for {}", eventData.getUniqueName());
                    this.transactionUtil.commit(tx);
                }

                if (success) {
                    this.nffDailyScheduleManager.setEventStatus(eventData.getScheduledEventId(), ScheduledEventStatus.DONE, Optional.empty());
                }

                log.info("Finished [{} ms]", this.durationMs(startTime));
            } catch (Exception var6) {
                log.info("Failed [{} ms] ", this.durationMs(startTime));
                log.error("FAILED [{} ms] - {}",
                        this.durationMs(startTime),
                        eventData.getUniqueName(),
                        var6); // <<< INI PENTING
                if (isTransactionalEvent) {
                    TransactionUtil.rollbackTransaction(
                            this.transactionUtil.getTxManager(), // nanti kita tambahin getter
                            tx,
                            e1 -> {
                                log.error("FATAL! Failed to rollback", e1);
                            }
                    );
                }

                throw new RuntimeException(eventData.getUniqueName() + " failed due to " + ExceptionUtils.getMessage(var6), var6);
            }
        };
    }

    private long durationMs(Instant startTime) {
        return Duration.between(startTime, Instant.now()).toMillis();
    }
}

