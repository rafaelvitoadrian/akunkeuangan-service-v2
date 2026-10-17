package com.vito.akunkeuangan.common.util.execption;

public class AkunException extends AbstractSystemException implements AkunLoggable {
    private static final AkunLoggable.AkunLogLevel logLevel;

    public AkunException(Throwable cause) {
        super(cause);
    }

    public AkunException(String message, Throwable cause) {
        super(message, cause);
    }

    public AkunException(String message) {
        super(message);
    }

    public AkunLoggable.AkunLogLevel getLogLevel() {
        return logLevel;
    }

    static {
        logLevel = AkunLogLevel.ERROR;
    }
}
