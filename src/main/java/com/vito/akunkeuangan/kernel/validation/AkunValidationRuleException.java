package com.vito.akunkeuangan.kernel.validation;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AkunValidationRuleException extends AkunValidationException {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(AkunValidationRuleException.class);
    private final Optional<ValidationErrorCode> validationErrorCode;

    public AkunValidationRuleException(String message, Optional<ValidationErrorCode> validationErrorCode) {
        super(message);
        this.validationErrorCode = validationErrorCode;
    }

    public static void throwIfNeeded(ValidationResult validationResult) {
        if (!validationResult.isOk()) {
            throw createFromValidationResult(validationResult);
        }
    }

    public static AkunValidationRuleException createFromValidationResult(ValidationResult res) {
        if (res.isOk()) {
            throw new IllegalArgumentException("Validation result is OK");
        } else {
            Set<Map.Entry<ValidationErrorCode, String>> entries = res.getErrors().entrySet();
            Map.Entry<ValidationErrorCode, String> result = (Map.Entry)entries.stream().filter((entry) -> {
                return entry.getKey() != CoreValidationErrorCode.INCOMPLETE;
            }).findFirst().orElse((Map.Entry)entries.iterator().next());
            if (!StringUtils.isEmpty(res.getValidatedObjectIdentifier())) {
                Logger var10000 = log;
                String var10001 = (String)result.getValue();
                var10000.debug(var10001 + " [" + res.getValidatedObjectIdentifier() + "]");
            }

            return new AkunValidationRuleException((String)result.getValue(), Optional.of((ValidationErrorCode)result.getKey()));
        }
    }

    public static AkunValidationRuleException createFromExceptionAndValidationErrorCode(Exception e, ValidationErrorCode code) {
        ValidationResult validationResult = new ValidationResult(code, e.getMessage());
        return createFromValidationResult(validationResult);
    }

    @Generated
    public Optional<ValidationErrorCode> getValidationErrorCode() {
        return this.validationErrorCode;
    }
}

