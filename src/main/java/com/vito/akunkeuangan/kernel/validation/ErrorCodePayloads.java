package com.vito.akunkeuangan.kernel.validation;


import com.google.common.collect.ImmutableMap;
import javax.validation.Payload;

public final class ErrorCodePayloads {
    private static final ImmutableMap<Object, Object> MAP;

    public static ValidationErrorCode getErrorCode(Class<? extends Payload> errorCodePayloadClass) {
        return (ValidationErrorCode)MAP.get(errorCodePayloadClass);
    }

    private ErrorCodePayloads() {
    }

    static {
        MAP = ImmutableMap.builder().put(ErrorType.PayloadSettlementS003.class, CoreValidationErrorCode.SETTLEMENT_S003).put(ErrorType.PayloadSettlementS117.class, CoreValidationErrorCode.SETTLEMENT_S117).put(ErrorType.PayloadSettlementT001.class, CoreValidationErrorCode.SETTLEMENT_T001).build();
    }

    public static class ErrorType {
        public ErrorType() {
        }

        public interface PayloadSettlementT001 extends Payload {
        }

        public interface PayloadSettlementS117 extends Payload {
        }

        public interface PayloadSettlementS003 extends Payload {
        }
    }
}

