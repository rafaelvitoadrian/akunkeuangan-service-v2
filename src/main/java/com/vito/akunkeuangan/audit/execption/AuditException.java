package com.vito.akunkeuangan.audit.execption;

import lombok.Generated;

public class AuditException extends RuntimeException {

    public AuditException(String msg) {
        super(msg);
    }

    public AuditException(String msg, Throwable cause) {
        super(msg, cause);
    }

    public AuditException(Throwable cause) {
        super(cause);
    }

    @Generated
    public AuditException() {
    }
}
