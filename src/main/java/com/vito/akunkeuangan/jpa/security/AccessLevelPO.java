package com.vito.akunkeuangan.jpa.security;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vito.akunkeuangan.jpa.JpaEntityType;
import com.vito.akunkeuangan.model.business.BusinessEntity;
import lombok.Generated;
import org.hibernate.annotations.Immutable;

@BusinessEntity("AccessLevel")
@Entity(
        name = "AccessLevel"
)
@NamedQueries({@NamedQuery(
        name = "AccessLevel.fetchAllAccessLevels",
        query = "FROM AccessLevel "
), @NamedQuery(
        name = "AccessLevel.fetchByName",
        query = "FROM AccessLevel WHERE accessLevelName = :name"
)})
@Immutable
@Table(
        name = "ACCESSLEVEL",
        uniqueConstraints = {}
)
public class AccessLevelPO extends JpaEntityType implements IAccessLevel {
    public AccessLevelPO(long id) {
        super(id, (String)null);
    }

    public AccessLevelPO(long id, String name) {
        super(id, name);
    }

    @Id
    @Column(
            name = "IDENT_ACCESSLEVEL",
            nullable = false,
            precision = 15
    )
    public long getIdentAccessLevel() {
        return this.getEntityIdent();
    }

    public void setIdentAccessLevel(long identAccessLevel) {
        this.setEntityIdent(identAccessLevel);
    }

    @Column(
            name = "ACCESSLEVELNAME",
            nullable = false,
            length = 64
    )
    public String getAccessLevelName() {
        return this.getName();
    }

    public void setAccessLevelName(String name) {
        this.setName(name);
    }

    @Generated
    public static AccessLevelPOBuilder builder() {
        return new AccessLevelPOBuilder();
    }

    @Generated
    public AccessLevelPO() {
    }

    @Generated
    public static class AccessLevelPOBuilder {
        @Generated
        private long id;
        @Generated
        private String name;

        @Generated
        AccessLevelPOBuilder() {
        }

        @Generated
        public AccessLevelPOBuilder id(long id) {
            this.id = id;
            return this;
        }

        @Generated
        public AccessLevelPOBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public AccessLevelPO build() {
            return new AccessLevelPO(this.id, this.name);
        }

        @Generated
        public String toString() {
            return "AccessLevelPO.AccessLevelPOBuilder(id=" + this.id + ", name=" + this.name + ")";
        }
    }
}

