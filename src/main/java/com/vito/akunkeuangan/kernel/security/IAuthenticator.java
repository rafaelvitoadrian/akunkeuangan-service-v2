package com.vito.akunkeuangan.kernel.security;

import com.vito.akunkeuangan.jpa.user.UserPO;

public interface IAuthenticator {
    UserPO authenticate(String var1, String var2);

    boolean getUseFirstPass();
}