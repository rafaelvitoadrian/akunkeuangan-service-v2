package com.vito.akunkeuangan.service.user;

import javax.persistence.EntityManager;
import java.security.Principal;
import java.util.List;
import java.util.Set;

import javax.transaction.Transactional;

import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.kernel.security.ExecutingUserCache;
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
    private static final Set<String> IMMUTABLE_UPDATE = Set.of(
            "id",
            "createdDate",
            "updatedDate"
    );
    @Override
    public boolean authenticateUser(String email, String password) {
        log.info("Authenticating [{}]","AKN/"+email.toUpperCase());
        UserPO user = userPersister.findUserByEmail(email);
        if (user == null) {
            return false;
        }
        return PasswordHashUtil.passwordsMatch(PasswordHashUtil.hashPassword(password), user.getPassword());
    }

    public UserPO fetchUsersById(Long identUsers){
        return userPersister.fetchUserById(identUsers);
    }

    public List<UserPO> fetchAllUsers(){
        return this.userPersister.fetchAllUsers();
    }

    @Override
    public UserPO registerUser(UserPO user) {
        return null;
    }

    public UserPO createUser(UserPO user) {
        return this.userPersister.createUsers(user);
    }

    public UserPO updateUser(UserPO user) {
        UserPO stored = this.userPersister.findById(user.getId());
        this.compareAndApply(stored,user,IMMUTABLE_UPDATE);
        stored.setUpdatedDate(DateUtil.convertToSqlTimestamp(DateUtil.getTime()));
        return this.userPersister.updateUsers(user);
    }

    public UserPO changePassword(Long identUser, String newPassword){
        return this.userPersister.updatePassword(identUser,newPassword);
    }

}
