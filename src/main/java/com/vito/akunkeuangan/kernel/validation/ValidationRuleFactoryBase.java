package com.vito.akunkeuangan.kernel.validation;


import org.springframework.beans.factory.ObjectProvider;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Predicate;
import javax.annotation.PostConstruct;

public abstract class ValidationRuleFactoryBase<T extends ValidationContext> implements ValidationRuleFactory<T> {
    private static final boolean NO = false;
    private Predicate<ValidationRule> isExcludedValidationRule = (r) -> {
        return false;
    };
    private Collection<ValidationRule<T>> validationRules = new ArrayList();

    public ValidationRuleFactoryBase() {
    }

    @PostConstruct
    public void init() {
        this.initializeRules();
    }

    public Collection<ValidationRule<T>> getRules() {
        return this.validationRules;
    }

    protected abstract void initializeRules();

    protected void addRule(ValidationRule<T> validationRule) {
        if (this.isNotAnExcludedRule(validationRule)) {
            this.validationRules.add(validationRule);
        }

    }

    protected void addRules(ObjectProvider<ValidationRule<T>> rules) {
        rules.forEach(this::addRule);
    }

    protected void addRules(ValidationRule<T> validationRule, ValidationRule<T>... validationRules) {
        this.addRule(validationRule);
        Arrays.stream(validationRules).forEach(this::addRule);
    }

    protected void removeRule(ValidationRule<T> validationRule) {
        this.validationRules.remove(validationRule);
    }

    protected void removeRules(Collection<ValidationRule<T>> validationRules) {
        validationRules.forEach(this::removeRule);
    }

    protected void removeRules(ValidationRule<T> validationRule, ValidationRule<T>... validationRules) {
        this.removeRule(validationRule);
        Arrays.stream(validationRules).forEach(this::removeRule);
    }

    protected void addRules(Collection<ValidationRule<T>> validationRules) {
        validationRules.forEach(this::addRule);
    }

    protected void excludeRuleIf(Predicate<ValidationRule> validationRuleExclusionCondition) {
        this.isExcludedValidationRule = validationRuleExclusionCondition;
    }

    private boolean isNotAnExcludedRule(ValidationRule<T> validationRule) {
        return !this.isExcludedValidationRule.test(validationRule);
    }
}

