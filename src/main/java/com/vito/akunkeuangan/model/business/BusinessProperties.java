package com.vito.akunkeuangan.model.business;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.annotation.PostConstruct;
import javax.inject.Inject;

import com.vito.akunkeuangan.util.AnnotationUtil;
import com.vito.akunkeuangan.util.ObjectHelper;
import com.vito.akunkeuangan.util.StreamUtils;
import lombok.Generated;
import oracle.jdbc.proxy.annotation.Post;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BusinessProperties {

    private List<ValueFormatter> valueFormatters;
    @Autowired
    private List<ValueFormatter> valueFormatterss;
@PostConstruct
    void initValueFormatters() {
        this.valueFormatters = (List) StreamUtils.streamOf(valueFormatterss).collect(Collectors.toList());
    }

    public boolean haveProperties(@NotNull Object obj) {
        return BusinessProperties.ObjectInfo.of(obj).haveBusinessProperties();
    }

    public Map<String, Object> mapOf(@NotNull Object obj) {
        ObjectInfo objectInfo = BusinessProperties.ObjectInfo.of(obj);
        if (!objectInfo.haveBusinessProperties()) {
            throw new IllegalArgumentException("Object do not have any BusinessProperties: " + obj.getClass());
        } else {
            return this.mapOf(objectInfo);
        }
    }

    private Map<String, Object> mapOf(ObjectInfo objectInfo) {
        return (Map) objectInfo.getBusinessProperties().stream().map((p) -> {
            return this.resolveProperty(objectInfo.getBean(), p);
        }).filter((p) -> {
            return p != null && p.getValue() != null;
        }).collect(Collectors.toMap(Property::getName, Property::getValue));
    }

    private Property resolveProperty(Object bean, AnnotatedElement businessProperty) {
        Object propertyBean = AnnotationUtil.evaluateValue(bean, businessProperty);
        return propertyBean == null ? null : BusinessProperties.Property.builder().name(BusinessProperties.PropertyNameResolver.resolve(businessProperty)).value(this.resolveValueOf(propertyBean, businessProperty)).build();
    }

    private boolean isBusinessEntity(Object propertyBean, AnnotatedElement businessProperty) {
        return BusinessEntities.isBusinessEntity(propertyBean) && !((BusinessProperty) businessProperty.getAnnotation(BusinessProperty.class)).businessEntityAsValue();
    }

    private Object resolveValueOf(Object propertyBean, AnnotatedElement businessProperty) {
        if (this.isBusinessEntity(propertyBean, businessProperty)) {
            return BusinessProperties.BusinessEntityFormatter.format(propertyBean);
        } else if (ObjectHelper.isCollectionType(propertyBean)) {
            Collection<Object> propertyCollection = (Collection) ObjectHelper.transformToCollection(propertyBean).stream().map((p) -> {
                return this.resolveValueOf(p, businessProperty);
            }).filter(Objects::nonNull).sorted((p1, p2) -> {
                return p1.toString().compareTo(p2.toString());
            }).collect(Collectors.toList());
            return propertyCollection.isEmpty() ? null : propertyCollection;
        } else {
            ObjectInfo objectInfo = BusinessProperties.ObjectInfo.of(propertyBean);
            if (objectInfo.haveBusinessProperties()) {
                return this.mapOf(objectInfo);
            } else {
                String value = this.stringValueOf(propertyBean);
                return StringUtils.isBlank(value) ? null : value;
            }
        }
    }

    private String stringValueOf(Object value) {
        return (String) this.valueFormatters.stream().filter((f) -> {
            return f.canFormat(value);
        }).findFirst().map((f) -> {
            return f.asString(value);
        }).orElse(value == null ? null : value.toString());
    }

    @Generated
    public BusinessProperties() {
    }

    public static class ObjectInfo {

        private final Object bean;
        private final List<AnnotatedElement> businessProperties;

        public static ObjectInfo of(Object bean) {
            return new ObjectInfo(bean, AnnotationUtil.extractAnnotatedMembersIn(bean, BusinessProperty.class));
        }

        public boolean haveBusinessProperties() {
            return !this.businessProperties.isEmpty();
        }

        @Generated
        private ObjectInfo(Object bean, List<AnnotatedElement> businessProperties) {
            this.bean = bean;
            this.businessProperties = businessProperties;
        }

        @Generated
        public Object getBean() {
            return this.bean;
        }

        @Generated
        public List<AnnotatedElement> getBusinessProperties() {
            return this.businessProperties;
        }
    }

    public static class Property {

        private final String name;
        private final Object value;

        @Generated
        public static PropertyBuilder builder() {
            return new PropertyBuilder();
        }

        @Generated
        private Property(String name, Object value) {
            this.name = name;
            this.value = value;
        }

        @Generated
        public String getName() {
            return this.name;
        }

        @Generated
        public Object getValue() {
            return this.value;
        }

        @Generated
        public static class PropertyBuilder {

            @Generated
            private String name;
            @Generated
            private Object value;

            @Generated
            PropertyBuilder() {
            }

            @Generated
            public PropertyBuilder name(String name) {
                this.name = name;
                return this;
            }

            @Generated
            public PropertyBuilder value(Object value) {
                this.value = value;
                return this;
            }

            @Generated
            public Property build() {
                return new Property(this.name, this.value);
            }

            @Generated
            public String toString() {
                return "BusinessProperties.Property.PropertyBuilder(name=" + this.name + ", value=" + this.value + ")";
            }
        }
    }

    public static class PropertyNameResolver {

        public static String resolve(AnnotatedElement member) {
            BusinessProperty annotation = (BusinessProperty) member.getAnnotation(BusinessProperty.class);
            if (StringUtils.isNotEmpty(annotation.value())) {
                return annotation.value();
            } else {
                return member instanceof Field ? StringUtils.capitalize(((Field) member).getName()) : ObjectHelper.javaBeanFieldNameOf((Method) member);
            }
        }

        @Generated
        private PropertyNameResolver() {
        }
    }

    public static class BusinessEntityFormatter {

        public static final String START_ENTITY_IDENTIFIER = "(";
        public static final String STOP_ENTITY_IDENTIFIER = ")";

        public static String format(Object property) {
            return BusinessEntities.businessEntityName(property) + "(" + BusinessIdentifiers.valueOf(property) + ")";
        }

        @Generated
        private BusinessEntityFormatter() {
        }
    }

    public interface ValueFormatter {

        boolean canFormat(Object var1);

        String asString(Object var1);
    }
}

