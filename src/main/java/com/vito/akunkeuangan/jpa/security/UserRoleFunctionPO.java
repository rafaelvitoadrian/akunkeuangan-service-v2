package com.vito.akunkeuangan.jpa.security;

import java.io.Serializable;
import javax.persistence.Embeddable;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.vito.akunkeuangan.common.ValueObject;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.model.security.IUserRoleFunction;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;

@Entity(
        name = "UserRoleFunction"
)
@Table(
        name = "USERROLEFUNCTION"
)
public class UserRoleFunctionPO extends ValueObject<UserRoleFunctionPO> implements IUserRoleFunction {
    @EmbeddedId
    private PrimaryKey id = new PrimaryKey();
    @BusinessProperty
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "IDENT_ACCESSLEVEL"
    )
    private AccessLevelPO accessLevel;

    public UserRoleFunctionPO(FunctionPO function, UserRolePO userRole, AccessLevelPO accessLevel) {
        this.setFunction(function);
        this.setUserRole(userRole);
        this.accessLevel = accessLevel;
    }

    public UserRolePO getUserRole() {
        return this.id.getUserRole();
    }

    public void setUserRole(UserRolePO userRole) {
        this.id.setUserRole(userRole);
    }

    @BusinessProperty
    public FunctionPO getFunction() {
        return this.id.getFunction();
    }

    public void setFunction(FunctionPO function) {
        this.id.setFunction(function);
    }

    public boolean hasFunction(String functionName) {
        if (this.getFunction() == null) {
            throw new IllegalStateException("No function on UserRoleFunction:" + this);
        } else {
            return this.getFunction().getFunctionName().equals(functionName);
        }
    }

    @Transient
    public PrimaryKey getId() {
        return this.id;
    }

    public UserRoleFunctionPO copyEntity() {
        return builder().function(this.getFunction()).accessLevel(this.accessLevel).userRole(this.getUserRole()).build();
    }

    @Generated
    public static UserRoleFunctionPOBuilder builder() {
        return new UserRoleFunctionPOBuilder();
    }

    @Generated
    public UserRoleFunctionPO() {
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof UserRoleFunctionPO)) {
            return false;
        } else {
            UserRoleFunctionPO other = (UserRoleFunctionPO)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof UserRoleFunctionPO;
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        return result;
    }

    @Generated
    public AccessLevelPO getAccessLevel() {
        return this.accessLevel;
    }

    @Generated
    public void setAccessLevel(AccessLevelPO accessLevel) {
        this.accessLevel = accessLevel;
    }

    @Generated
    public static class UserRoleFunctionPOBuilder {
        @Generated
        private FunctionPO function;
        @Generated
        private UserRolePO userRole;
        @Generated
        private AccessLevelPO accessLevel;

        @Generated
        UserRoleFunctionPOBuilder() {
        }

        @Generated
        public UserRoleFunctionPOBuilder function(FunctionPO function) {
            this.function = function;
            return this;
        }

        @Generated
        public UserRoleFunctionPOBuilder userRole(UserRolePO userRole) {
            this.userRole = userRole;
            return this;
        }

        @Generated
        public UserRoleFunctionPOBuilder accessLevel(AccessLevelPO accessLevel) {
            this.accessLevel = accessLevel;
            return this;
        }

        @Generated
        public UserRoleFunctionPO build() {
            return new UserRoleFunctionPO(this.function, this.userRole, this.accessLevel);
        }

        @Generated
        public String toString() {
            return "UserRoleFunctionPO.UserRoleFunctionPOBuilder(function=" + this.function + ", userRole=" + this.userRole + ", accessLevel=" + this.accessLevel + ")";
        }
    }

    @Embeddable
    public static class PrimaryKey implements Serializable {
        @ManyToOne(
                fetch = FetchType.LAZY
        )
        @JoinColumn(
                name = "IDENT_FUNCTION",
                insertable = false,
                updatable = false,
                nullable = false
        )
        private FunctionPO function;
        @ManyToOne(
                fetch = FetchType.LAZY
        )
        @JoinColumn(
                name = "IDENT_USERROLE",
                insertable = false,
                updatable = false,
                nullable = false
        )
        private UserRolePO userRole;

        public String toString() {
            return NaturalKeyBuilder.aNaturalKey().withEntity(this.function).withEntity(this.userRole).build();
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof PrimaryKey)) {
                return false;
            } else {
                PrimaryKey other = (PrimaryKey)o;
                if (!other.canEqual(this)) {
                    return false;
                } else {
                    Object this$function = this.getFunction();
                    Object other$function = other.getFunction();
                    if (this$function == null) {
                        if (other$function != null) {
                            return false;
                        }
                    } else if (!this$function.equals(other$function)) {
                        return false;
                    }

                    Object this$userRole = this.getUserRole();
                    Object other$userRole = other.getUserRole();
                    if (this$userRole == null) {
                        if (other$userRole != null) {
                            return false;
                        }
                    } else if (!this$userRole.equals(other$userRole)) {
                        return false;
                    }

                    return true;
                }
            }
        }

        @Generated
        protected boolean canEqual(Object other) {
            return other instanceof PrimaryKey;
        }

        @Generated
        public int hashCode() {
            boolean PRIME = true;
            int result = 1;
            Object $function = this.getFunction();
            result = result * 59 + ($function == null ? 43 : $function.hashCode());
            Object $userRole = this.getUserRole();
            result = result * 59 + ($userRole == null ? 43 : $userRole.hashCode());
            return result;
        }

        @Generated
        protected PrimaryKey() {
        }

        @Generated
        void setFunction(FunctionPO function) {
            this.function = function;
        }

        @Generated
        void setUserRole(UserRolePO userRole) {
            this.userRole = userRole;
        }

        @Generated
        FunctionPO getFunction() {
            return this.function;
        }

        @Generated
        UserRolePO getUserRole() {
            return this.userRole;
        }
    }
}

