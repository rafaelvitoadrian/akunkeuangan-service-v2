package com.vito.akunkeuangan.common;



import java.util.function.Supplier;

public class ExceptionUtils {
    public static void whenFalse(boolean expression, Supplier<Exception> e) {
        try {
            if (!expression) {
                throw (Exception)e.get();
            }
        } catch (Throwable var3) {
            try {
                throw var3;
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    public static void whenTrue(boolean expression, Supplier<Exception> e) {
        try {
            if (expression) {
                throw (Exception)e.get();
            }
        } catch (Throwable var3) {
            try {
                throw var3;
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    private ExceptionUtils() {
    }
}

