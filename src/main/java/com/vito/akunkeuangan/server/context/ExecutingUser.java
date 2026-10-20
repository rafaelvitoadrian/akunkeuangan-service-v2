package com.vito.akunkeuangan.server.context;

import com.vito.akunkeuangan.jpa.security.*;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.kernel.settlement.SettlementKernel;
import com.vito.akunkeuangan.model.security.*;
import com.vito.akunkeuangan.util.SpringContext;
import lombok.Generated;
import org.apache.commons.lang3.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

public class ExecutingUser implements Cloneable{
    public static final Locale DEFAULT_LOCALE;
    private boolean anonymous;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(ExecutingUser.class);
    public static final String ANONYMOUS_USER_NAME = "ANONYMOUS";
    private Optional<Locale> locale;
    private UserPO authenticatedUser;

    public static ExecutingUser create(UserPO authenticatedUser) {
        Validate.notNull(authenticatedUser);
        return new ExecutingUser(authenticatedUser, Optional.empty(), false);
    }

    public boolean isAnonymous() {
        return anonymous;
    }

    public void setAnonymous(boolean anonymous) {
        this.anonymous = anonymous;
    }
    public ExecutingUser clone() {
        try {
            return (ExecutingUser)super.clone();
        } catch (CloneNotSupportedException var2) {
            log.trace("Object.clone() not supported", var2);
            return new ExecutingUser(this.authenticatedUser, this.locale, this.anonymous);
        }
    }
    public Locale effectiveLocale() {
        return (Locale)this.locale.orElse(DEFAULT_LOCALE);
    }
    public Optional<Locale> getLocale() {
        return locale;
    }

    public void setLocale(Optional<Locale> locale) {
        this.locale = locale;
    }

    public UserPO getAuthenticatedUser() {
        return authenticatedUser;
    }
//    public Collection<UserAccountUserRole> rolesForUser() {
//        return Arrays.stream(this.authenticatedUser.getPermissionProfiles())
//                .flatMap(profile -> Arrays.stream(profile.getUserRoles()))
//                .distinct()
//                .map(this::convertUserRolePOToUserRole)
//                .map(this::convertUserRoleToUserAccountRole)
//                .collect(Collectors.toList());
//    }
//
//    public void test(){
//        ;
//    }
    public Collection<UserAccountUserRole> rolesForUser() {
        return Arrays.stream(SpringContext.getBean(UserPersister.class).fetchUserById(Objects.requireNonNull(ExecutingContext.get()).effectiveUserIdent()).getPermissionProfiles())
                .flatMap(profile -> Arrays.stream(profile.getUserRoles()))
                .distinct()
                .map(this::convertUserRolePOToUserRole)
                .map(this::convertUserRoleToUserAccountRole)
                .collect(Collectors.toList());
    }

    private UserRole convertUserRolePOToUserRole(UserRolePO po) {
        UserRoleFunction[] functions = po.getFunctionsInRole_().stream()
                .map(this::convertUserRoleFunctionPOToUserRoleFunction)
                .toArray(UserRoleFunction[]::new);

        return UserRole.builder()
                .ident(po.getIdentUserRole())
                .name(po.getName())
                .shortname(po.getShortname())
                .description(po.getDescription())
                .activationStatus(po.getActivationStatus())
                .lastUpdate(po.getLastUpdate())
                .isApplicableForPoA(po.isApplicableForPOA())
                .isInternal(po.isInternal())
                .userRoleFunctions(functions)
                .build();
    }

    // Sesuaikan dengan konstruktor UserRoleFunction yang sebenarnya.
    private UserRoleFunction convertUserRoleFunctionPOToUserRoleFunction(UserRoleFunctionPO po) {
        return new UserRoleFunction(
                0L,
                convertAccessLevelPOToAccessLevel(po.getAccessLevel()),
                convertFunctionPOToFunction(po.getFunction()));
    }

    private AccessLevel convertAccessLevelPOToAccessLevel(AccessLevelPO po) {
        if (po == null) {
            return null;
        }
        AccessLevel accessLevel = new AccessLevel(po.getIdentAccessLevel());
        accessLevel.setAccessLevelName(po.getAccessLevelName());
        return accessLevel;
    }

    private Function convertFunctionPOToFunction(FunctionPO po) {
        if (po == null) {
            return null;
        }
        return new Function(
                po.getIdentFunction(),
                po.getFunctionName(),
                convertAuthLevelPOToAuthLevel(po.getAuthLevel()),
//                po.getCategory(),
                po.getDescription());
    }

    private AuthLevel convertAuthLevelPOToAuthLevel(AuthLevelPO po) {
        if (po == null) {
            return null;
        }
        AuthLevel authLevel = new AuthLevel(po.getIdentAuthLevel());
        authLevel.setAuthLevelName(po.getAuthLevelName());
        return authLevel;
    }
    private UserAccountUserRole convertUserRoleToUserAccountRole(UserRole userRole) {
        return UserAccountUserRole.builder().userRole(userRole).build();
    }

    public Collection<UserRole> effectiveUserRoles() {
        Collection<UserAccountUserRole> rolesForUser = this.rolesForUser();
        return (Collection)rolesForUser.stream().map(UserAccountUserRole::getUserRole).collect(Collectors.toList());
    }
    public Map<Function, AccessLevel> effectiveUserFunctions() {
        Map<Function, AccessLevel> effectiveFunctions = new HashMap();
        this.effectiveUserRoles().forEach((r) -> {
            Arrays.stream(r.getUserRoleFunctions()).forEach((f) -> {
                effectiveFunctions.merge((Function) f.getFunction(), f.getAccessLevel(), (oldLevel, newLevel) -> {
                    return oldLevel.compareTo(newLevel) < 0 ? newLevel : oldLevel;
                });
            });
        });
        return effectiveFunctions;
    }
    public boolean hasFunction(String functionName) {
        return this.effectiveUserRoles().stream().anyMatch((r) -> {
            return r.hasFunction(functionName);
        });
    }

    public boolean hasAccess(String functionName, long accessLevel) {
        return this.effectiveUserRoles().stream().anyMatch((r) -> {
            return r.hasAccess(functionName, accessLevel);
        });
    }
    public void setAuthenticatedUser(UserPO authenticatedUser) {
        this.authenticatedUser = authenticatedUser;
    }

    @Generated
    private ExecutingUser(UserPO authenticatedUser, Optional<Locale> locale, boolean anonymous) {
        this.authenticatedUser = authenticatedUser;
        this.locale = locale;
        this.anonymous = anonymous;
    }

    static {
        DEFAULT_LOCALE = Locale.US;
    }
}
