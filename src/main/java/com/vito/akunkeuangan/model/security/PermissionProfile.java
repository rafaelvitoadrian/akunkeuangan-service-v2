package com.vito.akunkeuangan.model.security;

import java.time.LocalDate;
import java.util.Arrays;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.model.users.Users;
import lombok.Generated;

@BusinessEntity("PermissionProfile")
public class PermissionProfile extends Base {
    @BusinessProperty
    private String name;
    @BusinessProperty
    private UserRole[] userRoles = new UserRole[0];
    private Users userAccount;
    @BusinessProperty
    private LocalDate deactivationDate;

    public PermissionProfile(long identPermissionProfile, String name, UserRole[] userRoles, LocalDate deactivationDate, Users userAccount) {
        super(identPermissionProfile);
        this.name = name;


        if (userRoles != null) {
            this.userRoles = userRoles;
        }

        this.deactivationDate = deactivationDate;
        this.userAccount = userAccount;
    }


    public LocalDate getDeactivationDate() {
        return this.deactivationDate;
    }

    public void setIdentPermissionProfile(long identPermissionProfile) {
        this.setIdent(identPermissionProfile);
    }

    @BusinessProperty
    public long getIdentPermissionProfile() {
        return this.getIdent();
    }

    public boolean isIndividual() {
        return this.userAccount != null;
    }

    @Generated
    public static PermissionProfileBuilder builder() {
        return new PermissionProfileBuilder();
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setUserRoles(UserRole[] userRoles) {
        this.userRoles = userRoles;
    }


    @Generated
    public void setUserAccount(Users userAccount) {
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
    public UserRole[] getUserRoles() {
        return this.userRoles;
    }


    @Generated
    public Users getUserAccount() {
        return this.userAccount;
    }


    @Generated
    public PermissionProfile() {
    }

    @Generated
    public static class PermissionProfileBuilder {
        @Generated
        private long identPermissionProfile;
        @Generated
        private String name;
        @Generated
        private UserRole[] userRoles;
        @Generated
        private LocalDate deactivationDate;
        @Generated
        private Users userAccount;
        @Generated
        PermissionProfileBuilder() {
        }

        @Generated
        public PermissionProfileBuilder identPermissionProfile(long identPermissionProfile) {
            this.identPermissionProfile = identPermissionProfile;
            return this;
        }

        @Generated
        public PermissionProfileBuilder name(String name) {
            this.name = name;
            return this;
        }


        @Generated
        public PermissionProfileBuilder userRoles(UserRole[] userRoles) {
            this.userRoles = userRoles;
            return this;
        }


        @Generated
        public PermissionProfileBuilder deactivationDate(LocalDate deactivationDate) {
            this.deactivationDate = deactivationDate;
            return this;
        }

        @Generated
        public PermissionProfileBuilder userAccount(Users userAccount) {
            this.userAccount = userAccount;
            return this;
        }


        @Generated
        public PermissionProfile build() {
            return new PermissionProfile(this.identPermissionProfile, this.name, this.userRoles, this.deactivationDate, this.userAccount);
        }

        @Generated
        public String toString() {
            long var10000 = this.identPermissionProfile;
            return "PermissionProfile.PermissionProfileBuilder(identPermissionProfile=" + var10000 + ", name=" + this.name + ", userRoles=" + Arrays.deepToString(this.userRoles)  + ", deactivationDate=" + this.deactivationDate + ", userAccount=" + this.userAccount + ")";
        }
    }
}

