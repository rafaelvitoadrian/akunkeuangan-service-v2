package com.vito.akunkeuangan.common.util;

public class Msg {
    public static final String WIN_EOL = "\r\n";
    public static final String IS_NULL = " is null";

    private Msg() {
    }

    public static String msgNull(String msg) {
        return msg + " is null";
    }
}
