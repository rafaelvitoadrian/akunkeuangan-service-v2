package com.vito.akunkeuangan.model;


import com.vito.akunkeuangan.model.util.assembler.IPropertyTypeMapper;
import com.vito.akunkeuangan.model.util.assembler.IPropertyTypeMapperProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;

@Component
public class PropertyTypeMapperProvider implements IPropertyTypeMapperProvider {
    private final Map<String, IPropertyTypeMapper<?, ?>> mappers = new ConcurrentHashMap();
    private final IPropertyTypeMapper<Object, Object> identityMapper = new IdentityMapper();

    public PropertyTypeMapperProvider() {
    }

    @Autowired
    void init(List<IPropertyTypeMapper<?, ?>> propertyTypeMappers) {
        this.mappers.put(key(Long.TYPE, Long.class), this.identityMapper);
        this.mappers.put(key(Integer.TYPE, Integer.class), this.identityMapper);
        this.mappers.put(key(Double.TYPE, Double.class), this.identityMapper);

        for (IPropertyTypeMapper<?, ?> mapper : propertyTypeMappers) {
            this.mappers.put(key(mapper.getSourceClass(), mapper.getDestinationClass()), mapper);
        }
    }

    public IPropertyTypeMapper<?, ?> getInstance(Class sourceClass, Class destinationClass) {
        return (IPropertyTypeMapper)this.mappers.get(key(sourceClass, destinationClass));
    }

    private static String key(Class sourceClass, Class destinationClass) {
        String var10000 = sourceClass.getName();
        return var10000 + destinationClass.getName();
    }

    private static final class IdentityMapper implements IPropertyTypeMapper<Object, Object> {
        private IdentityMapper() {
        }

        public Object convert(Object sourcedata) {
            return sourcedata;
        }

        public Class<Object> getSourceClass() {
            return Object.class;
        }

        public Class<Object> getDestinationClass() {
            return Object.class;
        }
    }
}

