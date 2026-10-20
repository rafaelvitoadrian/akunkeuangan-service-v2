package com.vito.akunkeuangan.jpa.security;

import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.vito.akunkeuangan.jpa.JpaEntity;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import lombok.Generated;

@Entity(
        name = "UserAccountPermissionProfile"
)
@Table(
        name = "USERACCOUNTPERMISSIONPROFILE"
)
@Access(AccessType.FIELD)
public class UserAccountPermissionProfilePO extends JpaEntity {
    // All permission-profile assignments in this application use participant 1.
    @Column(name = "IDENT_PARTICIPANT", nullable = false)
    private long identParticipant = 1L;

    @BusinessProperty
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "IDENT_USERACCOUNT",
            nullable = false
    )
    public UserPO userAccount;

    @BusinessProperty
    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "IDENT_PERMISSIONPROFILE",
            nullable = false
    )
    public PermissionProfilePO permissionProfile;

    @Id
    @BusinessIdentifier
    @GeneratedValue(
            generator = "seq",
            strategy = GenerationType.SEQUENCE
    )
    @SequenceGenerator(
            name = "seq",
            sequenceName = "seq_useraccpermprofile",
            allocationSize = 1
    )
    @Access(AccessType.PROPERTY)
    @Column(
            name = "IDENT_USERACCPERMISSIONPROFILE",
            nullable = false
    )
    public long getEntityIdent() {
        return super.getEntityIdent();
    }

    public Object naturalKey() {
        long var10000 = this.getEntityIdent();
        return "" + var10000 +  "," + this.permissionProfile.getIdentPermissionProfile();
    }

    public long getIdentPermissionProfile() {
        return super.getEntityIdent();
    }

    public void setIdentPermissionProfile(long ident) {
        super.setEntityIdent(ident);
    }

    public UserAccountPermissionProfilePO(long id, PermissionProfilePO permissionProfile, UserPO userAccount) {
        this.setEntityIdent(id);
        this.permissionProfile = permissionProfile;
        this.userAccount = userAccount;
    }

    public UserAccountPermissionProfilePO copyEntity(UserPO userAccountPO) {
        return builder().id(0L).userAccount(userAccountPO).permissionProfile(this.permissionProfile).build();
    }

    public String toString() {
        return "UserAccountPermissionProfilePO[permissionProfile=" + this.getPermissionProfile() + "]";
    }

    @Generated
    public static UserAccountPermissionProfilePOBuilder builder() {
        return new UserAccountPermissionProfilePOBuilder();
    }

    @Generated
    @JsonIgnore
    public UserPO getUserAccount() {
        return this.userAccount;
    }

    @Generated
    public PermissionProfilePO getPermissionProfile() {
        return this.permissionProfile;
    }

    @Generated
    public void setPermissionProfile(PermissionProfilePO permissionProfile) {
        this.permissionProfile = permissionProfile;
    }

    @Generated
    public UserAccountPermissionProfilePO() {
    }

    @Generated
    public static class UserAccountPermissionProfilePOBuilder {
        @Generated
        private long id;
        @Generated
        private PermissionProfilePO permissionProfile;
        @Generated
        private UserPO userAccount;

        @Generated
        UserAccountPermissionProfilePOBuilder() {
        }

        @Generated
        public UserAccountPermissionProfilePOBuilder id(long id) {
            this.id = id;
            return this;
        }

        @Generated
        public UserAccountPermissionProfilePOBuilder permissionProfile(PermissionProfilePO permissionProfile) {
            this.permissionProfile = permissionProfile;
            return this;
        }

        @Generated
        public UserAccountPermissionProfilePOBuilder userAccount(UserPO userAccount) {
            this.userAccount = userAccount;
            return this;
        }

        @Generated
        public UserAccountPermissionProfilePO build() {
            return new UserAccountPermissionProfilePO(this.id, this.permissionProfile, this.userAccount);
        }

        @Generated
        public String toString() {
            return "UserAccountPermissionProfilePO.UserAccountPermissionProfilePOBuilder(id=" + this.id + ", permissionProfile=" + this.permissionProfile + ", userAccount=" + this.userAccount + ")";
        }
    }
}

