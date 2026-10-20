package com.vito.akunkeuangan.kernel.security;

import java.lang.annotation.*;


@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface FunctionAllowed {
    String name() default "";

    long minimumAccessLevel() default 2L;
}
