package com.vito.akunkeuangan.model.security;

import com.vito.akunkeuangan.model.util.ActivationStatus;

import java.time.LocalDateTime;

public interface IUserRole {
    long IDENT_ADMIN = 8L;

    long getIdentUserRole();

    String getName();

    String getShortname();

    IUserRoleFunction[] getUserRoleFunctions();

    ActivationStatus getActivationStatus();

    LocalDateTime getLastUpdate();

    boolean isInternal();

    boolean isApplicableForPOA();
}
