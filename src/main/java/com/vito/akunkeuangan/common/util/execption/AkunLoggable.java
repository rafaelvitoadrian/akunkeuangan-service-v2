package com.vito.akunkeuangan.common.util.execption;

public interface AkunLoggable {
    AkunLogLevel getLogLevel();

    public static enum AkunLogLevel {
        INFO,
        DEBUG,
        ERROR,
        WARNING;

        private AkunLogLevel() {
        }
    }
}
