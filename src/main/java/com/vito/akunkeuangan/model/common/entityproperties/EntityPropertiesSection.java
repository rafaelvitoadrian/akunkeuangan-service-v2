package com.vito.akunkeuangan.model.common.entityproperties;


import com.google.common.base.Strings;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.xml.bind.annotation.XmlType;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

@XmlType(
        name = "EntityPropertiesSection",
        namespace = "http://common.model.webservices.xcsd.nasdaq.com"
)
public class EntityPropertiesSection implements Serializable {
    private String name;
    private List<EntityProperty> propertyList = new ArrayList();

    public EntityPropertiesSection(String name) {
        this.name = name;
    }

    public EntityPropertiesSection add(EntityProperty p) {
        if (p != null) {
            this.propertyList.add(p);
        }

        return this;
    }

    public EntityPropertiesSection add(Collection<EntityProperty> props) {
        if (props != null) {
            this.propertyList.addAll(props);
        }

        return this;
    }

    public EntityPropertiesSection add(String key, String val, boolean include) {
        if (include && !StringUtils.isBlank(val)) {
            EntityProperty p;
            if (val.length() > 80) {
                p = (new EntityProperty(key)).addLine(val);
                this.propertyList.add(p);
            } else {
                p = new EntityProperty(key, val);
                this.propertyList.add(p);
            }

            return this;
        } else {
            return this;
        }
    }

    public EntityPropertiesSection addEnum(String key, String val) {
        return this.add(key, FormatUtil.formatEnum(val));
    }

    public EntityPropertiesSection addEnumList(String key, List<String> val) {
        return this.addEnumList(key, val, true);
    }

    public EntityPropertiesSection addEnumList(String key, List<String> val, boolean include) {
        return this.add(key, FormatUtil.formatEnum((String)val.stream().collect(Collectors.joining("\r\nenum://"))), include);
    }

    public EntityPropertiesSection add(String key, String val) {
        return this.add(key, val, true);
    }

    public EntityPropertiesSection addDate(String key, LocalDate localDate, boolean include) {
        return this.addLocalDate(key, localDate, include);
    }

    public EntityPropertiesSection addLocalDate(String key, LocalDate val) {
        return this.add(key, FormatUtil.formatDate(() -> {
            return val;
        }), true);
    }

    public EntityPropertiesSection addLocalDate(String key, LocalDate val, boolean include) {
        return this.add(key, FormatUtil.formatDate(() -> {
            return val;
        }), include);
    }

    public EntityPropertiesSection addLocalDateTime(String key, LocalDateTime val) {
        return this.add(key, FormatUtil.formatDateTime(() -> {
            return val;
        }), true);
    }

    public EntityPropertiesSection addLocalDateTime(String key, LocalDateTime val, boolean include) {
        return this.add(key, FormatUtil.formatDateTime(() -> {
            return val;
        }), include);
    }

    public EntityPropertiesSection addLocalTime(String key, LocalDateTime val) {
        return this.add(key, FormatUtil.formatTime(() -> {
            return val;
        }), true);
    }

    public EntityPropertiesSection add(String key, Boolean b) {
        return b == null ? this : this.add(key, FormatUtil.formatBoolean(() -> {
            return b;
        }));
    }

    public EntityPropertiesSection add(String key, Boolean b, boolean include) {
        return include ? this.add(key, b) : this;
    }

    public EntityPropertiesSection add(String key, BigDecimal d) {
        return this.add(key, FormatUtil.formatBigDecimal(() -> {
            return d;
        }));
    }

    public EntityPropertiesSection add(String key, Integer b) {
        return this.add(key, b != null ? b.toString() : null);
    }

    public EntityPropertiesSection add(String key, Long l) {
        return this.add(key, l != null ? l.toString() : null);
    }

    public EntityPropertiesSection add(String key, LocalDate localDate, boolean include) {
        return this.addDate(key, localDate, include);
    }

    public boolean isEmpty() {
        return this.propertyList.isEmpty();
    }

    public String toPropertyValueString() {
        StringBuilder str = new StringBuilder();
        this.propertyList.forEach((x) -> {
            str.append(Strings.isNullOrEmpty(x.key) ? x.val : x.key + ": " + x.val).append("\r\n");
        });
        return str.toString().trim();
    }

    public boolean remove(String key) {
        return this.propertyList.removeIf((entityProperty) -> {
            return Objects.equals(key, entityProperty.getKey());
        });
    }

    @Generated
    public EntityPropertiesSection() {
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setPropertyList(List<EntityProperty> propertyList) {
        this.propertyList = propertyList;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public List<EntityProperty> getPropertyList() {
        return this.propertyList;
    }
}

