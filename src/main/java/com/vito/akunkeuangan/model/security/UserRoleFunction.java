package com.vito.akunkeuangan.model.security;

import com.vito.akunkeuangan.model.Base;
import lombok.Generated;

public class UserRoleFunction extends Base implements Cloneable, IUserRoleFunction {
    private AccessLevel accessLevel;
    private Function function;

    public UserRoleFunction(long ident, AccessLevel accessLevel, Function function) {
        super(ident);
        this.function = function;
        this.accessLevel = accessLevel;
    }

    public UserRoleFunction clone() throws CloneNotSupportedException {
        UserRoleFunction theClone = (UserRoleFunction)super.clone();
        theClone.accessLevel = this.accessLevel;
        return theClone;
    }

    public AccessLevel getAccessLevel() {
        return this.accessLevel;
    }

    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public Function getFunction() {
        return this.function;
    }

    public boolean hasMinimumAccessLevel(String functionName, long accessLevel) {
        return this.hasFunction(functionName) && this.hasMinimumAccessLevel(accessLevel);
    }

    public boolean hasFunction(String functionName) {
        if (this.getFunction() == null) {
            throw new IllegalStateException("No function on UserRoleFunction:" + this);
        } else {
            return this.getFunction().getFunctionName().equals(functionName);
        }
    }

    public boolean hasMinimumAccessLevel(long accessLevel) {
        if (this.getAccessLevel() == null) {
            throw new IllegalStateException("No access level on UserRoleFunction:" + this);
        } else {
            return this.getAccessLevel().getIdentAccessLevel() >= accessLevel;
        }
    }

    public void setFunction(Function function) {
        this.function = function;
    }

    public boolean equals(Object o) {
        if (o != null && this.function != null && o instanceof UserRoleFunction) {
            Function cmp = ((UserRoleFunction)o).getFunction();
            return this.function.getIdentFunction() == cmp.getIdentFunction();
        } else {
            return false;
        }
    }

    public int hashCode() {
        return this.function == null ? 0 : (int)(this.function.getIdentFunction() ^ this.function.getIdentFunction() >>> 32);
    }

    @Generated
    public static UserRoleFunctionBuilder builder() {
        return new UserRoleFunctionBuilder();
    }

    @Generated
    public UserRoleFunction() {
    }

    @Generated
    public static class UserRoleFunctionBuilder {
        @Generated
        private long ident;
        @Generated
        private AccessLevel accessLevel;
        @Generated
        private Function function;

        @Generated
        UserRoleFunctionBuilder() {
        }

        @Generated
        public UserRoleFunctionBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public UserRoleFunctionBuilder accessLevel(AccessLevel accessLevel) {
            this.accessLevel = accessLevel;
            return this;
        }

        @Generated
        public UserRoleFunctionBuilder function(Function function) {
            this.function = function;
            return this;
        }

        @Generated
        public UserRoleFunction build() {
            return new UserRoleFunction(this.ident, this.accessLevel, this.function);
        }

        @Generated
        public String toString() {
            return "UserRoleFunction.UserRoleFunctionBuilder(ident=" + this.ident + ", accessLevel=" + this.accessLevel + ", function=" + this.function + ")";
        }
    }
}
