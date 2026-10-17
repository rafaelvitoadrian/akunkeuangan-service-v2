package com.vito.akunkeuangan.kernel.akunkeuangan.validation;

import com.vito.akunkeuangan.kernel.akunkeuangan.validation.rules.AkunAccountNameExist;
import com.vito.akunkeuangan.kernel.validation.ValidationRuleFactoryBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AkunCreateRuleFactory extends ValidationRuleFactoryBase<AkunKeuanganContext> {
    @Autowired
    private AkunAccountNameExist akunAccountNameExist;
    protected void initializeRules() {
        this.addRules(this.akunAccountNameExist);
    }
}
