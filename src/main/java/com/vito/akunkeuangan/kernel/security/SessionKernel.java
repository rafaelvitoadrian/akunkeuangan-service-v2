package com.vito.akunkeuangan.kernel.security;

import com.vito.akunkeuangan.audit.model.User;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.server.context.ExecutingUser;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SessionKernel implements ISessionKernel{
    @Autowired
    private ExecutingUserCache executingUserCache;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(SessionKernel.class);
    public static final String ENTITY_TYPE_ONE_SESSION = "ONE_SESSION";
    public static final String ENTITY_TYPE_INVALIDATE_SESSION = "INVALIDATE_SESSION";
    @Override
    public UserPO login(String userName, String password, String stakeholderCode, long identUserApplication) {
        UserPO userPO = AuthenticatorDriver.authenticate(userName, password, stakeholderCode);
        if (userPO != null){
            this.executingUserCache.put(userPO);;
        }
        return userPO ;
    }
    public void removeExecutingUserFromCache() {

    }
    public void removeUserFromCache(UserPO var1) {

    }
    public void removeParticipantsUsersFromCache() {

    }
    public void clearUserCache() {

    }
    public void logout() {

    }

    public void checkUserSession(String var1, ExecutingUser var2) {

    }

    public void removeSession(String var1, ExecutingUser var2) {

    }

    public void removeAndLogoutSession(String var1, ExecutingUser var2) {

    }
}
