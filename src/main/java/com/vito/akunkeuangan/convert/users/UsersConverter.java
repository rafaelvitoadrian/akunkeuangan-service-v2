package com.vito.akunkeuangan.convert.users;

import com.google.common.collect.Sets;
import com.vito.akunkeuangan.convert.LifecycleEntityConverter;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.model.resolvers.PersistenceResolver;
import com.vito.akunkeuangan.model.security.PermissionProfile;
import com.vito.akunkeuangan.model.users.Users;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class UsersConverter {

    @Autowired
    private LifecycleEntityConverter lifecycleEntityConverter;

    @Autowired
    private UserPersister userPersister;
    @Autowired
    private PersistenceResolver persistenceResolver;
    @Autowired
    private PermissionProfileConverter permissionProfileConverter;
    public UserPO convert(Users users) {
        return this.convertUser(users);
    }
    private UserPO convertUser(Users users) {
        UserPO userPO =
                (UserPO)this.lifecycleEntityConverter.mergeWithPersistentOrNew(UserPO.class, users, this.userPersister);
        userPO.setEmail(users.getEmail());
        userPO.setName(users.getName());
        userPO.setUsername(users.getUsername());
        userPO.setPassword(users.getPassword());
        PermissionProfile[] permissionProfiles = users.getPermissionProfiles();
        if (permissionProfiles != null && permissionProfiles.length != 0) {
            if (permissionProfiles.length > 0) {
                userPO.setPermissionProfileSet((Set) Stream.of(users.getPermissionProfiles()).map((p) -> {
                    return this.convertPermissionProfile(users, p);
                }).filter(Objects::nonNull).collect(Collectors.toSet()));
            }
        } else {
            userPO.setPermissionProfileSet(Sets.newHashSet());
        }
        return userPO;
    }

    private PermissionProfilePO convertPermissionProfile(Users userAccount, PermissionProfile permissionProfile) {
        if (permissionProfile.getIdentPermissionProfile() > 0L) {
            return permissionProfile.getUserAccount() != null ? this.permissionProfileConverter.convert(permissionProfile) : (PermissionProfilePO)this.persistenceResolver.friendlyResolve(PermissionProfilePO.class, permissionProfile);
        } else if (userAccount.getUsername() != null) {
            permissionProfile.setName(getFullName("AKN", userAccount.getUsername().toUpperCase()));
            permissionProfile.setUserAccount(userAccount);
            return this.permissionProfileConverter.convert(permissionProfile);
        } else {
            return null;
        }
    }

    public static @NotNull String getFullName(String code, String username) {
        return code + "/" + username;
    }
}
