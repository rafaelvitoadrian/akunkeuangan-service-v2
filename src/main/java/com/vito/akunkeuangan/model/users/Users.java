package com.vito.akunkeuangan.model.users;

import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.security.PermissionProfile;
import com.vito.akunkeuangan.model.system.IGetLifecycleEntity;
import com.vito.akunkeuangan.model.system.LifecycleEntity;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

@Setter
@Getter
public class Users extends Base implements Comparable, IGetLifecycleEntity {
    private String name;
    private String email;
    private String username;
    private String pwdHash;
    private String password;
    private String salt;
    private LifecycleEntity lifecycleEntity = new LifecycleEntity();
    private PermissionProfile[] permissionProfiles;
    public Users(long id) {
        super(id);
    }
    public Users() {

    }
    public LifecycleEntity getLifecycleEntity() {
        return this.lifecycleEntity;
    }
    @Override
    public void setIdent(long ident) {
        super.setIdent(ident);
    }
    @Override
    public int compareTo(@NotNull Object o) {
        return 0;
    }

}
