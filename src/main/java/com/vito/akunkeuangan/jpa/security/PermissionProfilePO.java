package com.vito.akunkeuangan.jpa.security;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.google.common.collect.Sets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.vito.akunkeuangan.common.ICopyableEntity;
import com.vito.akunkeuangan.jpa.JpaEntity;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;

@Entity(
        name = "PermissionProfile"
)
@BusinessEntity("PermissionProfile")
@Table(
        name = "PermissionProfile",
        uniqueConstraints = {}
)
@Access(AccessType.FIELD)
@NamedQueries({@NamedQuery(
        name = "permissionProfile.findByNameAndOwner",
        query = "SELECT o FROM PermissionProfile o WHERE o.name = :name"
), @NamedQuery(
        name = "permissionProfile.findIndividualByUserAccount",
        query = "SELECT pp from PermissionProfile pp WHERE pp.userAccount.id = :identUserAccount"
), @NamedQuery(
        name = "permissionProfile.findByUserRole",
        query = "SELECT pp from PermissionProfile pp join pp.userRoleSet urs where urs.identUserRole = :identUserRole"
)})
public class PermissionProfilePO extends JpaEntity implements ICopyableEntity<PermissionProfilePO> {
    public static final String FIND_PERMISSION_PROFILE_BY_NAME_AND_OWNER = "permissionProfile.findByNameAndOwner";
    public static final String FIND_PERMISSION_PROFILES_BY_USERACCOUNT_AND_PARTICIPANT = "permissionProfile.findByUserAccountAndStakeHolder";
    public static final String FIND_PERMISSION_PROFILES_BY_PARTICIPANT = "permissionProfile.findByParticipant";
    public static final String FIND_PERMISSION_PROFILES_BY_AGREEMENT = "permissionProfile.findByAgreement";
    public static final String FIND_INDIVIDUAL_PERMISSION_PROFILES_BY_USERACCOUNT = "permissionProfile.findIndividualByUserAccount";
    public static final String FIND_PERMISSION_PROFILES_BY_USERROLE = "permissionProfile.findByUserRole";
    @Transient
    private boolean needsConfirmation;
    @BusinessProperty
    @Column(
            name = "NAME"
    )
    private String name;
    @BusinessProperty
    @ManyToMany(
            cascade = {CascadeType.ALL}
    )
    @JoinTable(
            name = "PERMISSIONPROFILEUSERROLE",
            joinColumns = {@JoinColumn(
                    name = "IDENT_PERMISSIONPROFILE"
            )},
            inverseJoinColumns = {@JoinColumn(
                    name = "IDENT_USERROLE"
            )}
    )
    private Set<UserRolePO> userRoleSet = new HashSet();
    @BusinessProperty
    @ManyToOne(
            cascade = {CascadeType.ALL}
    )
    @JoinColumn(
            name = "IDENT_USERACCOUNT"
    )
    private UserPO userAccount;

    @BusinessProperty
    @Column(
            name = "DEACTIVATIONDATE"
    )
    private LocalDate deactivationDate;

    @Id
    @GeneratedValue(
            generator = "seq",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "seq",
            sequenceName = "seq_permissionprofile",
            allocationSize = 1
    )
    @Access(AccessType.PROPERTY)
    @Column(
            name = "IDENT_PERMISSIONPROFILE",
            nullable = false
    )
    public long getEntityIdent() {
        return super.getEntityIdent();
    }

    public long getIdentPermissionProfile() {
        return super.getEntityIdent();
    }

    public void setIdentPermissionProfile(long ident) {
        super.setEntityIdent(ident);
    }

    public PermissionProfilePO(long identPermissionProfile) {
        super(identPermissionProfile);
    }

    public PermissionProfilePO(long identPermissionProfile, String name, Set<UserRolePO> userRoles, LocalDate deactivationDate, UserPO userAccount) {
        super(identPermissionProfile);
        this.name = name;
        this.deactivationDate = deactivationDate;
        this.setUserRoleSet(userRoles);
        this.userAccount = userAccount;
    }


    @Transient
    public UserRolePO[] getUserRoles() {
        return (UserRolePO[])this.userRoleSet.toArray(new UserRolePO[this.userRoleSet.size()]);
    }

    @Transient
    public void setUserRoles(UserRolePO[] userRoles) {
        Set<UserRolePO> values = Sets.newHashSet(userRoles);
        this.userRoleSet.clear();
        this.userRoleSet.addAll(values);
    }

    @BusinessIdentifier
    public String getBusinessIdentifier() {
        return ("AKN/PERMISSION");
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withEntity(this.userAccount).withObject(this.name).build();
    }

    @Transient
    public boolean isNeedsConfirmation() {
        return this.needsConfirmation;
    }

    public void setNeedsConfirmation(boolean needsConfirmation) {
        this.needsConfirmation = needsConfirmation;
    }

    public PermissionProfilePO copyEntity() {
        return builder().userRoles(this.getUserRoleSet()).userAccount(this.getUserAccount()).name(this.getName()).deactivationDate(this.getDeactivationDate()).build();
    }

    @Transient
    public boolean isDeactivated() {
        return this.deactivationDate != null;
    }

    @Transient
    public String getFullName() {
        return   "AKN/" + this.getName();
    }

    public String toString() {
        String var10000 = this.getName();
        return "PermissionProfilePO[name='" + var10000  + ", userRoleSet=" + this.getUserRoleSet() + ", " +
                "deactivationDate=" + this.getDeactivationDate() + ", userAccount=" + (this.getUserAccount() != null
                ? this.getUserAccount().getName() : "") + "]";
    }

    @Transient
    public boolean isIndividual() {
        return this.getUserAccount() != null;
    }

    @Generated
    public static PermissionProfilePOBuilder builder() {
        return new PermissionProfilePOBuilder();
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }


    @Generated
    public void setUserRoleSet(Set<UserRolePO> userRoleSet) {
        this.userRoleSet = userRoleSet;
    }


    @Generated
    public void setUserAccount(UserPO userAccount) {
        this.userAccount = userAccount;
    }

    @Generated
    public void setDeactivationDate(LocalDate deactivationDate) {
        this.deactivationDate = deactivationDate;
    }

    @Generated
    public String getName() {
        return this.name;
    }


    @Generated
    public Set<UserRolePO> getUserRoleSet() {
        return this.userRoleSet;
    }

    @Generated
    @JsonIgnore
    public UserPO getUserAccount() {
        return this.userAccount;
    }


    @Generated
    public LocalDate getDeactivationDate() {
        return this.deactivationDate;
    }

    @Generated
    public PermissionProfilePO() {
    }

    @Generated
    public static class PermissionProfilePOBuilder {
        @Generated
        private long identPermissionProfile;
        @Generated
        private String name;
        @Generated
        private ArrayList<UserRolePO> userRoles;
        @Generated
        private LocalDate deactivationDate;
        @Generated
        private UserPO userAccount;

        @Generated
        PermissionProfilePOBuilder() {
        }

        @Generated
        public PermissionProfilePOBuilder identPermissionProfile(long identPermissionProfile) {
            this.identPermissionProfile = identPermissionProfile;
            return this;
        }

        @Generated
        public PermissionProfilePOBuilder name(String name) {
            this.name = name;
            return this;
        }


        @Generated
        public PermissionProfilePOBuilder userRole(UserRolePO userRole) {
            if (this.userRoles == null) {
                this.userRoles = new ArrayList();
            }

            this.userRoles.add(userRole);
            return this;
        }

        @Generated
        public PermissionProfilePOBuilder userRoles(Collection<? extends UserRolePO> userRoles) {
            if (userRoles == null) {
                throw new NullPointerException("userRoles cannot be null");
            } else {
                if (this.userRoles == null) {
                    this.userRoles = new ArrayList();
                }

                this.userRoles.addAll(userRoles);
                return this;
            }
        }

        @Generated
        public PermissionProfilePOBuilder clearUserRoles() {
            if (this.userRoles != null) {
                this.userRoles.clear();
            }

            return this;
        }

        @Generated
        public PermissionProfilePOBuilder deactivationDate(LocalDate deactivationDate) {
            this.deactivationDate = deactivationDate;
            return this;
        }


        @Generated
        public PermissionProfilePOBuilder userAccount(UserPO userAccount) {
            this.userAccount = userAccount;
            return this;
        }

        @Generated
        public PermissionProfilePO build() {
            Set<UserRolePO> userRoleSet;
            switch (this.userRoles == null ? 0 : this.userRoles.size()) {
                case 0:
                    userRoleSet = Collections.emptySet();
                    break;
                case 1:
                    userRoleSet = Collections.singleton(this.userRoles.get(0));
                    break;
                default:
                    Set<UserRolePO> tmp = new LinkedHashSet<>(this.userRoles.size() < 1073741824 ? 1 + this.userRoles.size() + (this.userRoles.size() - 3) / 3 : Integer.MAX_VALUE);
                    tmp.addAll(this.userRoles);
                    userRoleSet = Collections.unmodifiableSet(tmp);
            }

            return new PermissionProfilePO(this.identPermissionProfile, this.name, userRoleSet, this.deactivationDate, this.userAccount);
        }

        @Generated
        public String toString() {
            return "PermissionProfilePO.PermissionProfilePOBuilder(identPermissionProfile=" + this.identPermissionProfile + ", name=" + this.name + ", accountGroups=" + ", userRoles=" + this.userRoles + ", deactivationDate=" + this.deactivationDate + ", userAccount=" + this.userAccount + ")";
        }
    }
}

//public PermissionProfilePO(long identPermissionProfile, String name, Set<UserRolePO> userRoles, LocalDate deactivationDate, UserPO userAccount) {
//    super(identPermissionProfile);
//    this.name = name;
//    this.deactivationDate = deactivationDate;
//    this.setUserRoleSet(userRoles);
//    this.userAccount = userAccount;
//}
