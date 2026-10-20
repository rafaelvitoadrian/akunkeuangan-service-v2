package com.vito.akunkeuangan.convert.users;

import java.util.*;
//import java.util.Set;
//import javax.enterprise.context.ApplicationScoped;
//import javax.inject.Inject;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.UserRolePO;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.model.common.entityproperties.EntityPropertiesSection;
import com.vito.akunkeuangan.model.common.entityproperties.EntityProperty;
import com.vito.akunkeuangan.model.resolvers.GenericResolver;
import com.vito.akunkeuangan.model.security.PermissionProfile;
import com.vito.akunkeuangan.model.security.UserRole;
import lombok.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PermissionProfileConverter {
    @Autowired
    protected UserRoleConverter userRoleConverter;
    @Autowired
    protected GenericResolver resolver;
    public static final String PROPERTY_DETAILS = "Details";

//    @Inject
//    public PermissionProfileConverter(UserRoleConverter userRoleConverter, AccountGroupConverter accountGroupConverter, GenericResolver resolver) {
//        this.userRoleConverter = userRoleConverter;
//        this.accountGroupConverter = accountGroupConverter;
//        this.resolver = resolver;
//    }

    public PermissionProfilePO convert(PermissionProfile permissionProfile) {
        return PermissionProfilePO.builder().identPermissionProfile(permissionProfile.getIdentPermissionProfile()).name(permissionProfile.getName()).userRoles(this.convertUserRolesForPermissionProfile(permissionProfile)).deactivationDate(permissionProfile.getDeactivationDate()).userAccount(permissionProfile.getUserAccount() != null ? new UserPO(permissionProfile.getUserAccount().getIdent()) : null).build();
    }


    private Set<UserRolePO> convertUserRolesForPermissionProfile(PermissionProfile permissionProfile) {
        Set<UserRolePO> userRoles = new HashSet();
        if (permissionProfile.getUserRoles() != null) {
            UserRole[] var3 = permissionProfile.getUserRoles();
            int var4 = var3.length;

            for(int var5 = 0; var5 < var4; ++var5) {
                UserRole userRole = var3[var5];
                userRoles.add(this.userRoleConverter.convert(userRole));
            }
        }

        return userRoles;
    }




    private Set<UserRolePO> resolveUserRolesForPermissionProfile(PermissionProfilePO permissionProfile) {
        Set<UserRolePO> userRoles = new HashSet();
        if (permissionProfile.getUserRoles() != null) {
            UserRolePO[] var3 = permissionProfile.getUserRoles();
            int var4 = var3.length;

            for(int var5 = 0; var5 < var4; ++var5) {
                UserRolePO userRole = var3[var5];
                userRoles.add((UserRolePO)this.resolver.resolve(UserRolePO.class, userRole.getIdentUserRole()));
            }
        }

        return userRoles;
    }



    private UserPO resolveUserAccount(PermissionProfilePO permissionProfilePO) {
        return permissionProfilePO.getUserAccount() != null && permissionProfilePO.getUserAccount().getId() != 0L ?
                (UserPO)this.resolver.resolve(UserPO.class, permissionProfilePO.getUserAccount().getId()) : permissionProfilePO.getUserAccount();
    }

    public void resolveAll(PermissionProfilePO permissionProfilePO) {
//        permissionProfilePO.setOwner(this.resolveOwner(permissionProfilePO));
//        permissionProfilePO.setParticipant(this.resolveParticipant(permissionProfilePO));
//        permissionProfilePO.setAccountSet(this.resolveAccountsForPermissionProfile(permissionProfilePO));
//        permissionProfilePO.setAccountGroupSet(this.resolveAccountGroupsForPermissionProfile(permissionProfilePO));
        permissionProfilePO.setUserRoleSet(this.resolveUserRolesForPermissionProfile(permissionProfilePO));
        permissionProfilePO.setUserAccount(this.resolveUserAccount(permissionProfilePO));
//        permissionProfilePO.setPoaAgreement(this.resolvePermissionProfile(permissionProfilePO));
    }


    public EntityPropertiesSection toPropertiesDetails(PermissionProfilePO permissionProfile, EntityPropertiesSection section) {
        section.add("Ident", permissionProfile.getIdentPermissionProfile()).add("Permission profile name", (String)Optional.ofNullable(permissionProfile.getName()).orElse("")).addLocalDate("Deactivation date", permissionProfile.getDeactivationDate());
        if (permissionProfile.getUserAccount() != null) {
            section.add(this.toUserAccountProperties(permissionProfile));
        }

        if (!permissionProfile.getUserRoleSet().isEmpty()) {
            section.add(this.toUserRoleProperties(permissionProfile));
        }


        section.add("Shared profile", this.isSharedProfile(permissionProfile));
        return section;
    }

    private boolean isSharedProfile(PermissionProfilePO permissionProfile) {
        return permissionProfile.getName() != null && !permissionProfile.getName().contains("/");
    }

    private EntityProperty toUserRoleProperties(PermissionProfilePO permissionProfile) {
        EntityProperty property = new EntityProperty("User roles");
        if (permissionProfile.getUserRoles() != null) {
            Arrays.stream(permissionProfile.getUserRoles()).sorted((x, y) -> {
                return x.getName().compareToIgnoreCase(y.getName());
            }).forEach((x) -> {
                property.addLine(x.getName() != null ? x.getName() : "");
            });
        }

        return property.getVal() != null ? property : null;
    }


    private EntityProperty toUserAccountProperties(PermissionProfilePO permissionProfile) {
        UserPO userAccount = permissionProfile.getUserAccount();
        if (userAccount.getUsername() == null) {
            userAccount = this.resolveUserAccount(permissionProfile);
        }

        EntityProperty property = new EntityProperty("User account");
        if (userAccount != null) {
            return property.addLine(userAccount.getName());
        } else {
            return property.getVal() != null ? property : null;
        }
    }

    @Generated
    public PermissionProfileConverter() {
    }
}

