package com.vito.akunkeuangan.common;

import com.vito.akunkeuangan.util.Misc;

import java.util.function.Supplier;

@FunctionalInterface
public interface ICopyableEntity<T> {
    T copyEntity();

    static <S extends ICopyableEntity> S copyNullable(Supplier<S> supplier) {
        return (S) Misc.optionalOf(supplier).map((c) -> {
            return (ICopyableEntity)c.copyEntity();
        }).orElse(null);
    }
}