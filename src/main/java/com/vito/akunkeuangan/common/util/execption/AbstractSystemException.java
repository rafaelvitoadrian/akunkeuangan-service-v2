package com.vito.akunkeuangan.common.util.execption;

import com.vito.akunkeuangan.common.ExceptionTracking;

public abstract class AbstractSystemException extends RuntimeException {
    private final ExceptionTracking tracking = new ExceptionTracking();

    public AbstractSystemException() {
    }

    public AbstractSystemException(String message, Throwable cause) {
        super(message, cause);
    }

    public AbstractSystemException(String message) {
        super(message);
    }

    public AbstractSystemException(Throwable cause) {
        super(cause);
    }

    public AbstractSystemException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public String getId() {
        return this.tracking.getId();
    }

    public void setId(String id) {
        this.tracking.setId(id);
    }

    public boolean isLogged() {
        return this.tracking.isLogged();
    }

    public void setLogged(boolean logged) {
        this.tracking.setLogged(logged);
    }
}
