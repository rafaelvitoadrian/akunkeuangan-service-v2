package com.vito.akunkeuangan.common.util;

import com.vito.akunkeuangan.common.util.execption.AkunException;
import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import org.apache.commons.lang3.StringUtils;

import java.util.Optional;
import java.util.function.Function;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Contract;

public class AssertsValidator {
    private static final AkunExceptionThrowingAssertionsInternal validatingException = new AkunExceptionThrowingAssertionsInternal((errorMessage) -> {
        return new AkunValidationException(errorMessage);
    });

    public static AkunExceptionThrowingAssertionsInternal throwing(Function<String, ? extends RuntimeException> supplier) {
        return new AkunExceptionThrowingAssertionsInternal(supplier);
    }

    public static AkunExceptionThrowingAssertionsInternal throwingValidatingError() {
        return validatingException;
    }

    public static Object noNullMsg(Object obj, String msg) {
        return (new AkunExceptionThrowingAssertionsInternal()).noNullMsg(obj, msg);
    }

    public static Object noNull(Object obj, String msg) {
        return (new AkunExceptionThrowingAssertionsInternal()).noNull(obj, msg);
    }

    public static String noEmpty(String str, String msg) {
        return (new AkunExceptionThrowingAssertionsInternal()).noEmpty(str, msg);
    }

    public static String noBlank(String str, String msg) {
        return (new AkunExceptionThrowingAssertionsInternal()).noBlank(str, msg);
    }

    @Contract("_,true->fail")
    public static void whenTrue(String msg, boolean expression) {
        (new AkunExceptionThrowingAssertionsInternal()).whenTrue(msg, expression);
    }

    @Contract("_,false->fail")
    public static void whenFalse(String msg, boolean expression) {
        (new AkunExceptionThrowingAssertionsInternal()).whenFalse(msg, expression);
    }

    public static void verify(boolean expression, String msg) {
        (new AkunExceptionThrowingAssertionsInternal()).verify(expression, msg);
    }

    public static void validateArray(Object[] array, boolean checkEntries) {
        (new AkunExceptionThrowingAssertionsInternal()).validateArray(array, checkEntries);
    }

    public static void validateArray(Object[] array, boolean checkEntries, String paramString) {
        AssertsValidator.AkunExceptionThrowingAssertionsInternal.validateArray((new AkunExceptionThrowingAssertionsInternal()).exceptionSupplier, array, checkEntries, paramString);
    }

    public static void validateStringMinMax(String valueString, String paramName, int minLength, int maxLength) {
        AssertsValidator.AkunExceptionThrowingAssertionsInternal.validateStringMinMax(new AkunExceptionThrowingAssertionsInternal(), valueString, paramName, minLength, maxLength);
    }

    public static void validateSearchString(String searchString, String paramName) {
        (new AkunExceptionThrowingAssertionsInternal()).validateSearchString(searchString, paramName);
    }

    public static void nullValidate(String paramName, Object[] paramValues) {
        (new AkunExceptionThrowingAssertionsInternal()).nullValidate(paramName, paramValues);
    }

    public static void nullValidate(String paramName, Object paramValue) {
        (new AkunExceptionThrowingAssertionsInternal()).nullValidate(paramName, paramValue);
    }

    public static void nullValidate(String paramName, Object paramValue, boolean checkLen) {
        (new AkunExceptionThrowingAssertionsInternal()).nullValidate(paramName, paramValue, checkLen);
    }

    public static void validateIdent(String paramName, long ident) {
        (new AkunExceptionThrowingAssertionsInternal()).validateIdent(paramName, ident);
    }

    @Generated
    private AssertsValidator() {
    }

    public static class AkunExceptionThrowingAssertionsInternal {
        protected final Function<String, ? extends RuntimeException> exceptionSupplier;

        private AkunExceptionThrowingAssertionsInternal() {
            this.exceptionSupplier = (arg) -> {
                return new AkunException(arg);
            };
        }

        private AkunExceptionThrowingAssertionsInternal(Function<String, ? extends RuntimeException> suppliedException) {
            this.exceptionSupplier = suppliedException;
        }

        public Object noNullMsg(Object obj, String msg) {
            return Optional.ofNullable(obj).orElseThrow(() -> {
                return (RuntimeException)this.exceptionSupplier.apply(Msg.msgNull(msg));
            });
        }

        public Object noNull(Object obj, String msg) {
            return Optional.ofNullable(obj).orElseThrow(() -> {
                return (RuntimeException)this.exceptionSupplier.apply(msg);
            });
        }

        public String noEmpty(String str, String msg) {
            if (StringUtils.isEmpty(str)) {
                throw (RuntimeException)this.exceptionSupplier.apply(msg);
            } else {
                return str;
            }
        }

        public String noBlank(String str, String msg) {
            if (StringUtils.isBlank(str)) {
                throw (RuntimeException)this.exceptionSupplier.apply(msg);
            } else {
                return str;
            }
        }

        public void whenTrue(String message, boolean expression) {
            if (expression) {
                throw (RuntimeException)this.exceptionSupplier.apply(message);
            }
        }

        public void whenFalse(String msg, boolean expression) {
            if (!expression) {
                throw (RuntimeException)this.exceptionSupplier.apply(msg);
            }
        }

        public void verify(boolean expression, String msg) {
            if (!expression) {
                throw (RuntimeException)this.exceptionSupplier.apply(msg);
            }
        }

        public void validateArray(Object[] array, boolean checkEntries) {
            if (array == null) {
                throw (RuntimeException)this.exceptionSupplier.apply("Input array parameter of class is invalid: null pointer");
            } else if (array.length == 0 && checkEntries) {
                throw (RuntimeException)this.exceptionSupplier.apply("Input array parameter of class " + array.getClass().getName() + " is invalid: Array contains no entries");
            }
        }

        public static void validateArray(Function<String, ? extends RuntimeException> exceptionSupplier, Object[] array, boolean checkEntries, String paramString) {
            if (array == null) {
                throw (RuntimeException)exceptionSupplier.apply("Input array parameter of property " + paramString + " is invalid: null pointer");
            } else if (array.length == 0 && checkEntries) {
                throw (RuntimeException)exceptionSupplier.apply("Input array parameter of class " + array.getClass().getName() + " is invalid: Array contains no entries");
            }
        }

        public static void validateStringMinMax(AkunExceptionThrowingAssertionsInternal xcsdExceptionThrowingAssertionsInternal, String valueString, String paramName, int minLength, int maxLength) {
            xcsdExceptionThrowingAssertionsInternal.validateLengthParams(minLength, maxLength);
            if (maxLength != 0) {
                if (minLength != 0 || valueString != null && valueString.length() != 0) {
                    xcsdExceptionThrowingAssertionsInternal.nullValidate(paramName, (Object)valueString);
                    if (valueString.length() < minLength || valueString.length() > maxLength) {
                        throw (RuntimeException)xcsdExceptionThrowingAssertionsInternal.exceptionSupplier.apply("Illegal length of value '" + valueString + "'. '" + paramName + "' should contain minimum " + minLength + ", and maximum " + maxLength + " characters.");
                    }
                }
            }
        }

        public void validateSearchString(String searchString, String paramName) {
            this.nullValidate(paramName, (Object)searchString);
            if (searchString.length() == 0) {
                throw (RuntimeException)this.exceptionSupplier.apply("Illegal with empty search string in '" + paramName + "'.");
            } else if (searchString.length() >= 3 || searchString.length() <= 0) {
                String str = searchString.substring(1, searchString.length() - 1);
                if (str.contains("*") || str.contains("?")) {
                    throw (RuntimeException)this.exceptionSupplier.apply("Illegal usage of wildcard found in value '" + searchString + "' of parameter name '" + paramName + "'. Wildcard an only be placed first and/or last in the string to search for.");
                }
            }
        }

        public void nullValidate(String paramName, Object[] paramValues) {
            int i = 0;
            if (paramValues == null) {
                throw (RuntimeException)this.exceptionSupplier.apply(String.format("The value of parameter with name '%s' is null!", paramName));
            } else {
                Object[] var4 = paramValues;
                int var5 = paramValues.length;

                for(int var6 = 0; var6 < var5; ++var6) {
                    Object paramValue = var4[var6];
                    if (paramValue == null) {
                        throw (RuntimeException)this.exceptionSupplier.apply(String.format("The value of parameter with name '%s[%s]' is null!", paramName, i));
                    }

                    ++i;
                }

            }
        }

        public void nullValidate(String paramName, Object paramValue) {
            if (paramValue == null) {
                throw (RuntimeException)this.exceptionSupplier.apply("The value of parameter with name '" + paramName + "' is null!");
            }
        }

        public void nullValidate(String paramName, Object paramValue, boolean checkLen) {
            if (checkLen) {
                this.nullValidate(paramName, paramValue);
            }

            if (paramValue == null) {
                throw (RuntimeException)this.exceptionSupplier.apply("The value of parameter with name '" + paramName + "' is null!");
            }
        }

        public void validateIdent(String paramName, long ident) {
            if (!EntityObject.isValidId(ident)) {
                throw (RuntimeException)this.exceptionSupplier.apply("Parameter " + paramName + " must have a valid ident (>0). Ident=" + ident);
            }
        }

        private void validateLengthParams(int minLength, int maxLength) {
            if (minLength < 0 || maxLength < 0 || maxLength < minLength) {
                throw (RuntimeException)this.exceptionSupplier.apply("Invalid min/max parameters.");
            }
        }
    }
}