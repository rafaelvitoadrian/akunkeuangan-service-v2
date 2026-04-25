package com.vito.akunkeuangan.kernel.security;

import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.util.SpringContext;

public class StandardAuthentication extends BaseAuthenticator {

    public UserPO authenticate(String userName, String password) {
        UserPO userAccount = SpringContext.getBean(UserPersister.class)
                .fetchUserAccountByUserNameStakeholderAndPw(userName, password);
        if (userAccount == null) {
            return null;
        } else {
            return userAccount;
        }
    }

    public boolean getUseFirstPass() {
        return false;
    }
}
