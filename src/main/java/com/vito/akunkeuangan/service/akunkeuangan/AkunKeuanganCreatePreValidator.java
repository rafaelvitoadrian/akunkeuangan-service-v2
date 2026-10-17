package com.vito.akunkeuangan.service.akunkeuangan;

import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.kernel.akunkeuangan.validation.AkunCreateRuleFactory;
import com.vito.akunkeuangan.kernel.akunkeuangan.validation.AkunKeuanganContext;
import com.vito.akunkeuangan.kernel.validation.PreValidator;
import com.vito.akunkeuangan.kernel.validation.ValidationEngine;
import com.vito.akunkeuangan.kernel.validation.ValidationRuleFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AkunKeuanganCreatePreValidator extends PreValidator<AkunKeuanganPO> {
    @Autowired
    private AkunCreateRuleFactory akunCreateRuleFactory;
    public AkunKeuanganCreatePreValidator() {
    }
    protected void addValidationContexts(ValidationEngine.ValidationEngineBuilder builder, AkunKeuanganPO akun) {
        builder.addValidationContext(AkunKeuanganContext.builder().newAkunKeuangan(akun).build(),
                this.akunCreateRuleFactory, new ValidationRuleFactory[0]);
    }
}
