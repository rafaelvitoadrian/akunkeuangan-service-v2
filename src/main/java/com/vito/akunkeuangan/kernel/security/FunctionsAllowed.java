package com.vito.akunkeuangan.kernel.security;

import java.lang.annotation.*;

@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface FunctionsAllowed {
    FunctionAllowed[] value() default {};
}