package com.vito.akunkeuangan.jpa.system;

import com.vito.akunkeuangan.model.business.BusinessEntity;
import com.vito.akunkeuangan.model.business.BusinessIdentifier;
import com.vito.akunkeuangan.model.business.BusinessProperty;
import com.vito.akunkeuangan.model.system.ISystemProp;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.beans.Transient;
@BusinessEntity("SystemProperty")
@Entity(
        name = "SystemProp"
)
@NamedQueries({@NamedQuery(
        name = "SystemProp.findByPropName",
        query = "SELECT o FROM SystemProp o WHERE o.propName = :propName"
), @NamedQuery(
        name = "SystemProp.findAll",
        query = "SELECT o FROM SystemProp o"
)})
@Table(
        name = "SYSTEMPROP",
        uniqueConstraints = {@UniqueConstraint(
                columnNames = {"PROPNAME"}
        )}
)
public class SystemPropPO extends EntityObject implements ISystemProp {
    @BusinessIdentifier
    @BusinessProperty("Name")
    private String propName;
    @BusinessProperty("Value")
    private String propValue;
    @BusinessProperty
    private boolean readOnly;

    private SystemPropPO(long ident, String name, String value, boolean readOnly) {
        super(ident);
        this.propName = name;
        this.propValue = value;
        this.readOnly = readOnly;
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.propName).withObject(this.propValue).build();
    }

    @Id
    @Column(
            name = "IDENT_SYSTEMPROP",
            nullable = false,
            precision = 15
    )
    public long getIdentSystemProp() {
        return this.getEntityIdent();
    }

    public void setIdentSystemProp(long identSystemProp) {
        this.setEntityIdent(identSystemProp);
    }

    @Column(
            name = "PROPNAME",
            nullable = false
    )
    public String getPropName() {
        return this.propName;
    }

    @Column(
            name = "PROPVALUE",
            nullable = false
    )
    public String getPropValue() {
        return this.propValue;
    }

    @Type(
            type = "org.hibernate.type.NumericBooleanType"
    )
    @Column(
            name = "READONLY",
            nullable = false,
            precision = 1
    )
    public boolean isReadOnly() {
        return this.readOnly;
    }

    @Transient
    public boolean hasValue(String value) {
        return this.getPropValue() != null && this.getPropValue().equalsIgnoreCase(value);
    }

    @Transient
    public boolean hasName(String name) {
        return this.getPropName() != null && this.getPropName().equalsIgnoreCase(name);
    }

    @Generated
    public static SystemPropPOBuilder builder() {
        return new SystemPropPOBuilder();
    }

    @Generated
    public SystemPropPO() {
    }

    @Generated
    public void setPropName(String propName) {
        this.propName = propName;
    }

    @Generated
    public void setPropValue(String propValue) {
        this.propValue = propValue;
    }

    @Generated
    public void setReadOnly(boolean readOnly) {
        this.readOnly = readOnly;
    }

    @Generated
    public static class SystemPropPOBuilder {
        @Generated
        private long ident;
        @Generated
        private String name;
        @Generated
        private String value;
        @Generated
        private boolean readOnly;

        @Generated
        SystemPropPOBuilder() {
        }

        @Generated
        public SystemPropPOBuilder ident(long ident) {
            this.ident = ident;
            return this;
        }

        @Generated
        public SystemPropPOBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public SystemPropPOBuilder value(String value) {
            this.value = value;
            return this;
        }

        @Generated
        public SystemPropPOBuilder readOnly(boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }

        @Generated
        public SystemPropPO build() {
            return new SystemPropPO(this.ident, this.name, this.value, this.readOnly);
        }

        @Generated
        public String toString() {
            return "SystemPropPO.SystemPropPOBuilder(ident=" + this.ident + ", name=" + this.name + ", value=" + this.value + ", readOnly=" + this.readOnly + ")";
        }
    }
}
