package com.vito.akunkeuangan.kernel.validation;

import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Contract;

public final class ValidationRuleHelper {
    public static final ValidationResult evaluate(UnaryOperator<ValidationResult>... tests) {
        ValidationResult result = ValidationResult.VALIDATION_OK;
        UnaryOperator[] var2 = tests;
        int var3 = tests.length;

        for(int var4 = 0; var4 < var3; ++var4) {
            UnaryOperator<ValidationResult> test = var2[var4];
            result = (ValidationResult)test.apply(result);
            if (!result.isOk()) {
                break;
            }
        }

        return result;
    }

    public static final <T> UnaryOperator<ValidationResult> test(T valueToTest, Predicate<T> predicate, Supplier<ValidationResult> supplier) {
        return (combinedResult) -> {
            return predicate.test(valueToTest) ? ValidationResult.VALIDATION_OK : (ValidationResult)supplier.get();
        };
    }

    public static final <T> UnaryOperator<ValidationResult> testIf(T valueToTest, Supplier<Boolean> precondition, Predicate<T> predicate, Supplier<ValidationResult> supplier) {
        return (combinedResult) -> {
            return (Boolean)precondition.get() && !predicate.test(valueToTest) ? (ValidationResult)supplier.get() : ValidationResult.VALIDATION_OK;
        };
    }

    public static final <P, R> UnaryOperator<ValidationResult> test(P valueToTest1, R valueToTest2, BiFunction<P, R, Boolean> predicate, Supplier<ValidationResult> supplier) {
        return (combinedResult) -> {
            return (Boolean)predicate.apply(valueToTest1, valueToTest2) ? ValidationResult.VALIDATION_OK : (ValidationResult)supplier.get();
        };
    }

    public static final <T, U> UnaryOperator<ValidationResult> test(T valueToTest1, U valueToTest2, BiPredicate<T, U> predicate, Supplier<ValidationResult> supplier) {
        return (combinedResult) -> {
            return predicate.test(valueToTest1, valueToTest2) ? ValidationResult.VALIDATION_OK : (ValidationResult)supplier.get();
        };
    }

    public static final <T> UnaryOperator<ValidationResult> test(Optional<T> valueToTest, Predicate<T> predicate, Supplier<ValidationResult> supplier) {
        return (combinedResult) -> {
            Objects.requireNonNull(predicate);
            return (ValidationResult)valueToTest.map(predicate::test).filter((result) -> {
                return !result;
            }).map((result) -> {
                return (ValidationResult)supplier.get();
            }).orElse(ValidationResult.VALIDATION_OK);
        };
    }

    public static final <T> UnaryOperator<ValidationResult> test(T valueToTest, boolean shouldTest, Predicate<T> predicate, Supplier<ValidationResult> supplier) {
        return (combinedResult) -> {
            return shouldTest ? (predicate.test(valueToTest) ? ValidationResult.VALIDATION_OK : (ValidationResult)supplier.get()) : ValidationResult.VALIDATION_OK;
        };
    }

    public static final <T> UnaryOperator<ValidationResult> test(T valueToTest, Predicate<T> shouldTest, Predicate<T> predicate, Supplier<ValidationResult> supplier) {
        return test(valueToTest, shouldTest.test(valueToTest), predicate, supplier);
    }

    public static final Supplier<ValidationResult> createGenericResult(String errorMessage) {
        return () -> {
            return new ValidationResult(CoreValidationErrorCode.GENERAL_001, errorMessage);
        };
    }

    public static final Supplier<ValidationResult> createGenericResult(Supplier<String> errorMessageSupplier) {
        return () -> {
            return new ValidationResult(CoreValidationErrorCode.GENERAL_001, (String)errorMessageSupplier.get());
        };
    }

    public static final Supplier<ValidationResult> createResult(ValidationErrorCode code, String errorMessage) {
        return () -> {
            return new ValidationResult(code, errorMessage);
        };
    }

    public static final <T> Predicate<T> not(Predicate<T> p) {
        return p.negate();
    }

    public static final <T> Predicate<T> and(Predicate<T> p1, Predicate<T> p2, Predicate<T>... pn) {
        Predicate<T> temp = p1.and(p2);
        Predicate[] var4 = pn;
        int var5 = pn.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            Predicate<T> predicate = var4[var6];
            temp = temp.and(predicate);
        }

        return temp;
    }

    public static final <T, U> BiPredicate<T, U> not(BiPredicate<T, U> p) {
        return p.negate();
    }

    public static final <T> BiFunction<T, T, Boolean> and(BiFunction<T, T, Boolean> p1, BiFunction<T, T, Boolean> p2, BiFunction<T, T, Boolean>... pn) {
        BiFunction<T, T, Boolean> temp = and(p1, p2);
        BiFunction[] var4 = pn;
        int var5 = pn.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            BiFunction<T, T, Boolean> predicate = var4[var6];
            temp = and(temp, predicate);
        }

        return temp;
    }

    private static final <T> BiFunction<T, T, Boolean> and(BiFunction<T, T, Boolean> p1, BiFunction<T, T, Boolean> p2) {
        Objects.requireNonNull(p1);
        Objects.requireNonNull(p2);
        return (a, b) -> {
            return (Boolean)p1.apply(a, b) && (Boolean)p2.apply(a, b);
        };
    }

    private static final <T> BiFunction<T, T, Boolean> or(BiFunction<T, T, Boolean> p1, BiFunction<T, T, Boolean> p2) {
        Objects.requireNonNull(p1);
        Objects.requireNonNull(p2);
        return (a, b) -> {
            return (Boolean)p1.apply(a, b) || (Boolean)p2.apply(a, b);
        };
    }

    public static final <T> Predicate<T> or(Predicate<T> p1, Predicate<T> p2, Predicate<T>... pn) {
        Predicate<T> temp = p1.or(p2);
        Predicate[] var4 = pn;
        int var5 = pn.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            Predicate<T> predicate = var4[var6];
            temp = temp.or(predicate);
        }

        return temp;
    }

    public static final <T> BiFunction<T, T, Boolean> or(BiFunction<T, T, Boolean> p1, BiFunction<T, T, Boolean> p2, BiFunction<T, T, Boolean>... pn) {
        BiFunction<T, T, Boolean> temp = or(p1, p2);
        BiFunction[] var4 = pn;
        int var5 = pn.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            BiFunction<T, T, Boolean> predicate = var4[var6];
            temp = or(temp, predicate);
        }

        return temp;
    }

    public static final <T, R> Predicate<T> valueExists(Function<T, R> function) {
        return (object) -> {
            return Objects.nonNull(function.apply(object));
        };
    }

    public static final <T> Predicate<T> valueExists() {
        return Objects::nonNull;
    }

    public static final <T, R> Predicate<T> valueDoesNotExist(Function<T, R> function) {
        return (object) -> {
            return Objects.isNull(function.apply(object));
        };
    }

    public static final <T> Predicate<T> valueDoesNotExist() {
        return Objects::isNull;
    }

    public static final <T> Predicate<Optional<T>> optionalValueDoesNotExist() {
        return (value) -> {
            return !value.isPresent();
        };
    }

    public static final <T, R> Predicate<T> optionalValueDoesNotExist(Function<T, Optional<R>> function) {
        return (value) -> {
            return !((Optional)function.apply(value)).isPresent();
        };
    }

    public static final <T, R> BiFunction<T, T, Boolean> isNotModified(Function<T, R> method) {
        return (object1, object2) -> {
            return Objects.equals(method.apply(object1), method.apply(object2));
        };
    }

    public static final <T> BiFunction<T, T, Boolean> isNotModified() {
        return Objects::equals;
    }

    public static final <T> BiFunction<T, T, Boolean> isModified() {
        return (object1, object2) -> {
            return !Objects.equals(object1, object2);
        };
    }

    @Contract("true,_,_->fail")
    public static final void check(boolean condition, String message, Object... args) {
        if (condition) {
            throw new AkunValidationException(ErrorMessages.msg(message, args));
        }
    }

    @Contract("true,_,_,_->fail")
    public static final void check(boolean condition, String message, ValidationError error, Object... args) {
        if (condition) {
            throw new AkunValidationException(ErrorMessages.msg(message, args), error.getSwiftCode());
        }
    }

    public static final boolean isTooLong(String fieldValue, int maxLength) {
        return StringUtils.isNotBlank(fieldValue) && fieldValue.length() > maxLength;
    }

    public static final boolean isNotTooLong(String fieldValue, int maxLength) {
        return StringUtils.isBlank(fieldValue) || fieldValue.length() <= maxLength;
    }

    public static final Predicate<String> lengthInRange(int start, int end) {
        return (value) -> {
            return (Boolean)Optional.ofNullable(value).map(String::length).map((length) -> {
                return start <= length && length <= end;
            }).orElse(false);
        };
    }

    private ValidationRuleHelper() {
        throw new UnsupportedOperationException();
    }
}

