package com.vito.akunkeuangan.persistence.audit;

import lombok.Generated;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;

public class DualLogger {

    private final AkunLogger akunLogger;
    private final Logger log;

    public void logError(String error, Throwable exception) {
        this.log.error(error, exception);
        this.akunLogger.eventError(this.errorMsg(error, exception));
    }

    private String errorMsg(String error, Throwable exception) {
        return error + " Failure:" + ExceptionUtils.getMessage(exception);
    }

    public void logError(String error, String businessIdentifier, Exception exception) {
        this.log.error(error, exception);
        this.akunLogger.eventError(this.errorMsg(error, exception), businessIdentifier);
    }

    public void logError(String error) {
        this.log.error(error);
        this.akunLogger.eventError(error);
    }

    public void logWarning(String msg) {
        this.log.warn(msg);
        this.akunLogger.eventWarn(msg);
    }

    public void logWarning(String msg, String businessIdentifier) {
        this.log.warn(msg);
        this.akunLogger.eventWarn(msg, businessIdentifier);
    }

    public void logWarning(String msg, Exception exception) {
        this.log.warn(msg, exception);
        this.akunLogger.eventWarn(msg + " Failure:" + ExceptionUtils.getMessage(exception));
    }

    public void logWarning(String msg, String businessIdentifier, Exception exception) {
        this.log.warn(msg, exception);
        this.akunLogger.eventWarn(msg, businessIdentifier);
    }

    public void logResult(String msg) {
        this.log.info(msg);
        this.akunLogger.eventResult(msg);
    }

    public static DualLogger of(AkunLogger akunLogger, Logger log) {
        return new DualLogger(akunLogger, log);
    }

    @Generated
    public DualLogger(AkunLogger akunLogger, Logger log) {
        this.akunLogger = akunLogger;
        this.log = log;
    }
}

