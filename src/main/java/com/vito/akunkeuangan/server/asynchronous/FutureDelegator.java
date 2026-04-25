package com.vito.akunkeuangan.server.asynchronous;


import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FutureDelegator implements Future<Object> {

    private final Future<?> future;

    public FutureDelegator(Future<?> future) {
        this.future = future;
    }

    public Object get() throws InterruptedException, ExecutionException {
        AsyncResult<?> asyncResult = (AsyncResult) this.future.get();
        return asyncResult == null ? null : asyncResult.get();
    }

    public Object get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        AsyncResult<?> asyncResult = (AsyncResult) this.future.get(timeout, unit);
        return asyncResult == null ? null : asyncResult.get();
    }

    public boolean cancel(boolean mayInterruptIfRunning) {
        return this.future.cancel(mayInterruptIfRunning);
    }

    public boolean isCancelled() {
        return this.future.isCancelled();
    }

    public boolean isDone() {
        return this.future.isDone();
    }
}

