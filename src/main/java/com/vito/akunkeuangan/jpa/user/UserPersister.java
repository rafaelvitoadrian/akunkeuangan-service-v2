package com.vito.akunkeuangan.jpa.user;

import com.vito.akunkeuangan.audit.model.User;
import com.vito.akunkeuangan.config.PasswordHelper;
import com.vito.akunkeuangan.jpa.JPALifecycleEntityPersister;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePO;
import com.vito.akunkeuangan.jpa.security.PermissionProfilePersister;
import com.vito.akunkeuangan.jpa.security.UserAccountPermissionProfilePO;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.kernel.security.ExecutingUserCache;
import com.vito.akunkeuangan.util.PasswordHashUtil;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Component
public class UserPersister extends JPALifecycleEntityPersister<UserPO> {
    public UserPersister(EntityManager em) {
        super(em);
    }

    @Autowired
    private PermissionProfilePersister permissionProfilePersister;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UserPersister.class);

    @Override
    protected String addFilterQuery(String var1) {
        return null;
    }

    @Autowired
    private ExecutingUserCache executingUserCache;
    // public List<UserPO> fetchAllUsers() {
    // TypedQuery<UserPO> query = this.createNamedQuery(UserPO.FIND_ALL_USER);
    // return query.getResultList();
    // }

    public UserPO[] fetchAllUsers() {
        TypedQuery<UserPO> query = this.createNamedQuery(UserPO.FIND_ALL_USER);
        List<UserPO> userAccounts = query.getResultList();
        return (UserPO[]) userAccounts.toArray(new UserPO[0]);
    }

    public List countUserByEmail(String email) {
        EntityManager em = getEntityManager();
        return em.createNativeQuery("select count (id) from users where exists (select id from users where email = ?)")
                .setParameter(1, email).getResultList();
    }

    @javax.transaction.Transactional
    public UserPO findUserByEmail(String email) {
        EntityManager em = getEntityManager();
        UserPO resultUser = null;

        List<UserPO> listUser = null;
        listUser = em.createNamedQuery(UserPO.FIND_USER_BY_EMAIL, UserPO.class)
                .setParameter("email", email)
                .getResultList();

        if (!listUser.isEmpty()) {
            resultUser = listUser.get(0);
//            this.executingUserCache.put(resultUser);
        }

        return resultUser;
    }

    public UserPO fetchUserById(long identUser) {
        TypedQuery<UserPO> query = this.createNamedQuery(UserPO.FIND_USER_BY_ID);
        query.setParameter("id", identUser);
        return query.getSingleResult();
    }

    private String getNewPasswordSalt() {
        return PasswordHelper.getNewPasswordSalt();
    }

    public String getPasswordHash(String salt, String password) {
        return PasswordHelper.getPasswordHash(salt, password);
    }

//    @Transactional
//    public UserPO create(UserPO userPO) {
//        userPO.setSalt(this.getNewPasswordSalt());
//        userPO.setPwdHash(this.getPasswordHash(userPO.getSalt(), userPO.getPassword()));
//        userPO.setPassword(PasswordHashUtil.hashPassword("1234"));
//        return (UserPO) super.create(userPO);
//    }

    @Transactional
    public UserPO createUsers(UserPO userPO) {
        userPO.setSalt(this.getNewPasswordSalt());
        userPO.setPwdHash(this.getPasswordHash(userPO.getSalt(), userPO.getPassword()));
        userPO.setPassword(PasswordHashUtil.hashPassword(userPO.getPassword()));
        Optional<UserAccountPermissionProfilePO> individualOpt = this
                .createIndividualProfile(userPO.getUserAccountPermissionProfileSet());
        UserPO master = (UserPO) this.createMasterAndRevision(userPO);
        if (individualOpt.isPresent()) {
            UserAccountPermissionProfilePO individual = (UserAccountPermissionProfilePO) individualOpt.get();
            PermissionProfilePO profile = individual.getPermissionProfile();
            profile.setUserAccount(master);
        }
        return master;
    }

    private Optional<UserAccountPermissionProfilePO> createIndividualProfile(Set<UserAccountPermissionProfilePO> permissions) {
        Optional<UserAccountPermissionProfilePO> individualOpt = permissions.stream().filter((p) -> {
            return p.getPermissionProfile().getUserAccount() != null;
        }).findFirst();
        if (individualOpt.isPresent()) {
            UserAccountPermissionProfilePO individual = (UserAccountPermissionProfilePO)individualOpt.get();
            PermissionProfilePO profile = individual.getPermissionProfile();
            if (profile.getEntityIdent() == 0L) {
                profile.setName(individual.getUserAccount().getFullName());
                profile.setUserAccount((UserPO) null);
                individual.setPermissionProfile(this.permissionProfilePersister.createPermissionProfile(profile));
            } else {
                individual.setPermissionProfile(this.permissionProfilePersister.createPermissionProfile(profile.copyEntity()));
            }
        }

        return individualOpt;
    }

    @Transactional
    public UserPO updateUsers(UserPO userPO) {
        Optional<UserAccountPermissionProfilePO> individualOpt = this
                .createIndividualProfile(userPO.getUserAccountPermissionProfileSet());
        UserPO current = (UserPO) this.findById(userPO.getEntityIdent());
        if (userPO.getPassword() != null && !userPO.getPassword().isEmpty()) {
            String salt = current.getSalt();
            String pwdHash = this.getPasswordHash(salt, userPO.getPassword());
            if (!current.getPwdHash().equals(pwdHash)) {
                userPO.setSalt(this.getNewPasswordSalt());
                userPO.setPwdHash(this.getPasswordHash(userPO.getSalt(), userPO.getPassword()));
//                userPO.setPassword(PasswordHashUtil.hashPassword(current.getPassword()));
            } else {
                userPO.setSalt(salt);
                userPO.setPwdHash(current.getPwdHash());
//                userPO.setPassword(PasswordHashUtil.hashPassword(current.getPassword()));
            }
        } else {
            userPO.setPwdHash(current.getPwdHash());
            userPO.setSalt(current.getSalt());
        }
        this.updateLifecycled(userPO);
        UserPO master = (UserPO) this.findById(userPO.getEntityIdent());
        if (individualOpt.isPresent()) {
            UserAccountPermissionProfilePO individual = (UserAccountPermissionProfilePO) individualOpt.get();
            PermissionProfilePO profile = individual.getPermissionProfile();
            profile.setUserAccount(master);
        }
        return master;
    }

    @Transactional
    public boolean deleteUsers(long identUserAccount) {
        this.deleteLifecycleEntity(identUserAccount);
        return true;
    }

    @Transactional
    public UserPO updatePassword(long identUserAccount, String newPassword) {
        UserPO userAccount = (UserPO) this.findByPrimaryKey(identUserAccount);
        String salt = this.getNewPasswordSalt();
        userAccount.setPwdHash(this.getPasswordHash(salt, newPassword));
        userAccount.setSalt(salt);
        userAccount.setPassword(PasswordHashUtil.hashPassword(newPassword));
        this.updateLifecycled(userAccount);
        return (UserPO) this.findById(userAccount.getEntityIdent());
    }

    public UserPO fetchUserAccountByUserNameAndPw(String username, String password) {
        UserPO userAccount = this.fetchUserAccountByEmail(username);
        if (userAccount != null) {
            String hashedPassword = this.getPasswordHash(userAccount.getSalt(), password);
            if (hashedPassword.equals(userAccount.getPwdHash())) {
                return userAccount;
            }
        }

        return null;
    }

    public UserPO fetchUserByUserName(String username) {
        Query q = this
                .createFilteredQuery("SELECT o FROM User o WHERE o.identMaster is null AND LOWER(o.email) = :username")
                .setParameter("username", username.toUpperCase());
        UserPO[] accounts = (UserPO[]) this.findByNamedQuery(q);
        if (accounts.length == 0) {
            return null;
        } else if (accounts.length > 1) {
            throw new RuntimeException("useraccount.toomanyaccounts.found");
        } else {
            return accounts[0];
        }
    }

    public UserPO fetchUserAccountByEmail(String username) {
        Query q = this.createFilteredQuery("SELECT o FROM User o WHERE o.identMaster is null AND o.email=:email")
                .setParameter("email", username);
        UserPO[] accounts = (UserPO[]) this.findByNamedQuery(q);
        if (accounts.length == 0) {
            return null;
        } else if (accounts.length > 1) {
            throw new RuntimeException("useraccount.toomanyaccounts.found");
        } else {
            return accounts[0];
        }
    }

    public UserPO fetchUsers(long identUsers) {
        return (UserPO) this.findById(identUsers);
    }

    protected Class<UserPO> getEntityClass() {
        return UserPO.class;
    }
}
