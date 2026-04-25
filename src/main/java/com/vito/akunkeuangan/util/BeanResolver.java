package com.vito.akunkeuangan.util;

import org.jetbrains.annotations.NotNull;

import java.io.Serializable;

public interface BeanResolver extends Serializable {
    <T> T beanInCurrentContext(@NotNull Class<T> var1);

    Object beanInCurrentContextByName(@NotNull String var1);
}