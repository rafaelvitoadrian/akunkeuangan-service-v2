package com.vito.akunkeuangan.model.resolvers;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import com.vito.akunkeuangan.common.util.execption.AkunException;
import com.vito.akunkeuangan.jpa.JpaEntity;
import com.vito.akunkeuangan.jpa.JpaEntityResolver;
import com.vito.akunkeuangan.model.util.assembler.*;
import com.vito.akunkeuangan.util.ObjectHelper;
import lombok.Generated;
import org.apache.commons.lang3.ClassUtils;
import org.hibernate.proxy.HibernateProxy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BeanAssembler implements IBeanAssembler {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(BeanAssembler.class);
    private int relationResolveLevel;
    private IBeanAssemblerModelMapping modelMapping;
    private IPropertyTypeMapperProvider typeMapperProvider;
    private JpaEntityResolver jpaEntityResolver;

    public BeanAssembler(int relationResolveLevel, IPropertyTypeMapperProvider typeMapperProvider, IBeanAssemblerModelMapping modelMapping) {
        this.relationResolveLevel = relationResolveLevel;
        this.typeMapperProvider = typeMapperProvider;
        this.modelMapping = modelMapping;
    }

    public BeanAssembler(int relationResolveLevel, IPropertyTypeMapperProvider typeMapperProvider, IBeanAssemblerModelMapping modelMapping, JpaEntityResolver jpaEntityResolver) {
        this.relationResolveLevel = relationResolveLevel;
        this.typeMapperProvider = typeMapperProvider;
        this.modelMapping = modelMapping;
        this.jpaEntityResolver = jpaEntityResolver;
    }

    public Object[] assemble(Object[] srcObjects) {
        return this.assemble((Object[])srcObjects, 0, false);
    }

    public Object[] assemble(Object[] srcObjects, int currentRelationResolveLevel) {
        return this.assemble(srcObjects, currentRelationResolveLevel, false);
    }

    private Object[] assemble(Object[] srcObjects, int currentRelationResolveLevel, boolean attachDetachedEntities) {
        Mapping mapping = this.getMapping(srcObjects);
        if (mapping == null) {
            Class var10002 = srcObjects.getClass().getComponentType();
            throw new AkunException("Unable to assemble persistence objects of type '" + var10002 + "'. No target " +
                    "class found in model map type '" + this.modelMapping.getClass().getName() + "'.");
        } else {
            Object[] destOjects = (Object[])Array.newInstance(mapping.getDestClass(), srcObjects.length);

            for(int i = 0; i < srcObjects.length; ++i) {
                destOjects[i] = this.assemble(srcObjects[i], currentRelationResolveLevel, attachDetachedEntities);
            }

            return destOjects;
        }
    }

    public Object assembleAttachingDetachedEntities(Object srcObject, int currentRelationResolveLevel) {
        return this.assemble(srcObject, currentRelationResolveLevel, true);
    }

    private Mapping getMapping(Object sourceObject) {
        if (sourceObject == null) {
            return null;
        } else {
            Class actualClass = Utils.findActualClass(sourceObject.getClass());
            if (HibernateProxy.class.isAssignableFrom(actualClass)) {
                HibernateProxy proxy = (HibernateProxy)sourceObject;
                actualClass = proxy.getHibernateLazyInitializer().getImplementation().getClass();
            }

            return this.modelMapping.getMapping(actualClass.getName());
        }
    }

    public Object assemble(Object srcObject) {
        return this.assemble((Object)srcObject, 0);
    }

    public Object assemble(Object srcObject, int currentRelationResolveLevel) {
        return this.assemble(srcObject, currentRelationResolveLevel, false);
    }

    private Object assemble(Object srcObject, int currentRelationResolveLevel, boolean attachDetachedEntities) {
        if (srcObject == null) {
            return null;
        } else {
            Mapping mapping = this.getMapping(srcObject);
            if (mapping == null) {
                if (srcObject.getClass().isAnnotationPresent(IgnoreAssemblingToModel.class)) {
                    return null;
                } else {
                    Class var10002 = srcObject.getClass();
                    throw new AkunException("Unable to assemble persistence objects of type '" + var10002 + "'. No target class found in model map type '" + this.modelMapping.getClass().getName() + "'.");
                }
            } else {
                Object unwrappedObject = ObjectHelper.resolveHibernateProxy(srcObject);
                return this.assemble(unwrappedObject, mapping, currentRelationResolveLevel, attachDetachedEntities);
            }
        }
    }

    private Object assemble(Object srcObject, Mapping mapping, int currentRelationResolveLevel, boolean attachDetachedEntities) {
        Object destObject = ObjectHelper.instantiate(mapping.getDestClass());
        if (this.shouldAttachDetachedEntities(attachDetachedEntities, srcObject)) {
            this.jpaEntityResolver.withDynamicPersisterForEntity((JpaEntity)srcObject, (persister) -> {
                JpaEntity attachedSrcObject = (JpaEntity) JpaEntityResolver.attachWithPersister((JpaEntity)srcObject, persister);
                this.performMapping(attachedSrcObject, destObject, mapping, currentRelationResolveLevel, true);
            });
        } else {
            this.performMapping(srcObject, destObject, mapping, currentRelationResolveLevel, attachDetachedEntities);
        }

        return destObject;
    }

    private void performMapping(Object srcObject, Object destObject, Mapping mapping, int currentRelationResolveLevel, boolean attachDetachedEntities) {
        Class[] getterClasses = mapping.getGetterClasses();
        Class[] setterClasses = mapping.getSetterClasses();

        for(int i = 0; i < getterClasses.length; ++i) {
            Method setter = mapping.getSetters()[i];
            Method getter = mapping.getGetter()[i];
            Class getterClass = getterClasses[i];
            Class setterClass = setterClasses[i];

            try {
                Class<?> actualGetterClass = Utils.findActualClass(getterClass);
                if (!JavaTypes.isJavaType(actualGetterClass) && !Enum.class.isAssignableFrom(actualGetterClass)) {
                    this.assembleNonJavaType(currentRelationResolveLevel, srcObject, destObject, setter, getter, getterClass, attachDetachedEntities);
                } else {
                    this.assembleJavaType(srcObject, destObject, setter, getter, getterClass, setterClass);
                }
            } catch (Exception var14) {
                Logger var10000 = log;
                String var10001 = srcObject.getClass().getName();
                var10000.error("Failing to convert " + var10001 + " to " + mapping.getDestClass().getName());
                log.error("Failing on index: " + i);
                log.error("Getter: " + getter.getName());
                log.error("Setter: " + setter.getName());
                throw new AkunException(var14);
            }
        }

    }

    private boolean shouldAttachDetachedEntities(boolean attachDetachedEntities, Object srcObject) {
        return attachDetachedEntities && this.jpaEntityResolver != null && srcObject instanceof JpaEntity;
    }

    private void assembleNonJavaType(int currentRelationResolveLevel, Object srcObject, Object destObject, Method setter, Method getter, Class getterClass, boolean attachDetachedEntities) throws IllegalAccessException, InvocationTargetException {
        if (currentRelationResolveLevel < this.relationResolveLevel) {
            Object object = getterClass.cast(getter.invoke(srcObject));
            if (getterClass.isArray() && object != null) {
                if (object instanceof byte[]) {
                    setter.invoke(destObject, object);
                } else {
                    setter.invoke(destObject, (Object)this.assemble((Object[])object, currentRelationResolveLevel + 1, attachDetachedEntities));
                }
            } else {
                setter.invoke(destObject, this.assemble(object, currentRelationResolveLevel + 1, attachDetachedEntities));
            }

        }
    }

    private void assembleJavaType(Object srcObject, Object destObject, Method setter, Method getter, Class getterClass, Class setterClass) throws InvocationTargetException, IllegalAccessException {
        Class<?> actualSetterClass = Utils.findActualClass(setterClass);
        Object data = getter.invoke(srcObject);
        if (data != null) {
            Class<?> actualGetterClass = Utils.findActualClass(getterClass);
            if (actualSetterClass.isAssignableFrom(actualGetterClass)) {
                setter.invoke(destObject, data);
            } else if (this.isPrimitiveMatch(actualSetterClass, actualGetterClass)) {
                setter.invoke(destObject, data);
            } else if (actualSetterClass.isEnum() && (actualGetterClass.isEnum() || Enum.class.equals(actualGetterClass))) {
                setter.invoke(destObject, data);
            } else if (this.typeMapperProvider != null) {
                IPropertyTypeMapper mapper = this.typeMapperProvider.getInstance(actualGetterClass, actualSetterClass);
                if (mapper == null) {
                    log.debug("The source object '" + actualGetterClass + " ' and the destionation object '" + actualSetterClass + "' has match on the property but is different in type; '" + actualGetterClass + "' and '" + actualSetterClass + "' and no type transformer is found");
                    return;
                }

                if (!setterClass.isArray()) {
                    setter.invoke(destObject, mapper.convert(data));
                    return;
                }

                Object[] objects = (Object[])data;
                Object[] converted = (Object[])Array.newInstance(actualSetterClass, objects.length);

                for(int j = 0; j < objects.length; ++j) {
                    converted[j] = mapper.convert(objects[j]);
                }

                setter.invoke(destObject, (Object)converted);
            }

        }
    }

    private boolean isPrimitiveMatch(Class getDataClass, Class setDataClass) {
        return ClassUtils.isPrimitiveOrWrapper(getDataClass) && ClassUtils.isPrimitiveOrWrapper(setDataClass) && ClassUtils.isAssignable(getDataClass, setDataClass);
    }
}
