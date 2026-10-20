package com.vito.akunkeuangan.jpa.security;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vito.akunkeuangan.jpa.JpaEntity;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.model.security.IAuthLevel;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;
import org.hibernate.annotations.Immutable;

@BusinessEntity("AuthLevel")
@Entity(
        name = "AuthLevel"
)
@NamedQueries({@NamedQuery(
        name = "AuthLevel.fetchAllAuthLevels",
        query = "FROM AuthLevel "
)})
@Immutable
@Table(
        name = "AUTHLEVEL",
        uniqueConstraints = {}
)
public class AuthLevelPO extends JpaEntity implements IAuthLevel {
    @BusinessProperty("Name")
    @BusinessIdentifier
    private String authLevelName;

    private AuthLevelPO(long ident, String authLevelName) {
        super(ident);
        this.authLevelName = authLevelName;
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.authLevelName).build();
    }

    @Id
    @Column(
            name = "IDENT_AUTHLEVEL",
            nullable = false,
            insertable = true,
            updatable = true,
            precision = 15,
            scale = 0
    )
    public long getIdentAuthLevel() {
        return this.getEntityIdent();
    }

    public void setIdentAuthLevel(long identAuthLevel) {
        this.setEntityIdent(identAuthLevel);
    }

    @Column(
            name = "AUTHLEVELNAME",
            unique = false,
            nullable = false,
            insertable = true,
            updatable = true,
            length = 64
    )
    public String getAuthLevelName() {
        return this.authLevelName;
    }

    @Generated
    public static AuthLevelPOBuilder builder() {
        return new AuthLevelPOBuilder();
    }

    @Generated
    public void setAuthLevelName(String authLevelName) {
        this.authLevelName = authLevelName;
    }

    @Generated
    public AuthLevelPO() {
    }

    @Generated
    public static class AuthLevelPOBuilder {
        @Generated
        private long ident;
        @Generated
        private String authLevelName;

        @Generated
        AuthLevelPOBuilder() {
        }

        @Generated
        public AuthLevelPOBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public AuthLevelPOBuilder authLevelName(String authLevelName) {
            this.authLevelName = authLevelName;
            return this;
        }

        @Generated
        public AuthLevelPO build() {
            return new AuthLevelPO(this.ident, this.authLevelName);
        }

        @Generated
        public String toString() {
            return "AuthLevelPO.AuthLevelPOBuilder(ident=" + this.ident + ", authLevelName=" + this.authLevelName + ")";
        }
    }
}

