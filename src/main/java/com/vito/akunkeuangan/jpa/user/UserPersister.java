package com.vito.akunkeuangan.jpa.user;

import com.vito.akunkeuangan.audit.model.User;
import com.vito.akunkeuangan.config.PasswordHelper;
import com.vito.akunkeuangan.jpa.JPALifecycleEntityPersister;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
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

@Component
public class UserPersister extends JPALifecycleEntityPersister<UserPO> {
    public UserPersister(EntityManager em) {
        super(em);
    }
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UserPersister.class);
    @Override
    protected String addFilterQuery(String var1) {
        return null;
    }
    @Autowired
    private ExecutingUserCache executingUserCache;
    public List<UserPO> fetchAllUsers() {
        TypedQuery<UserPO> query = this.createNamedQuery(UserPO.FIND_ALL_USER);
        return query.getResultList();
    }
    public List countUserByEmail(String email) {
        EntityManager em = getEntityManager();
        return em.createNativeQuery("select count (id) from users where exists (select id from users where email = ?)"
        ).setParameter(1, email).getResultList();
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
            this.executingUserCache.put(resultUser);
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

    @Transactional
    public UserPO create(UserPO userPO) {
        userPO.setSalt(this.getNewPasswordSalt());
        userPO.setPwdHash(this.getPasswordHash(userPO.getSalt(), userPO.getPassword()));
        userPO.setPassword(PasswordHashUtil.hashPassword(userPO.getPassword()));
        return (UserPO)super.create(userPO);
    }

    @Transactional
    public UserPO createUsers(UserPO userPO) {
        userPO.setSalt(this.getNewPasswordSalt());
        userPO.setPwdHash(this.getPasswordHash(userPO.getSalt(), userPO.getPassword()));
        userPO.setPassword(PasswordHashUtil.hashPassword(userPO.getPassword()));
        return (UserPO)this.createMasterAndRevision(userPO);
    }
    @Transactional
    public UserPO updateUsers(UserPO userPO) {
        UserPO current = (UserPO)this.findById(userPO.getEntityIdent());
        String tempPassword = userPO.getPassword();
        if (userPO.getPassword() != null && !userPO.getPassword().isEmpty()) {
            String salt = current.getSalt();
            String pwdHash = this.getPasswordHash(salt, userPO.getPassword());
            if (!current.getPwdHash().equals(pwdHash)) {
                userPO.setSalt(this.getNewPasswordSalt());
                userPO.setPwdHash(this.getPasswordHash(userPO.getSalt(), userPO.getPassword()));
                userPO.setPassword(PasswordHashUtil.hashPassword(tempPassword));
                log.info("TempPassword {},Hashed {}",tempPassword,PasswordHashUtil.hashPassword(tempPassword));
            } else {
                userPO.setSalt(salt);
                userPO.setPwdHash(current.getPwdHash());
            }
        } else {
            userPO.setPwdHash(current.getPwdHash());
            userPO.setSalt(current.getSalt());
        }
        this.updateLifecycled(userPO);
        return (UserPO)this.findById(userPO.getEntityIdent());
    }
    @Transactional
    public boolean deleteUsers(long identUserAccount) {
        this.deleteLifecycleEntity(identUserAccount);
        return true;
    }

    public UserPO updatePassword(long identUserAccount, String newPassword) {
        UserPO userAccount = (UserPO)this.findByPrimaryKey(identUserAccount);
        String salt = this.getNewPasswordSalt();
        userAccount.setPwdHash(this.getPasswordHash(salt, newPassword));
        userAccount.setSalt(salt);
        return userAccount;
    }

    public UserPO fetchUserAccountByUserNameStakeholderAndPw(String username, String password) {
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
        Query q = this.createFilteredQuery("SELECT o FROM User o WHERE o.identMaster is null AND LOWER(o.email) = :username").setParameter("username", username.toUpperCase());
        UserPO[] accounts = (UserPO[])this.findByNamedQuery(q);
        if (accounts.length == 0) {
            return null;
        } else if (accounts.length > 1) {
            throw new RuntimeException("useraccount.toomanyaccounts.found");
        } else {
            return accounts[0];
        }
    }

    public UserPO fetchUserAccountByEmail(String username) {
        Query q = this.createFilteredQuery("SELECT o FROM User o WHERE o.identMaster is null AND o.email=:email").setParameter("email", username);
        UserPO[] accounts = (UserPO[])this.findByNamedQuery(q);
        if (accounts.length == 0) {
            return null;
        } else if (accounts.length > 1) {
            throw new RuntimeException("useraccount.toomanyaccounts.found");
        } else {
            return accounts[0];
        }
    }

    public UserPO fetchUsers(long identUsers) {
        return (UserPO)this.findById(identUsers);
    }
    protected Class<UserPO> getEntityClass() {
        return UserPO.class;
    }
}
