package com.vito.akunkeuangan.model.security;

import com.vito.akunkeuangan.jpa.security.UserRolePO;
import com.vito.akunkeuangan.model.Base;
import lombok.Generated;

import java.util.stream.Stream;

public class UserAccountUserRole extends Base {
    private UserRole userRole;

    public UserAccountUserRole(long ident, UserRole userRole) {
        super(ident);
        this.userRole = userRole;
    }

    public long getId() {
        return this.getIdent();
    }

    public void setId(long id) {
        this.setIdent(id);
    }

    public boolean hasFunction(String functionName) {
        return this.getUserRole() == null ? false : Stream.of(this.getUserRole().getUserRoleFunctions()).anyMatch((urf) -> {
            return urf.hasFunction(functionName);
        });
    }

    @Generated
    public static UserAccountUserRoleBuilder builder() {
        return new UserAccountUserRoleBuilder();
    }

    @Generated
    public UserAccountUserRole() {
    }

    @Generated
    public UserRole getUserRole() {
        return this.userRole;
    }

    @Generated
    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
    }


    @Generated
    public static class UserAccountUserRoleBuilder {
        @Generated
        private long ident;
        @Generated
        private UserRole userRole;

        @Generated
        UserAccountUserRoleBuilder() {
        }

        @Generated
        public UserAccountUserRoleBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public UserAccountUserRoleBuilder userRole(UserRole userRole) {
            this.userRole = userRole;
            return this;
        }

        @Generated
        public UserAccountUserRole build() {
            return new UserAccountUserRole(this.ident, this.userRole);
        }

        @Generated
        public String toString() {
            return "UserAccountUserRole.UserAccountUserRoleBuilder(ident=" + this.ident + ", userRole=" + this.userRole + ")";
        }
    }
}

