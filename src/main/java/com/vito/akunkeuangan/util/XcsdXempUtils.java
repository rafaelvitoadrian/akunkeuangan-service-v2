package com.vito.akunkeuangan.util;

import com.vito.akun.xemp.utilis.XempUtils;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.Consumer;
import java.util.function.Supplier;
import lombok.Generated;

public class XcsdXempUtils {

    public static LocalDate toLocalDate(int xempDate) {
        try {
            return XempUtils.toLocalDate(xempDate);
        } catch (IllegalArgumentException var2) {
            throw new RuntimeException(var2);
        }
    }

    public static LocalDateTime toLocalDateTime(long xempDateTime) {
        try {
            return XempUtils.toLocalDateTime(xempDateTime);
        } catch (IllegalArgumentException var3) {
            throw new RuntimeException(var3);
        }
    }

    public static void setXempDate(Consumer<Integer> setterMethod, Supplier<LocalDate> getter) {
        LocalDate date = (LocalDate) Misc.nullableOf(getter);
        if (date != null) {
            setterMethod.accept(XempUtils.toXempDate(date));
        }

    }

    public static <T> void setIfNotNull(Consumer<T> setter, Supplier<T> getter) {
        T value = Misc.nullableOf(getter);
        if (value != null) {
            setter.accept(value);
        }

    }

    @Generated
    private XcsdXempUtils() {
    }
}
