package com.vito.akunkeuangan.service.user;

import javax.persistence.EntityManager;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import com.vito.akunkeuangan.audit.model.User;
import com.vito.akunkeuangan.common.util.execption.AkunValidationException;
import com.vito.akunkeuangan.convert.users.FunctionConverter;
import com.vito.akunkeuangan.convert.users.PermissionProfileConverter;
import com.vito.akunkeuangan.convert.users.UserRoleConverter;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.jpa.security.*;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.kernel.security.ExecutingUserCache;
import com.vito.akunkeuangan.kernel.security.FunctionAllowed;
import com.vito.akunkeuangan.kernel.security.FunctionsAllowed;
import com.vito.akunkeuangan.model.resolvers.BeanAssemblerFactory;
import com.vito.akunkeuangan.model.security.*;
import com.vito.akunkeuangan.model.util.assembler.IBeanAssembler;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import com.vito.akunkeuangan.service.AbstractService;
import com.vito.akunkeuangan.util.DateUtil;
import com.vito.akunkeuangan.util.PasswordHashUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.vito.akunkeuangan.jpa.AbstractJPAPersister;
import com.vito.akunkeuangan.jpa.user.UserPO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService extends  AbstractService implements IUserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    @Autowired
    private UserPersister userPersister;
    @Autowired
    private UserAccountSupportPersister userAccountSupportPersister;
    @Autowired
    private BeanAssemblerFactory beanAssemblerFactory;
    @Autowired
    private UserRolePersister userRolePersister;
    @Autowired
    private UserRoleConverter userRoleConverter;
    @Autowired
    private UserRoleValidator userRoleValidator;
    @Autowired
    private FunctionConverter functionConverter;
    @Autowired
    private PermissionProfileConverter permissionProfileConverter;
    @Autowired
    private PermissionProfilePersister permissionProfilePersister;
    private static final Set<String> IMMUTABLE_UPDATE = Set.of(
            "id",
            "createdDate",
            "updatedDate"
    );
    @Override
    public boolean authenticateUser(String email, String password) {
//        log.info("Authenticating [{}]","AKN/"+email.toUpperCase());
        UserPO user = userPersister.findUserByEmail(email);
        if (user == null) {
            return false;
        }
        return PasswordHashUtil.passwordsMatch(PasswordHashUtil.hashPassword(password), user.getPassword());
    }

    public UserPO fetchUsersById(Long identUsers){
        return userPersister.fetchUserById(identUsers);
    }
    @FunctionsAllowed({@FunctionAllowed(
            name = "UserAccount",
            minimumAccessLevel = AccessLevel.VIEW
    )})
    public UserPO[] fetchAllUsers(){
        return this.userPersister.fetchAllUsers();
    }

    @Override
    public UserPO registerUser(UserPO user) {
        return null;
    }
    @FunctionsAllowed({@FunctionAllowed(
            name = "UserAccount",
            minimumAccessLevel = AccessLevel.APPROVE
    )})
    public UserPO createUser(UserPO user) {
        this.resolveAll(user);
        return this.userPersister.createUsers(user);
    }

    private void resolveAll(UserPO userAccount) {
        Set<UserAccountPermissionProfilePO> resolved = (Set)userAccount.getUserAccountPermissionProfileSet().stream().map((uapp) -> {
            PermissionProfilePO permissionProfile = uapp.getPermissionProfile();
            if (permissionProfile.isIndividual()) {
                this.permissionProfileConverter.resolveAll(permissionProfile);
                uapp.setPermissionProfile(permissionProfile);
            } else {
                uapp.setPermissionProfile((PermissionProfilePO)this.permissionProfilePersister.findById(permissionProfile.getIdentPermissionProfile()));
            }

            return uapp;
        }).collect(Collectors.toSet());
        userAccount.setUserAccountPermissionProfileSet(resolved);
    }
    public AuthLevel[] getAuthLevels() {
        return (AuthLevel[])this.beanAssemblerFactory.newInstance(2).assemble(this.userAccountSupportPersister.getAuthLevels(), 0);
    }
    public UserPO updateUser(UserPO user) {
        this.resolveAll(user);
        UserPO stored = this.userPersister.findById(user.getId());

        if (stored == null) {
            throw new AkunValidationException(ErrorMessages.msg("account.not.found"));
        }

        user.setCreatedDate(stored.getCreatedDate());
        user.setUpdatedDate(
                DateUtil.convertToSqlTimestamp(DateUtil.getTime())
        );

        return this.userPersister.updateUsers(user);
    }

    public UserPO changePassword(Long identUser, String newPassword){
        return this.userPersister.updatePassword(identUser,newPassword);
    }

    public UserRole[] fetchUserRoles(String shortName) {
        UserRolePO[] roles = userRolePersister.fetchUserRoles(shortName)
                .toArray(new UserRolePO[0]);

        return (UserRole[]) beanAssemblerFactory.newInstance(2)
                .assemble(roles, 0);
    }
    @Transactional
    public UserRole createUserRole(UserRole userRole) {
        userRole.setLastUpdate(LocalDateTime.now());
        this.userRoleValidator.validateUserRole(userRole);
        UserRolePO userRolePO = this.userRoleConverter.convert(userRole);
         this.userRoleConverter.resolveAll(userRolePO);
        return (UserRole)this.mapPersistenceToModel(this.userRolePersister.create(userRolePO));
    }
    @Transactional
    public UserRole updateUserRole(UserRole userRole) {
        userRole.setLastUpdate(LocalDateTime.now());
        this.userRoleValidator.validateUserRole(userRole);
        this.userRoleValidator.validateUserRoleNotInternal(userRole);
        UserRolePO userRolePO = this.userRoleConverter.convert(userRole);
        this.userRoleConverter.resolveAll(userRolePO);
        IUserRole accountType = (UserRolePO)this.userRolePersister.update(userRolePO);
        UserRole updatedUserRole = (UserRole)this.mapPersistenceToModel(accountType);
//        this.sessionKernel.clearUserCache();
//        this.appServerService.flushJAASCache();
//        this.sessionKernel.updateUserRoleFunctions(userRole);
        return updatedUserRole;
    }
    @Transactional
    public void deleteUserRole(UserRole userRole) {
//        this.userRoleValidator.validateUserRoleNotInternal(userRole);
//        UserRolePO userRolePO = this.userRoleConverter.convert(userRole);
//        this.userRoleConverter.resolveAll(userRolePO);
//        this.userRolePersister.remove(userRolePO);
        this.userRoleValidator.validateUserRoleNotInternal(userRole);
        UserRolePO managedRole = this.userRolePersister.findByPrimaryKey(userRole.getIdentUserRole());
        if (managedRole == null) {
            throw new AkunValidationException("User role tidak ditemukan");
        }
        this.userRolePersister.remove(managedRole);
    }

    private <T> T mapPersistenceToModel(Object persObj) {
        IBeanAssembler assembler = this.beanAssemblerFactory.newInstance(2);
        return (T) assembler.assemble(persObj, 0);
    }

    public UserRoleFunction[] getAllPermissionFunctions() {
        Function[] function = this.getFunctions();
        AccessLevel viewAccess = this.getViewAccessLevel();
        UserRoleFunction[] res = new UserRoleFunction[function.length];

        for(int i = 0; i < function.length; ++i) {
            res[i] = UserRoleFunction.builder().function(function[i]).accessLevel(viewAccess).build();
        }

        return res;
    }
    public UserRole[] fetchPoAUserRoles() {
        IBeanAssembler assembler = this.beanAssemblerFactory.newInstance(2);
        return (UserRole[])assembler.assemble((UserRolePO[])this.userRolePersister.fetchPoAUserRoles().stream().toArray((size) -> {
            return new UserRolePO[size];
        }), 0);
    }

    public UserRole[] fetchUserRoles() {
        IBeanAssembler assembler = this.beanAssemblerFactory.newInstance(2);
        return (UserRole[])assembler.assemble((UserRolePO[])this.userRolePersister.fetchUserRoles().stream().toArray((size) -> {
            return new UserRolePO[size];
        }), 0);
    }
    public Function[] getFunctions() {
        IFunction[] functions = this.userAccountSupportPersister.fetchAllOperations();
        return this.functionConverter.mapFunctionToModel(functions);
    }
    private AccessLevel getViewAccessLevel() {
        AccessLevel[] accessLevels = this.getAccessLevels();
        return AccessLevel.getAccessLevel(accessLevels, 2L);
    }
    public AccessLevel[] getAccessLevels() {
        return (AccessLevel[])this.beanAssemblerFactory.newInstance(2).assemble(this.userAccountSupportPersister.getAccessLevels(), 0);
    }


    public PermissionProfile[] fetchPermissionProfilesFromAuthorizedUser() {
        return (PermissionProfile[])this.beanAssemblerFactory.newInstance(4).assemble(this.fetchPermissionProfilesFromAuthorizedUser_Kernel());
    }

    public PermissionProfilePO[] fetchPermissionProfilesFromAuthorizedUser_Kernel() {
        UserPO userAccount =
                (UserPO)this.userPersister.findByPrimaryKey(ExecutingContext.get().runningAs().getAuthenticatedUser().getId());
        return userAccount.getPermissionProfiles();
    }

}
