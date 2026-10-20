package com.vito.akunkeuangan.jpa.security;

import com.google.common.collect.Sets;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.TableGenerator;
import javax.persistence.Transient;

import com.vito.akunkeuangan.jpa.EditableJpaEntity;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.model.security.IUserRole;
import com.vito.akunkeuangan.model.security.IUserRoleFunction;
import com.vito.akunkeuangan.model.util.ActivationStatus;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;
import org.hibernate.annotations.Type;

@BusinessEntity("UserRole")
@Entity(
        name = "UserRole"
)
@TableGenerator(
        name = "GENERATOR",
        table = "SEQ_CSD",
        pkColumnName = "IDENT",
        valueColumnName = "LASTKEYVALUE",
        pkColumnValue = "com.nasdaq.xcsd.persistence.jpa.security.UserRolePO",
        allocationSize = 1
)
@Table(
        name = "USERROLE",
        uniqueConstraints = {}
)
public class UserRolePO extends EditableJpaEntity implements IUserRole {
    @BusinessProperty
    private String name;
    @BusinessIdentifier
    @BusinessProperty
    private String shortname;
    @BusinessProperty
    private String description;
    @BusinessProperty
    private LocalDateTime lastUpdate;
    @BusinessProperty
    private ActivationStatus activationStatus;
    @BusinessProperty("Functions")
    private Set<UserRoleFunctionPO> userRoleFunctions = new HashSet();
    @BusinessProperty
    private boolean internal;
    @BusinessProperty
    private boolean applicableForPOA;
    @BusinessProperty
    private Long identUserAccount;

    public UserRolePO(long id) {
        super(id);
    }

    private UserRolePO(long ident, String name, String shortname, String description, LocalDateTime lastUpdate, ActivationStatus activationStatus, Set<UserRoleFunctionPO> userRoleFunctions, boolean internal, boolean applicableForPOA, Long identUserAccount) {
        super(ident);
        this.name = name;
        this.shortname = shortname;
        this.description = description;
        this.lastUpdate = lastUpdate;
        this.activationStatus = activationStatus;
        this.setFunctionsInRole_((Set)(userRoleFunctions == null ? Sets.newHashSet() : userRoleFunctions));
        this.internal = internal;
        this.applicableForPOA = applicableForPOA;
        this.identUserAccount = identUserAccount;
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.shortname).build();
    }

    @Id
    @GeneratedValue(
            strategy = GenerationType.TABLE,
            generator = "GENERATOR"
    )
    @Column(
            name = "IDENT_USERROLE",
            nullable = false,
            precision = 15
    )
    public long getIdentUserRole() {
        return this.getEntityIdent();
    }

    public void setIdentUserRole(long identUserRole) {
        this.setEntityIdent(identUserRole);
    }

    @Column(
            name = "NAME",
            nullable = false,
            length = 50
    )
    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(
            name = "SHORTNAME",
            nullable = false,
            length = 15
    )
    public String getShortname() {
        return this.shortname;
    }

    public void setShortname(String shortname) {
        this.shortname = shortname;
    }

    @Column(
            name = "DESCRIPTION",
            nullable = true,
            length = 250
    )
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Column(
            name = "IDENT_USERACCOUNT"
    )
    public Long getIdentUserAccount() {
        return this.identUserAccount;
    }

    public void setIdentUserAccount(Long identUserAccount) {
        this.identUserAccount = identUserAccount;
    }

    @Transient
    public IUserRoleFunction[] getUserRoleFunctions() {
        return (IUserRoleFunction[])this.getFunctionsInRole_().toArray(new IUserRoleFunction[this.getFunctionsInRole_().size()]);
    }

    @OneToMany(
            mappedBy = "id.userRole",
            cascade = {CascadeType.ALL},
            fetch = FetchType.LAZY
    )
    public Set<UserRoleFunctionPO> getFunctionsInRole_() {
        if (this.userRoleFunctions == null) {
            this.userRoleFunctions = Sets.newHashSet();
        }

        return this.userRoleFunctions;
    }

    public void setFunctionsInRole_(Set<UserRoleFunctionPO> userRoleFunctions) {
        userRoleFunctions.forEach((urf) -> {
            urf.setUserRole(this);
        });
        this.userRoleFunctions = userRoleFunctions;
    }

    @Column(
            name = "LASTUPDATE",
            nullable = false,
            length = 30
    )
    public LocalDateTime getLastUpdate() {
        return this.lastUpdate;
    }

    public void setLastUpdate(LocalDateTime lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    @Enumerated(EnumType.ORDINAL)
    @Column(
            name = "ACTIVATIONSTATUS",
            nullable = false,
            length = 5
    )
    public ActivationStatus getActivationStatus() {
        return this.activationStatus;
    }

    public void setActivationStatus(ActivationStatus activationStatus) {
        this.activationStatus = activationStatus;
    }

    @Column(
            name = "INTERNAL",
            nullable = false
    )
    @Type(
            type = "org.hibernate.type.NumericBooleanType"
    )
    public boolean isInternal() {
        return this.internal;
    }

    public void setInternal(boolean internal) {
        this.internal = internal;
    }

    @Column(
            name = "ISAPPLICABLEFORPOA",
            nullable = false
    )
    @Type(
            type = "org.hibernate.type.NumericBooleanType"
    )
    public boolean isApplicableForPOA() {
        return this.applicableForPOA;
    }

    public void setApplicableForPOA(boolean applicableForPOA) {
        this.applicableForPOA = applicableForPOA;
    }

    public String toString() {
        StringBuilder ret = new StringBuilder(this.name + "\n");
        Iterator var2 = this.userRoleFunctions.iterator();

        while(var2.hasNext()) {
            UserRoleFunctionPO userRoleFunctionPO = (UserRoleFunctionPO)var2.next();
            ret.append(userRoleFunctionPO.getFunction().getFunctionName()).append(" ").append(userRoleFunctionPO.getAccessLevel()).append("\n");
        }

        return ret.toString();
    }

    public boolean hasFunction(String functionName) {
        return this.userRoleFunctions.stream().anyMatch((rf) -> {
            return rf.hasFunction(functionName);
        });
    }

    public boolean hasFunction(UserRoleFunctionPO function) {
        return this.userRoleFunctions.stream().anyMatch((rf) -> {
            return rf.getId().equals(function.getId());
        });
    }

    @Generated
    public static UserRolePOBuilder builder() {
        return new UserRolePOBuilder();
    }

    @Generated
    public UserRolePO() {
    }

    @Generated
    public static class UserRolePOBuilder {
        @Generated
        private long ident;
        @Generated
        private String name;
        @Generated
        private String shortname;
        @Generated
        private String description;
        @Generated
        private LocalDateTime lastUpdate;
        @Generated
        private ActivationStatus activationStatus;
        @Generated
        private Set<UserRoleFunctionPO> userRoleFunctions;
        @Generated
        private boolean internal;
        @Generated
        private boolean applicableForPOA;
        @Generated
        private Long identUserAccount;

        @Generated
        UserRolePOBuilder() {
        }

        @Generated
        public UserRolePOBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public UserRolePOBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public UserRolePOBuilder shortname(String shortname) {
            this.shortname = shortname;
            return this;
        }

        @Generated
        public UserRolePOBuilder description(String description) {
            this.description = description;
            return this;
        }

        @Generated
        public UserRolePOBuilder lastUpdate(LocalDateTime lastUpdate) {
            this.lastUpdate = lastUpdate;
            return this;
        }

        @Generated
        public UserRolePOBuilder activationStatus(ActivationStatus activationStatus) {
            this.activationStatus = activationStatus;
            return this;
        }

        @Generated
        public UserRolePOBuilder userRoleFunctions(Set<UserRoleFunctionPO> userRoleFunctions) {
            this.userRoleFunctions = userRoleFunctions;
            return this;
        }

        @Generated
        public UserRolePOBuilder internal(boolean internal) {
            this.internal = internal;
            return this;
        }

        @Generated
        public UserRolePOBuilder applicableForPOA(boolean applicableForPOA) {
            this.applicableForPOA = applicableForPOA;
            return this;
        }

        @Generated
        public UserRolePOBuilder identUserAccount(Long identUserAccount) {
            this.identUserAccount = identUserAccount;
            return this;
        }

        @Generated
        public UserRolePO build() {
            return new UserRolePO(this.ident, this.name, this.shortname, this.description, this.lastUpdate, this.activationStatus, this.userRoleFunctions, this.internal, this.applicableForPOA, this.identUserAccount);
        }

        @Generated
        public String toString() {
            return "UserRolePO.UserRolePOBuilder(ident=" + this.ident + ", name=" + this.name + ", shortname=" + this.shortname + ", description=" + this.description + ", lastUpdate=" + this.lastUpdate + ", activationStatus=" + this.activationStatus + ", userRoleFunctions=" + this.userRoleFunctions + ", internal=" + this.internal + ", applicableForPOA=" + this.applicableForPOA + ", identUserAccount=" + this.identUserAccount + ")";
        }
    }
}

