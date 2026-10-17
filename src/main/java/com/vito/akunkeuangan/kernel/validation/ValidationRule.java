package com.vito.akunkeuangan.kernel.validation;

public interface ValidationRule<T extends ValidationContext> {
    ValidationResult validate(T var1);
}
