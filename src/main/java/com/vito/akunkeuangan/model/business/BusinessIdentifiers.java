package com.vito.akunkeuangan.model.business;

import java.lang.reflect.AnnotatedElement;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.vito.akunkeuangan.util.AnnotationUtil;
import com.vito.akunkeuangan.util.ObjectHelper;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BusinessIdentifiers {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(BusinessIdentifiers.class);

    public static final String COLLECTION_VALUE_SEPARATOR = ",";

    public static String valueOf(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return Factory.of(ObjectHelper.resolveHibernateProxy(obj)).createIdentifier();
        } catch (Exception e) {
            log.warn("Failed to get business identifier", e);
            return null;
        }
    }

    public static class Factory {

        private final Object bean;

        private final List<AnnotatedElement> businessIdentifiers;

        @Generated
        private Factory(Object bean, List<AnnotatedElement> businessIdentifiers) {
            this.bean = bean;
            this.businessIdentifiers = businessIdentifiers;
        }

        public static Factory of(Object bean) {
            return new Factory(bean, AnnotationUtil.extractAnnotatedMembersIn(bean, BusinessIdentifier.class));
        }

        public String createIdentifier() {
            if (this.businessIdentifiers.isEmpty()) {
                return (this.bean == null) ? null : this.bean.toString();
            }
            if (this.businessIdentifiers.size() == 1) {
                return resolveIdentifierValue(this.businessIdentifiers.get(0));
            }
            return this.businessIdentifiers.stream().map(this::resolveIdentifier).collect(Collectors.joining());
        }

        private String resolveIdentifier(AnnotatedElement member) {
            String name = ((BusinessIdentifier) member.<BusinessIdentifier>getAnnotation(BusinessIdentifier.class)).value();
            String value = resolveIdentifierValue(member);
            return BusinessIdentifiers.IdentifierFormatter.format(name, value);
        }

        private String resolveIdentifierValue(AnnotatedElement member) {
            Object value = AnnotationUtil.evaluateValue(this.bean, member);
            if (ObjectHelper.isCollectionType(value)) {
                Collection<Object> values = ObjectHelper.transformToCollection(value);
                return values.stream().map(v -> of(v).createIdentifier()).collect(Collectors.joining(","));
            }
            return of(value).createIdentifier();
        }
    }

    public static class IdentifierFormatter {

        static final String START_IDENTIFIER_BEAN = "[";

        static final String STOP_IDENTIFIER_BEAN = "] ";

        public static String format(String name, String value) {
            return name + "["
                    + value
                    + "] ";
        }
    }
}

