package com.vito.akunkeuangan.server.asynchronous;

public class AsyncResult<T> {

    private final T value;

    public AsyncResult(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}
