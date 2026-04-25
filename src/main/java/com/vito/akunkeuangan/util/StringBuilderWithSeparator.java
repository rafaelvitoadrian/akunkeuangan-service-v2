package com.vito.akunkeuangan.util;

import java.util.function.Supplier;

public class StringBuilderWithSeparator {
    private final StringBuilder stringBuilder = new StringBuilder();
    private final String separator;

    public StringBuilderWithSeparator(String separator) {
        this.separator = separator;
    }

    public void append(Object value) {
        if (this.stringBuilder.length() > 0) {
            this.stringBuilder.append(this.separator);
        }

        this.stringBuilder.append(value);
    }

    public void appendIfNotNull(Supplier<Object> getter) {
        Object value = Misc.nullableOf(getter);
        if (value != null) {
            this.append(value);
        }

    }

    public String toString() {
        return this.stringBuilder.toString();
    }
}
