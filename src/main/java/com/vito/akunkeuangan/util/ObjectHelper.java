package com.vito.akunkeuangan.util;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.Generated;
import org.hibernate.proxy.HibernateProxy;
import org.hibernate.proxy.LazyInitializer;

public class ObjectHelper {
    public static boolean isCollectionType(Object obj) {
        return obj != null && (obj instanceof Collection || obj.getClass().isArray());
    }

    public static Collection<Object> transformToCollection(Object obj) {
        if (obj == null) {
            return Collections.emptyList();
        } else if (obj instanceof Collection) {
            return (Collection)obj;
        } else if (!obj.getClass().isArray()) {
            return Collections.singletonList(obj);
        } else {
            Class<?> arrayMemberType = obj.getClass().getComponentType();
            if (!arrayMemberType.isPrimitive()) {
                return (Collection)Arrays.stream((Object[])obj).collect(Collectors.toList());
            } else {
                int length = Array.getLength(obj);
                List<Object> collection = new ArrayList(length);

                for(int i = 0; i < length; ++i) {
                    collection.add(Array.get(obj, i));
                }

                return collection;
            }
        }
    }

    public static Object evaluateMethod(Object instance, Method method) {
        try {
            Object obj = method.invoke(instance);
            return resolveHibernateProxy(obj);
        } catch (InvocationTargetException | IllegalAccessException var3) {
            throw new IllegalStateException("Failed to execute method[" + method.getName() + "] on [" + instance.getClass().getName() + "]", var3);
        }
    }

    public static Object evaluateField(Object instance, Field field) {
        try {
            Object obj = field.get(instance);
            return resolveHibernateProxy(obj);
        } catch (IllegalAccessException var3) {
            throw new IllegalStateException("Failed to get field[" + field.getName() + "] on [" + instance.getClass().getName() + "]", var3);
        }
    }

    public static Object resolveHibernateProxy(Object obj) {
        if (obj instanceof HibernateProxy) {
            HibernateProxy hibernateProxy = (HibernateProxy) obj;
            LazyInitializer lazyInitializer = hibernateProxy.getHibernateLazyInitializer();
            return lazyInitializer.getImplementation();
        } else {
            return obj;
        }
    }
    public static BeanInfo getBeanInfo(Object bean) {
        try {
            return Introspector.getBeanInfo(bean.getClass());
        } catch (IntrospectionException var2) {
            throw new IllegalStateException("Failed to get bean info on " + bean.getClass().getName(), var2);
        }
    }

    public static <C> C extractFirstObjectOfType(Object[] objs, Class<C> clazz) {
        if (objs == null) {
            return null;
        } else {
            Stream var10000 = Stream.of(objs);
            Objects.requireNonNull(clazz);
            var10000 = var10000.filter(clazz::isInstance);
            Objects.requireNonNull(clazz);
            return (C) var10000.map(clazz::cast).findFirst().orElse((Object)null);
        }
    }

    public static <C> C instantiate(Class<? extends C> clazz) {
        if (clazz == null) {
            return null;
        } else {
            try {
                return clazz.newInstance();
            } catch (IllegalAccessException | InstantiationException var2) {
                throw new IllegalStateException("Cannot instantiate: " + clazz, var2);
            }
        }
    }

    public static String javaBeanFieldNameOf(Method readMethod) {
        if (readMethod.getName().startsWith("get")) {
            return readMethod.getName().substring(3);
        } else {
            return readMethod.getName().startsWith("is") ? readMethod.getName().substring(2) : readMethod.getName();
        }
    }

    public static Class classOf(String entityName) {
        try {
            return Class.forName(entityName);
        } catch (ClassNotFoundException var2) {
            throw new IllegalStateException(var2);
        }
    }

    @Generated
    private ObjectHelper() {
    }
}

