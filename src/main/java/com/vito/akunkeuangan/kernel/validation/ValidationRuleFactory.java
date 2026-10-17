package com.vito.akunkeuangan.kernel.validation;

import java.util.Collection;

public interface ValidationRuleFactory<T extends ValidationContext> {
    Collection<ValidationRule<T>> getRules();
}
