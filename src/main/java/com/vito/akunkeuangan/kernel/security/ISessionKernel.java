package com.vito.akunkeuangan.kernel.security;


import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.server.context.ExecutingUser;

public interface ISessionKernel {
    UserPO login(String var1, String var2, String var3, long var4);

    void removeExecutingUserFromCache();

    void removeUserFromCache(UserPO var1);

    void removeParticipantsUsersFromCache();

//    void updatePermissionProfileForExecutingUser(PermissionProfile var1);

    void clearUserCache();

    void logout();

    void checkUserSession(String var1, ExecutingUser var2);

    void removeSession(String var1, ExecutingUser var2);

    void removeAndLogoutSession(String var1, ExecutingUser var2);

//    void updateUserRoleFunctions(UserRole var1);
}

