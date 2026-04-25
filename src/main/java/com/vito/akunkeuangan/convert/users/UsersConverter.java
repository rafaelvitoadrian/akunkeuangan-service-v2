package com.vito.akunkeuangan.convert.users;

import com.vito.akunkeuangan.convert.LifecycleEntityConverter;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.jpa.user.UserPersister;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.model.users.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class UsersConverter {

    @Autowired
    private LifecycleEntityConverter lifecycleEntityConverter;

    @Autowired
    private UserPersister userPersister;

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
        return userPO;
    }
}
