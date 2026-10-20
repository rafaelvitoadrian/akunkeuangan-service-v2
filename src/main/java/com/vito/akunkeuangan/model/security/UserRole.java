package com.vito.akunkeuangan.model.security;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.stream.Stream;
import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import com.vito.akunkeuangan.model.util.ActivationStatus;
import lombok.Generated;

@BusinessEntity("UserRole")
public class UserRole extends Base implements IUserRole {
    @BusinessIdentifier
    protected String shortname;
    private String name;
    private String description;
    private ActivationStatus activationStatus;
    private LocalDateTime lastUpdate;
    private boolean applicableForPOA;
    private UserRoleFunction[] userRoleFunctions = new UserRoleFunction[0];
    private boolean internal;

    public UserRole(long ident, String name, String shortname, String description, ActivationStatus activationStatus, LocalDateTime lastUpdate, boolean isApplicableForPoA, boolean isInternal, UserRoleFunction[] userRoleFunctions) {
        super(ident);
        this.name = name;
        this.shortname = shortname;
        this.description = description;
        this.activationStatus = activationStatus;
        this.lastUpdate = lastUpdate;
        this.applicableForPOA = isApplicableForPoA;
        if (userRoleFunctions != null) {
            this.userRoleFunctions = userRoleFunctions;
        }

    }

    public String toString() {
        return this.name;
    }

    public String getShortname() {
        return this.shortname;
    }

    public void setShortname(String shortname) {
        this.shortname = shortname;
    }

    public UserRoleFunction[] getUserRoleFunctions() {
        return this.userRoleFunctions;
    }

    public void setUserRoleFunctions(UserRoleFunction[] userRoleFunction) {
        this.userRoleFunctions = userRoleFunction;
    }

    public LocalDateTime getLastUpdate() {
        return this.lastUpdate;
    }

    public boolean hasAccess(String functionName, long accessLevel) {
        return Stream.of(this.userRoleFunctions).anyMatch((rf) -> {
            return rf.hasMinimumAccessLevel(functionName, accessLevel);
        });
    }

    public boolean hasFunction(String functionName) {
        return Stream.of(this.userRoleFunctions).anyMatch((rf) -> {
            return rf.hasFunction(functionName);
        });
    }

    public void setIdentUserRole(long ident) {
        this.setIdent(ident);
    }

    public long getIdentUserRole() {
        return this.getIdent();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (!(o instanceof UserRole)) {
            return false;
        } else if (!super.equals(o)) {
            return false;
        } else {
            boolean var10000;
            label39: {
                UserRole userRole = (UserRole)o;
                if (this.shortname != null) {
                    if (this.shortname.equals(userRole.shortname)) {
                        break label39;
                    }
                } else if (userRole.shortname == null) {
                    break label39;
                }

                var10000 = false;
                return var10000;
            }

            var10000 = true;
            return var10000;
        }
    }

    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (this.shortname != null ? this.shortname.hashCode() : 0);
        return result;
    }

    @Generated
    public static UserRoleBuilder builder() {
        return new UserRoleBuilder();
    }

    @Generated
    public UserRole() {
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getDescription() {
        return this.description;
    }

    @Generated
    public ActivationStatus getActivationStatus() {
        return this.activationStatus;
    }

    @Generated
    public boolean isApplicableForPOA() {
        return this.applicableForPOA;
    }

    @Generated
    public boolean isInternal() {
        return this.internal;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setDescription(String description) {
        this.description = description;
    }

    @Generated
    public void setActivationStatus(ActivationStatus activationStatus) {
        this.activationStatus = activationStatus;
    }

    @Generated
    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    @Generated
    public void setApplicableForPOA(boolean applicableForPOA) {
        this.applicableForPOA = applicableForPOA;
    }

    @Generated
    public void setInternal(boolean internal) {
        this.internal = internal;
    }

    @Generated
    public static class UserRoleBuilder {
        @Generated
        private long ident;
        @Generated
        private String name;
        @Generated
        private String shortname;
        @Generated
        private String description;
        @Generated
        private ActivationStatus activationStatus;
        @Generated
        private LocalDateTime lastUpdate;
        @Generated
        private boolean isApplicableForPoA;
        @Generated
        private boolean isInternal;
        @Generated
        private UserRoleFunction[] userRoleFunctions;

        @Generated
        UserRoleBuilder() {
        }

        @Generated
        public UserRoleBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public UserRoleBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public UserRoleBuilder shortname(String shortname) {
            this.shortname = shortname;
            return this;
        }

        @Generated
        public UserRoleBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public UserRoleBuilder activationStatus(ActivationStatus activationStatus) {
            this.activationStatus = activationStatus;
            return this;
        }

        @Generated
        public UserRoleBuilder lastUpdate(LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        @Generated
        public UserRoleBuilder isApplicableForPoA(boolean isApplicableForPoA) {
            this.isApplicableForPoA = isApplicableForPoA;
            return this;
        }

        @Generated
        public UserRoleBuilder isInternal(boolean isInternal) {
            this.isInternal = isInternal;
            return this;
        }

        @Generated
        public UserRoleBuilder userRoleFunctions(UserRoleFunction[] userRoleFunctions) {
            this.userRoleFunctions = userRoleFunctions;
            return this;
        }

        @Generated
        public UserRole build() {
            return new UserRole(this.ident, this.name, this.shortname, this.description, this.activationStatus, this.lastUpdate, this.isApplicableForPoA, this.isInternal, this.userRoleFunctions);
        }

        @Generated
        public String toString() {
            long var10000 = this.ident;
            return "UserRole.UserRoleBuilder(ident=" + var10000 + ", name=" + this.name + ", shortname=" + this.shortname + ", description=" + this.description + ", activationStatus=" + this.activationStatus + ", lastUpdate=" + this.lastUpdate + ", isApplicableForPoA=" + this.isApplicableForPoA + ", isInternal=" + this.isInternal + ", userRoleFunctions=" + Arrays.deepToString(this.userRoleFunctions) + ")";
        }
    }
}

