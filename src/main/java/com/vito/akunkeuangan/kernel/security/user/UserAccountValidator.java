package com.vito.akunkeuangan.kernel.security.user;

import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserAccountValidator {
    @Autowired
    protected UserPersister userPersister;

    public void validateNewUserAccount(UserPO userAccount) {
        if (userAccount.getEntityIdent() == 0L) {
            UserPO account = this.userPersister.fetchUserByUserName(userAccount.getEmail());
            if (account != null) {
                throw new RuntimeException("useraccountkernel.cannot.create.user.account.with.name.already.exist");
            }
        }
    }
}
