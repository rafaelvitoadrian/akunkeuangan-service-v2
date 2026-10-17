package com.vito.akunkeuangan.kernel.validation;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.validation.ConstraintViolation;
import javax.validation.Path;
import javax.validation.Payload;
import javax.validation.Validator;

import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class BeanValidator {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(BeanValidator.class);
    @Inject
    private Validator validator;

    public BeanValidator() {
    }

    public void setValidator(Validator validator) {
        this.validator = validator;
    }

    public ValidationResult validate(Object bean) {
        List<ValidationResult> errors = new ArrayList();
        this.validator.validate(bean, new Class[0]).stream().map((violation) -> {
            ValidationResult validationResult = handleCustomValidator(violation);
            if (validationResult.isOk()) {
                validationResult = handleStandardValidator(violation);
            }

            return validationResult;
        }).forEach((validationResult) -> {
            errors.add(validationResult);
        });
        ValidationResult returnedResult = errors.isEmpty() ? ValidationResult.VALIDATION_OK : (ValidationResult)errors.get(0);
        this.logError(returnedResult);
        return returnedResult;
    }

    private static ValidationResult handleCustomValidator(ConstraintViolation<?> violation) {
        Iterator var1 = violation.getConstraintDescriptor().getConstraintValidatorClasses().iterator();

        Class v;
        do {
            if (!var1.hasNext()) {
                return ValidationResult.VALIDATION_OK;
            }

            v = (Class)var1.next();
        } while(!ValidationResultValidator.class.isAssignableFrom(v));

        ValidationErrorCode errorCode = findValidationErrorCode(violation);
        return new ValidationResult(errorCode, violation.getMessage());
    }

    private static ValidationResult handleStandardValidator(ConstraintViolation<?> violation) {
        Set<Class<? extends Payload>> payloads = violation.getConstraintDescriptor().getPayload();
        ValidationResult validationResult = new ValidationResult(CoreValidationErrorCode.INCOMPLETE, "Invalid configuration");
        if (payloads.size() == 1) {
            Class<? extends Payload> payload = (Class)payloads.iterator().next();
            ValidationErrorCode errorCode = ErrorCodePayloads.getErrorCode(payload);
            validationResult = new ValidationResult(errorCode, ErrorMessages.msg(violation.getMessage()));
        }

        return validationResult;
    }

//    private static ValidationErrorCode findValidationErrorCode(ConstraintViolation<?> violation) {
//        Iterator var1 = violation.getPropertyPath().iterator();
//
//        String name;
//        do {
//            if (!var1.hasNext()) {
//                return CoreValidationErrorCode.GENERAL_001;
//            }
//
//            Path.Node node = (Path.Node)var1.next();
//            name = node.getName();
//        } while(!name.startsWith("errorCode#"));
//
//        String[] parts = name.split("#");
//
//        try {
//            return (ValidationErrorCode)Enum.valueOf(Class.forName(parts[1]), parts[2]);
//        } catch (ClassNotFoundException var6) {
//            log.trace("Could not create enum instance", var6);
//            return null;
//        }
//    }
@SuppressWarnings({"unchecked", "rawtypes"})
private static ValidationErrorCode findValidationErrorCode(ConstraintViolation<?> violation) {
    Iterator<Path.Node> var1 = violation.getPropertyPath().iterator();

    String name;
    do {
        if (!var1.hasNext()) {
            return CoreValidationErrorCode.GENERAL_001;
        }
        Path.Node node = var1.next();
        name = node.getName();
    } while (!name.startsWith("errorCode#"));

    String[] parts = name.split("#");

    try {
        Class enumType = Class.forName(parts[1]);
        return (ValidationErrorCode) Enum.valueOf(enumType, parts[2]);
    } catch (ClassNotFoundException e) {
        log.trace("Could not create enum instance", e);
        return null;
    }
}

    private void logError(ValidationResult error) {
        if (!error.isOk()) {
            log.info("Bean validation returned error message : {} and validation error code description: {}", error.getErrorMessage().orElse(""), error.getValidationErrorCode().map(ValidationErrorCode::getDescription).orElse(""));
        }

    }
}
