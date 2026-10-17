package com.vito.akunkeuangan.kernel.validation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.apache.commons.lang3.tuple.Pair;
import org.jboss.logging.Logger;

public class ValidationEngine {
    private static final Logger LOGGER = Logger.getLogger(ValidationEngine.class);
    private final List<Pair<ValidationContext, ValidationRuleFactory>> validationContextList;
    private final ValidationStrategy validationStrategy;
    public static final ValidationStrategy FAIL_AT_FIRST = () -> {
        return true;
    };
    public static final ValidationStrategy CONTINUE_AFTER_FAILURE = () -> {
        return false;
    };

    private ValidationEngine(List<Pair<ValidationContext, ValidationRuleFactory>> validationContextList, ValidationStrategy validationStrategy) {
        this.validationContextList = validationContextList;
        this.validationStrategy = validationStrategy;
    }

    public Collection<ValidationResult> validate() {
        Collection<ValidationResult> validationResults = new ArrayList();
        this.validationContextList.stream().allMatch((entry) -> {
            return this.validate(validationResults, (ValidationContext)entry.getKey(), ((ValidationRuleFactory)entry.getValue()).getRules());
        });
        return validationResults;
    }

    public List<Pair<ValidationContext, ValidationRuleFactory>> getValidationContextList() {
        return Collections.unmodifiableList(this.validationContextList);
    }

    private boolean validate(Collection<ValidationResult> validationResults, ValidationContext context, Collection<ValidationRule<ValidationContext>> rules) {
        return rules.stream().allMatch((rule) -> {
            ValidationResult result = rule.validate(context);
            this.logRuleExecution(rule, result);
            validationResults.add(result);
            return result.isOk() || result.isIncomplete() || !this.validationStrategy.failAtFirst();
        });
    }

    private void logRuleExecution(ValidationRule rule, ValidationResult result) {
        if (!result.isOk()) {
            Logger var10000 = LOGGER;
            String var10001 = rule.getClass().getName();
            var10000.debug("Validation rule: " + var10001 + " returned error message : '" + (result.getErrorMessage().isPresent() ? (String)result.getErrorMessage().get() : "") + "' and validation error code description: " + (result.getValidationErrorCode().isPresent() ? ((ValidationErrorCode)result.getValidationErrorCode().get()).getDescription() : ""));
        }

    }

    public static ValidationResult evaluateResults(Collection<ValidationResult> results) {
        return (ValidationResult)results.stream().filter((result) -> {
            return !result.isOk();
        }).reduce(ValidationResult.ACCUMULATOR).orElse(ValidationResult.VALIDATION_OK);
    }

    public static ValidationEngineBuilder builder() {
        return new ValidationEngineBuilder();
    }

    public interface ValidationStrategy {
        boolean failAtFirst();
    }

    public static class ValidationEngineBuilder {
        private final List<Pair<ValidationContext, ValidationRuleFactory>> validationContextList = new ArrayList();
        private ValidationStrategy validationStrategy = () -> {
            return true;
        };

        public ValidationEngineBuilder() {
        }

        @SafeVarargs
        public final <T extends ValidationContext> ValidationEngineBuilder addValidationContext(T context, ValidationRuleFactory<T> validationRuleProvider, ValidationRuleFactory<T>... otherValidationRuleProviders) {
            this.addValidationContextToList(context, validationRuleProvider);
            if (otherValidationRuleProviders != null) {
                Arrays.stream(otherValidationRuleProviders).forEach((provider) -> {
                    this.addValidationContextToList(context, provider);
                });
            }

            return this;
        }

        @SafeVarargs
        public final <T extends ValidationContext> ValidationEngineBuilder addValidationContext(T context, ExcludedRules excludedRules, ValidationRuleFactory<T> validationRuleProvider, ValidationRuleFactory<T>... otherValidationRuleProviders) {
            this.addValidationContextToList(context, validationRuleProvider);
            if (otherValidationRuleProviders != null) {
                Arrays.stream(otherValidationRuleProviders).forEach((provider) -> {
                    this.addValidationContextToList(context, provider);
                });
            }

            return this;
        }

        public ValidationEngineBuilder withValidationStrategy(ValidationStrategy validationStrategy) {
            this.validationStrategy = validationStrategy;
            return this;
        }

        private <T extends ValidationContext> void addValidationContextToList(T context, ValidationRuleFactory<T> validationRuleProvider) {
            this.validationContextList.add(Pair.of(context, validationRuleProvider));
        }

        public <T extends ValidationContext> ValidationEngineBuilder addValidationContexts(T context, Collection<ValidationRuleFactory<T>> validationRuleProviders) {
            validationRuleProviders.forEach((provider) -> {
                this.addValidationContextToList(context, provider);
            });
            return this;
        }

        public ValidationEngine build() {
            return new ValidationEngine(this.validationContextList, this.validationStrategy);
        }
    }
}

