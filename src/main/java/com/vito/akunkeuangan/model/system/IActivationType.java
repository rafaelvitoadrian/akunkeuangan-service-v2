package com.vito.akunkeuangan.model.system;

public interface IActivationType {
    long IDENT_ACTIVE = 1L;
    long IDENT_DEACTIVATED = 2L;
    long IDENT_SUSPENDED = 4L;
    long IDENT_INACTIVE = 5L;

    long getIdentActivationType();

    String getTypeName();

    boolean isDeactivated();

    boolean isActive();

    boolean isInActive();

    boolean isSuspended();
}
