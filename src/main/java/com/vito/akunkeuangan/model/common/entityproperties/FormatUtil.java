package com.vito.akunkeuangan.model.common.entityproperties;


import com.google.common.base.Strings;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Function;
import java.util.function.Supplier;

import com.vito.akunkeuangan.util.Misc;
import lombok.Generated;

public class FormatUtil {
    static final String DATE_FORMAT = "yyyyMMdd";
    public static final DateTimeFormatter LOCALDATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
    static final String PREFIX_DATE = "date://";
    static final String PREFIX_TIME = "time://";
    static final String PREFIX_NUMBER = "number://";
    static final String PREFIX_ENUM = "enum://";
    public static final String YES = "Yes";
    public static final String NO = "No";
    public static final Function<Boolean, String> BOOLEAN_TO_YES_OR_NO = (b) -> {
        return b ? "Yes" : "No";
    };

    public static String formatEnum(String enumValue) {
        return Strings.isNullOrEmpty(enumValue) ? "" : "enum://" + enumValue;
    }

    public static String formatDate(Supplier<LocalDate> supplier) {
        return (String) Misc.optionalOf(supplier).map((v) -> {
            return "date://" + LOCALDATE_FORMATTER.format(v);
        }).orElse("");
    }

    public static String formatDateTime(Supplier<LocalDateTime> supplier) {
        return (String)Misc.optionalOf(supplier).map(Misc.TO_GMT).map((v) -> {
            return "date://" + v.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        }).orElse("");
    }

    public static String formatTime(Supplier<LocalDateTime> supplier) {
        return (String)Misc.optionalOf(supplier).map(Misc.TO_GMT).map((v) -> {
            return "time://" + v.format(DateTimeFormatter.ISO_LOCAL_TIME);
        }).orElse("");
    }

    public static String formatBigDecimal(Supplier<BigDecimal> supplier) {
        return (String)Misc.optionalOf(supplier).map((v) -> {
            return "number://" + v.toPlainString();
        }).orElse(null);
    }

    public static String formatBoolean(Supplier<Boolean> supplier) {
        return (String)Misc.optionalOf(supplier).map((v) -> {
            return v ? "Yes" : "No";
        }).orElse("No");
    }

    public static String toString(Supplier<Object> supplier) {
        return (String)Misc.optionalOf(supplier).map(Object::toString).orElse("");
    }

    @Generated
    private FormatUtil() {
    }
}

