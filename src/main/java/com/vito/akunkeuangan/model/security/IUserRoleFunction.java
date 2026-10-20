package com.vito.akunkeuangan.model.security;

import com.vito.akunkeuangan.jpa.security.IAccessLevel;

public interface IUserRoleFunction {
    IAccessLevel getAccessLevel();

    IFunction getFunction();
}
