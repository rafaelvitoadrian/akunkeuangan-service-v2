package com.vito.akunkeuangan.server.asynchronous;

import com.vito.akunkeuangan.util.Misc;
//import com.vito.common.util.Misc;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import javax.annotation.Resource;
//import javax.enterprise.concurrent.ManagedThreadFactory;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

@Component
public class AsyncExecutor {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(AsyncExecutor.class);
    @Resource
    private ThreadPoolTaskExecutor taskExecutor;

    public AsyncExecutor() {
    }

    @Bean
    public ThreadPoolTaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(100);
        executor.setMaxPoolSize(500);
        executor.setQueueCapacity(10000);
        executor.setThreadNamePrefix("Async-");
        executor.initialize();
        return executor;
    }
    @CdiAsynchronous
    public void runInNewThreadWithDelay(Runnable runnable, long delayMillis) {
        Misc.sleepQuietly(delayMillis);
        this.runInNewThread(runnable, runnable.getClass().getSimpleName());
    }

    public void runInNewThread(Runnable runnable, String name) {
        taskExecutor.submit(() -> {
            Thread.currentThread().setName(name);
            runnable.run();
        });
    }

    public ExecutorService newSingleThreadService() {
        return Executors.newSingleThreadExecutor(this.taskExecutor);
    }

    public ExecutorService newForkJoinPool() {
        return new ForkJoinPool(Math.max(Runtime.getRuntime().availableProcessors() / 2, 1));
    }

    public <T> T getInParallel(Supplier<T> parallelCollectStream, ExecutorService service, Time timeOut) {
        Object var4;
        try {
            if (timeOut == null) {
                var4 = CompletableFuture.supplyAsync(parallelCollectStream, service).get();
                return (T) var4;
            }

            var4 = CompletableFuture.supplyAsync(parallelCollectStream, service).get(timeOut.getAmount(), timeOut.getUnit());
        } catch (Exception var8) {
            throw new RuntimeException(var8);
        } finally {
            service.shutdownNow();
        }

        return (T) var4;
    }

    public <T> T getInParallel(Supplier<T> parallelCollectStream, Time timeOut) {
        return this.getInParallel(parallelCollectStream, this.newForkJoinPool(), timeOut);
    }

    public <T> T getInParallel(Supplier<T> parallelCollectStream, ExecutorService executorService) {
        return this.getInParallel(parallelCollectStream, executorService, (Time) null);
    }

    public <T> T getInParallel(Supplier<T> parallelCollectStream) {
        return this.getInParallel(parallelCollectStream, this.newForkJoinPool(), (Time) null);
    }

    public void runInParallel(Runnable parallelForEachStream, Time timeOut) {
        ExecutorService service = this.newForkJoinPool();

        try {
            if (timeOut != null) {
                CompletableFuture.runAsync(parallelForEachStream, service).get(timeOut.getAmount(), timeOut.getUnit());
            } else {
                CompletableFuture.runAsync(parallelForEachStream, service).get();
            }
        } catch (Exception var8) {
            throw new RuntimeException(var8);
        } finally {
            service.shutdownNow();
        }

    }

    public void runInParallel(Runnable parallelForEachStream) {
        this.runInParallel(parallelForEachStream, (Time) null);
    }

    public static final class Time {

        private final long amount;
        private final TimeUnit unit;

        @Generated
        public Time(long amount, TimeUnit unit) {
            this.amount = amount;
            this.unit = unit;
        }

        @Generated
        public long getAmount() {
            return this.amount;
        }

        @Generated
        public TimeUnit getUnit() {
            return this.unit;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof Time)) {
                return false;
            } else {
                Time other = (Time) o;
                if (this.getAmount() != other.getAmount()) {
                    return false;
                } else {
                    Object this$unit = this.getUnit();
                    Object other$unit = other.getUnit();
                    if (this$unit == null) {
                        if (other$unit != null) {
                            return false;
                        }
                    } else if (!this$unit.equals(other$unit)) {
                        return false;
                    }

                    return true;
                }
            }
        }

        @Generated
        public int hashCode() {
            boolean PRIME = true;
            int result = 1;
            long $amount = this.getAmount();
            result = result * 59 + (int) ($amount >>> 32 ^ $amount);
            Object $unit = this.getUnit();
            result = result * 59 + ($unit == null ? 43 : $unit.hashCode());
            return result;
        }

        @Generated
        public String toString() {
            long var10000 = this.getAmount();
            return "AsyncExecutor.Time(amount=" + var10000 + ", unit=" + this.getUnit() + ")";
        }
    }
}

