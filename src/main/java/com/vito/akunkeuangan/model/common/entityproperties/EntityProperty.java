package com.vito.akunkeuangan.model.common.entityproperties;

import java.util.Objects;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import lombok.Generated;

@XmlType(
        name = "EntityProperty",
        namespace = "http://common.model.webservices.xcsd.nasdaq.com"
)
@XmlAccessorType(XmlAccessType.PROPERTY)
public class EntityProperty {
    String key;
    String val;

    public EntityProperty(String key) {
        this.key = key;
    }

    public EntityProperty addLine(String value) {
        if (value == null) {
            return this;
        } else {
            StringBuilder formattedValue = new StringBuilder();

            String origValue;
            for(origValue = value; origValue.length() > 80 && !origValue.contains("\n"); origValue = origValue.substring(80, origValue.length())) {
                formattedValue.append(origValue.substring(0, 80)).append("\r\n");
            }

            formattedValue.append(origValue);
            if (this.val == null) {
                this.val = formattedValue.toString();
            } else {
                String var10001 = this.val;
                this.val = var10001 + "\r\n" + formattedValue.toString();
            }

            return this;
        }
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (!(o instanceof EntityProperty)) {
            return false;
        } else {
            EntityProperty that = (EntityProperty)o;
            return Objects.equals(this.getKey(), that.getKey()) && Objects.equals(this.getVal(), that.getVal());
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.getKey(), this.getVal()});
    }

    @Generated
    public static EntityPropertyBuilder builder() {
        return new EntityPropertyBuilder();
    }

    @Generated
    public EntityProperty(String key, String val) {
        this.key = key;
        this.val = val;
    }

    @Generated
    public EntityProperty() {
    }

    @Generated
    public String getKey() {
        return this.key;
    }

    @Generated
    public String getVal() {
        return this.val;
    }

    @Generated
    public void setKey(String key) {
        this.key = key;
    }

    @Generated
    public void setVal(String val) {
        this.val = val;
    }

    @Generated
    public static class EntityPropertyBuilder {
        @Generated
        private String key;
        @Generated
        private String val;

        @Generated
        EntityPropertyBuilder() {
        }

        @Generated
        public EntityPropertyBuilder key(String key) {
            this.key = key;
            return this;
        }

        @Generated
        public EntityPropertyBuilder val(String val) {
            this.val = val;
            return this;
        }

        @Generated
        public EntityProperty build() {
            return new EntityProperty(this.key, this.val);
        }

        @Generated
        public String toString() {
            return "EntityProperty.EntityPropertyBuilder(key=" + this.key + ", val=" + this.val + ")";
        }
    }
}

