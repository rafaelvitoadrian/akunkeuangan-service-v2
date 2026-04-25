package com.vito.akunkeuangan.kernel.validation;

public interface Validator<T> {
    ValidationResult validate(T var1);
}

