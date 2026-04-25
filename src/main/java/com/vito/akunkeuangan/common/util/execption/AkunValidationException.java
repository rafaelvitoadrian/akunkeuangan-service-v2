package com.vito.akunkeuangan.common.util.execption;

import java.util.List;

public class AkunValidationException extends AbstractSystemException implements AkunLoggable {
    private final String errorCode;
    private static final AkunLoggable.AkunLogLevel logLevel;

    public AkunValidationException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public AkunValidationException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = null;
    }

    public AkunValidationException(String message) {
        this(message, (String)null);
    }

    public AkunValidationException(Throwable e) {
        this(e.getMessage(), e);
    }

    public AkunValidationException(Throwable e, String errorCode) {
        super(e.getMessage(), e);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public AkunLoggable.AkunLogLevel getLogLevel() {
        return logLevel;
    }

    public static void aggregateAndThrow(List<AkunValidationException> exceptions) {
        exceptions.stream().reduce((e1, e2) -> {
            e1.addSuppressed(e2);
            return e1;
        }).ifPresent((e) -> {
            throw e;
        });
    }

    static {
        logLevel = AkunLogLevel.INFO;
    }
}
