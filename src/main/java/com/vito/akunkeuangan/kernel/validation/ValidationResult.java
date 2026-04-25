package com.vito.akunkeuangan.kernel.validation;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.BinaryOperator;
import lombok.Generated;

public class ValidationResult {
    public static final BinaryOperator<ValidationResult> ACCUMULATOR = ValidationResult::add;
    public static final ValidationResult VALIDATION_OK = new ValidationResult();
    public static final ValidationResult VALIDATION_INCOMPLETE;
    private final Map<ValidationErrorCode, String> errors;
    private final Exception exception;
    private String validatedObjectIdentifier;

    public ValidationResult(Map<ValidationErrorCode, String> errors, Exception e) {
        this.errors = Collections.unmodifiableMap(errors);
        this.exception = e;
    }

    public ValidationResult(Map<ValidationErrorCode, String> errors) {
        this.errors = Collections.unmodifiableMap(errors);
        this.exception = null;
    }

    public ValidationResult(ValidationErrorCode validationErrorCode, Exception e) {
        this(createMap(validationErrorCode, e.getMessage()), e);
    }

    public ValidationResult(ValidationErrorCode validationErrorCode, String errorMessage) {
        this(createMap(validationErrorCode, errorMessage));
    }

    public ValidationResult() {
        this(Collections.emptyMap());
    }

    public Optional<ValidationErrorCode> getValidationErrorCode() {
        Iterator<ValidationErrorCode> iterator = this.errors.keySet().iterator();
        return Optional.ofNullable(iterator.hasNext() ? (ValidationErrorCode)iterator.next() : null);
    }

    public Optional<String> getErrorMessage() {
        Iterator<String> iterator = this.errors.values().iterator();
        return Optional.ofNullable(iterator.hasNext() ? (String)iterator.next() : null);
    }

    public boolean isOk() {
        return this.errors.size() == 0;
    }

    public boolean isFailure() {
        return !this.isOk();
    }

    public boolean isIncomplete() {
        return VALIDATION_INCOMPLETE == this;
    }

    public ValidationResult add(ValidationResult otherResult) {
        Map<ValidationErrorCode, String> newErrorMap = new HashMap(this.getErrors());
        newErrorMap.putAll(otherResult.getErrors());
        return new ValidationResult(newErrorMap, otherResult.getException());
    }

    private static Map<ValidationErrorCode, String> createMap(ValidationErrorCode validationErrorCode, String errorMessage) {
        Map<ValidationErrorCode, String> errors = new HashMap();
        errors.put(validationErrorCode, errorMessage);
        return errors;
    }

    @Generated
    public Map<ValidationErrorCode, String> getErrors() {
        return this.errors;
    }

    @Generated
    public Exception getException() {
        return this.exception;
    }

    @Generated
    public String getValidatedObjectIdentifier() {
        return this.validatedObjectIdentifier;
    }

    @Generated
    public void setValidatedObjectIdentifier(String validatedObjectIdentifier) {
        this.validatedObjectIdentifier = validatedObjectIdentifier;
    }

    static {
        VALIDATION_INCOMPLETE = new ValidationResult(CoreValidationErrorCode.INCOMPLETE, "Incomplete");
    }
}

