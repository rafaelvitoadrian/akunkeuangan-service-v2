package com.vito.akunkeuangan.kernel.akunkeuangan.validation.rules;

import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.system.ActivationTypePO;
import com.vito.akunkeuangan.jpa.system.IActivationType;
import com.vito.akunkeuangan.kernel.akunkeuangan.validation.AkunKeuanganContext;
import com.vito.akunkeuangan.kernel.validation.CoreValidationErrorCode;
import com.vito.akunkeuangan.kernel.validation.ValidationResult;
import com.vito.akunkeuangan.kernel.validation.ValidationRule;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import org.springframework.stereotype.Component;

@Component
public class AkunActivationTypeExist implements ValidationRule<AkunKeuanganContext> {
    @Override
    public ValidationResult validate(AkunKeuanganContext context) {
        AkunKeuanganPO akunKeuangan = context.getNewAkunKeuangan();
        ActivationTypePO activationTypePO = (ActivationTypePO) akunKeuangan.getLifecycleEntity().getActivationType();

        if (activationTypePO == null) {
            return new ValidationResult(
                    CoreValidationErrorCode.GENERAL_001,
                    this.getMsg()
            );
        }

        return ValidationResult.VALIDATION_OK;
    }

    private String getMsg() {
        return ErrorMessages.msg("general.validator.field.mandatory","Akun Name");
    }
}
