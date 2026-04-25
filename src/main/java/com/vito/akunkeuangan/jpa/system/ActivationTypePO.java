package com.vito.akunkeuangan.jpa.system;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;
import org.hibernate.annotations.Immutable;

import javax.persistence.*;

@Entity(
        name = "ActivationType"
)
@Immutable
@NamedQueries({@NamedQuery(
        name = "ActivationType.findByTypeName",
        query = "SELECT o FROM ActivationType o WHERE upper(o.typeName) LIKE :pattern"
)})
@Table(
        name = "ACTIVATIONTYPE",
        uniqueConstraints = {}
)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ActivationTypePO extends EntityObject implements IActivationType {
    private String typeName;

    public ActivationTypePO(long identActivationType) {
        super(identActivationType);
    }

    public ActivationTypePO(long ident, String typeName) {
        this(ident);
        this.typeName = typeName;
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.typeName).build();
    }

    @Id
    @Column(
            name = "IDENT_ACTIVATIONTYPE",
            nullable = false,
            precision = 15
    )
    public long getIdentActivationType() {
        return this.getEntityIdent();
    }

    public void setIdentActivationType(long identActivationType) {
        this.setEntityIdent(identActivationType);
    }

    @Column(
            name = "TYPENAME",
            unique = true,
            nullable = false,
            length = 40
    )
    public String getTypeName() {
        return this.typeName;
    }

    @Transient
    public boolean isDeactivated() {
        return this.getIdentActivationType() == 2L;
    }

    @Transient
    public boolean isActive() {
        return this.getIdentActivationType() == 1L;
    }

    @Transient
    public boolean isInActive() {
        return this.getIdentActivationType() == 5L;
    }

    @Transient
    public boolean isSuspended() {
        return this.getIdentActivationType() == 4L;
    }

    @Generated
    public static ActivationTypePOBuilder builder() {
        return new ActivationTypePOBuilder();
    }

    @Generated
    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    @Generated
    public ActivationTypePO() {
    }

    @Generated
    public static class ActivationTypePOBuilder {
        @Generated
        private long ident;
        @Generated
        private String typeName;

        @Generated
        ActivationTypePOBuilder() {
        }

        @Generated
        public ActivationTypePOBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public ActivationTypePOBuilder typeName(String typeName) {
            this.typeName = typeName;
            return this;
        }

        @Generated
        public ActivationTypePO build() {
            return new ActivationTypePO(this.ident, this.typeName);
        }

        @Generated
        public String toString() {
            return "ActivationTypePO.ActivationTypePOBuilder(ident=" + this.ident + ", typeName=" + this.typeName + ")";
        }
    }
}
