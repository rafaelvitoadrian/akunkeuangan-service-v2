package com.vito.akunkeuangan.kernel.validation;


import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import javax.inject.Inject;
import lombok.Generated;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidationExecutor {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(ValidationExecutor.class);
    @Autowired
    private BeanValidator beanValidator;

    public ValidationExecutor() {
    }

    @Autowired
    public void setBeanValidator(BeanValidator beanValidator) {
        this.beanValidator = beanValidator;
    }

    public Collection<ValidationResult> executeAndGetResults(ValidationEngine engine) {
        List<ValidationResult> validationResults = new ArrayList();
        validationResults.addAll(processValidationResult(this.validateWithBeanValidator(engine.getValidationContextList())));
        if (validationResults.isEmpty()) {
            try {
                validationResults.addAll(processValidationResult(engine.validate()));
            } catch (Exception var4) {
                log.error("Validation execution could not complete.", var4);
                validationResults.add(new ValidationResult(CoreValidationErrorCode.INCOMPLETE, var4.getMessage()));
            }
        }

        return validationResults;
    }

    public ValidationResult executeAndGetResult(ValidationEngine engine) {
        return ValidationEngine.evaluateResults(this.executeAndGetResults(engine));
    }

    public void execute(ValidationEngine engine) {
        AkunValidationRuleException.throwIfNeeded(this.executeAndGetResult(engine));
    }

    private Collection<ValidationResult> validateWithBeanValidator(List<Pair<ValidationContext, ValidationRuleFactory>> validationContextList) {
        Collection<ValidationResult> validationResults = new ArrayList();
        validationContextList.stream().anyMatch((entry) -> {
            ValidationResult validationResult = this.beanValidator.validate(entry.getKey());
            validationResults.add(validationResult);
            return !validationResult.isOk();
        });
        return validationResults;
    }

    private static Collection<ValidationResult> processValidationResult(Collection<ValidationResult> results) {
        Collection<ValidationResult> res = (Collection)results.stream().filter((result) -> {
            return !result.isOk() && CoreValidationErrorCode.INCOMPLETE != result.getValidationErrorCode().get();
        }).collect(Collectors.toList());
        return !res.isEmpty() ? res : (Collection)results.stream().filter((result) -> {
            return !result.isOk();
        }).collect(Collectors.toList());
    }

    public <T extends ValidationContext> void execute(T context, ValidationRule<T> validationRule, ValidationRule<T>... rest) {
        AkunValidationRuleException.throwIfNeeded(this.executeAndGetResult(context, validationRule, rest));
    }

    public <T extends ValidationContext> ValidationResult executeAndGetResult(T context, ValidationRule<T> validationRule, ValidationRule<T>... rest) {
        return this.executeAndGetResult(ValidationEngine.builder().addValidationContext(context, () -> {
            return Lists.asList(validationRule, rest);
        }, new ValidationRuleFactory[0]).build());
    }

    public <T extends ValidationContext> void execute(T context, Collection<ValidationRule<T>> validationRules) {
        AkunValidationRuleException.throwIfNeeded(this.executeAndGetResult(context, validationRules));
    }

    public <T extends ValidationContext> ValidationResult executeAndGetResult(T context, Collection<ValidationRule<T>> validationRules) {
        return this.executeAndGetResult(ValidationEngine.builder().addValidationContext(context, () -> {
            return validationRules;
        }, new ValidationRuleFactory[0]).build());
    }

    public <T extends ValidationContext> void execute(T context, ValidationRuleFactory<T> validationRuleFactory, ValidationRuleFactory<T>... rest) {
        AkunValidationRuleException.throwIfNeeded(this.executeAndGetResult(context, validationRuleFactory, rest));
    }

    public <T extends ValidationContext> ValidationResult executeAndGetResult(T context, ValidationRuleFactory<T> validationRuleFactory, ValidationRuleFactory<T>... rest) {
        return this.executeAndGetResult(ValidationEngine.builder().addValidationContext(context, validationRuleFactory, rest).build());
    }

    public void execute(List<Pair<ValidationContext, ValidationRuleFactory>> validationRuleFactories) {
        AkunValidationRuleException.throwIfNeeded(this.executeAndGetResult(validationRuleFactories));
    }

    public ValidationResult executeAndGetResult(List<Pair<ValidationContext, ValidationRuleFactory>> validationRuleFactories) {
        ValidationEngine.ValidationEngineBuilder builder = ValidationEngine.builder();
        validationRuleFactories.forEach((factory) -> {
            builder.addValidationContext((ValidationContext)factory.getKey(), (ValidationRuleFactory)factory.getValue(), new ValidationRuleFactory[0]);
        });
        return this.executeAndGetResult(builder.build());
    }

    public void execute(Pair<ValidationContext, ValidationRuleFactory> validationRuleFactory, Pair<ValidationContext, ValidationRuleFactory>... rest) {
        AkunValidationRuleException.throwIfNeeded(this.executeAndGetResult(validationRuleFactory, rest));
    }

    public ValidationResult executeAndGetResult(Pair<ValidationContext, ValidationRuleFactory> validationRuleFactory, Pair<ValidationContext, ValidationRuleFactory>... rest) {
        ValidationEngine.ValidationEngineBuilder builder = ValidationEngine.builder();
        Lists.asList(validationRuleFactory, rest).forEach((factory) -> {
            builder.addValidationContext((ValidationContext)factory.getKey(), (ValidationRuleFactory)factory.getValue(), new ValidationRuleFactory[0]);
        });
        return this.executeAndGetResult(builder.build());
    }
}

