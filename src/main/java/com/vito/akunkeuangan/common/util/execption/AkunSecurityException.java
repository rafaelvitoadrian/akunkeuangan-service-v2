package com.vito.akunkeuangan.common.util.execption;

public class AkunSecurityException extends AkunException{
    public AkunSecurityException(String message) {
        super(message);
    }

    public AkunLoggable.AkunLogLevel getLogLevel() {
        return AkunLogLevel.INFO;
    }
}

