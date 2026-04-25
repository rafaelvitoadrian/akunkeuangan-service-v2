package com.vito.akunkeuangan.jpa.system;

public interface IRevisionState {
    long IDENT_READY = 1L;
    long IDENT_AWAITING_APPROVAL = 2L;
    long IDENT_VALIDATION_FAILED = 3L;
    long IDENT_REJECTED = 4L;
    long IDENT_DELETED = 6L;
    long IDENT_ERROR = 7L;
    long IDENT_PENDING = 8L;

    long getIdentRevisionState();

    String getName();

    boolean isReady();
}
