package com.vito.akunkeuangan.kernel.security;

import com.vito.akunkeuangan.common.util.execption.AkunException;
import com.vito.akunkeuangan.common.util.execption.AkunRestValidationException;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;

import java.util.Deque;

public class AuthenticatorDriver {
    private AuthenticatorDriver() {
    }

    public static UserPO authenticate(String userName, String password, String stakeholderCode) {
        Deque<IAuthenticator> authenticatorDeque = AuthenticatorDequeFactory.newStack();
        UserPO userAccount = null;

        IAuthenticator authenticator;
        do {
            if (authenticatorDeque.isEmpty()) {
                if (userAccount == null) {
                    throw new AkunRestValidationException(ErrorMessages.msg("invalid.user.name.password"));
                }

                return userAccount;
            }

            authenticator = (IAuthenticator)authenticatorDeque.pop();
            userAccount = authenticator.authenticate(userName, password);
            if (userAccount == null && authenticator.getUseFirstPass()) {
                throw new AkunRestValidationException(ErrorMessages.msg("invalid.user.name.password"));
            }
        } while(userAccount == null || !authenticator.getUseFirstPass());

        return userAccount;
    }
}

