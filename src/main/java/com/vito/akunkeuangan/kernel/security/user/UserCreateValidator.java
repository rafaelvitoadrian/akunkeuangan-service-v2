package com.vito.akunkeuangan.kernel.security.user;

import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.kernel.validation.CoreValidationErrorCode;
import com.vito.akunkeuangan.kernel.validation.ValidationResult;
import com.vito.akunkeuangan.kernel.validation.Validator;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserCreateValidator implements Validator<UserPO> {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UserCreateValidator.class);
    @Autowired
    protected UserAccountValidator validator;
    @Override
    public ValidationResult validate(UserPO object) {
        try {
            this.validator.validateNewUserAccount(object);
        } catch (RuntimeException var3) {
            log.error("User account validation failed", var3);
            return new ValidationResult(CoreValidationErrorCode.GENERAL_001, var3.getMessage());
        }

        return ValidationResult.VALIDATION_OK;
    }
}
