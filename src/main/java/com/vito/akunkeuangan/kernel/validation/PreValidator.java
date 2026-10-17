package com.vito.akunkeuangan.kernel.validation;

import org.springframework.beans.factory.annotation.Autowired;

public abstract class PreValidator<T> implements Validator<T> {
    @Autowired
    private ValidationExecutor validationExecutor;

    public PreValidator() {
    }

    public ValidationResult validate(T entity) {
        return this.validationExecutor.executeAndGetResult(this.createEngine(this.resolve(entity)));
    }

    protected T resolve(T entity) {
        return entity;
    }

    private ValidationEngine createEngine(T entity) {
        ValidationEngine.ValidationEngineBuilder builder = ValidationEngine.builder();
        this.addValidationContexts(builder, entity);
        return builder.build();
    }

    protected abstract void addValidationContexts(ValidationEngine.ValidationEngineBuilder var1, T var2);
}
