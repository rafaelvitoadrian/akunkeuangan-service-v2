package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.jpa.security.*;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.model.security.*;
import com.vito.akunkeuangan.model.users.Users;
import com.vito.akunkeuangan.model.util.assembler.BaseModelMapping;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class PersistenceModelMapping extends BaseModelMapping {
    protected static final Map<String, Class> objectMap = new HashMap(100);

    public PersistenceModelMapping() {
        super(objectMap);
    }

    static {
        objectMap.put(UserPO.class.getName(), Users.class);
        objectMap.put(PermissionProfilePO.class.getName(), PermissionProfile.class);
        objectMap.put(UserRolePO.class.getName(), UserRole.class);
        objectMap.put(UserRoleFunctionPO.class.getName(), UserRoleFunction.class);
        objectMap.put(IUserRoleFunction.class.getName(), UserRoleFunction.class);
        objectMap.put(UserRoleFunctionPO.class.getName(), UserRoleFunction.class);
        objectMap.put(FunctionPO.class.getName(), Function.class);
        objectMap.put(AuthLevelPO.class.getName(), AuthLevel.class);
        objectMap.put(AccessLevelPO.class.getName(), AccessLevel.class);
    }
}

