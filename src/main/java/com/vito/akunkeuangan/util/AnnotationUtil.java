package com.vito.akunkeuangan.util;;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.beans.BeanInfo;
import java.beans.PropertyDescriptor;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class AnnotationUtil {
//    public static <T extends Annotation> T mandatoryMethodOrClassAnnotation(@NotNull InvocationContext ctx, Class<T> annotationClass) {
//        T anot = methodAnnotation(ctx, annotationClass);
//        if (anot != null)
//            return anot;
//        anot = classAnnotation(ctx, annotationClass);
//        if (anot == null)
//            throw new IllegalStateException("Missing annotation of type[" + annotationClass.getName() + "] for method[" + ctx.getMethod().getName() + "] in class[" + ctx.getMethod().getDeclaringClass().getName() + "]");
//        return anot;
//    }

//    public static <T extends Annotation> T mandatoryMethodAnnotation(@NotNull InvocationContext ctx, @NotNull Class<T> annotationClass) {
//        return (T)Optional.ofNullable(methodAnnotation(ctx, annotationClass))
//                .orElseThrow(() -> new IllegalStateException("Missing annotation of type[" + annotationClass.getName() + "] for method[" + ctx.getMethod().getName() + "] in class[" + ctx.getMethod().getDeclaringClass().getName() + "]"));
//    }
//
//    public static <T extends Annotation> T methodAnnotation(@NotNull InvocationContext ctx, @NotNull Class<T> annotationClass) {
//        return ctx.getMethod().getAnnotation(annotationClass);
//    }
//
//    public static <T extends Annotation> T classAnnotation(@NotNull
//                                                           InvocationContext ctx, @NotNull
//                                                           Class<T> annotationClass) {
//        return ctx.getMethod().getDeclaringClass().getAnnotation(annotationClass);
//    }

    public static List<Method> extractAnnotatedReadMethodsIn(Object obj, Class<? extends Annotation> annotationClass) {
        if (obj == null)
            return Collections.emptyList();
        BeanInfo beanInfo = ObjectHelper.getBeanInfo(obj);
        return (List<Method>)Stream.<PropertyDescriptor>of(beanInfo.getPropertyDescriptors())
                .filter(p -> (p.getReadMethod() != null))
                .map(p -> p.getReadMethod())
                .filter(m -> m.isAnnotationPresent(annotationClass))
                .collect(Collectors.toList());
    }

    public static Set<Field> extractAnnotatedFieldsIn(Object obj, Class<? extends Annotation> annotationClass) {
        if (obj == null)
            return Collections.emptySet();
        return extractAnnotatedFieldsFrom(obj.getClass(), annotationClass);
    }

    public static List<AnnotatedElement> extractAnnotatedMembersIn(Object obj, Class<? extends Annotation> annotationClass) {
        List<AnnotatedElement> members = Lists.newArrayList();
        members.addAll(extractAnnotatedReadMethodsIn(obj, annotationClass));
        members.addAll(extractAnnotatedFieldsIn(obj, annotationClass));
        return members;
    }

    public static Set<Field> extractAnnotatedFieldsFrom(Class<?> clazz, Class<? extends Annotation> annotationClass) {
        Set<Field> set = Sets.newHashSet();
        for (Class<?> c = clazz; c != null; c = c.getSuperclass()) {
            Stream.<Field>of(c.getDeclaredFields())
                    .filter(f -> f.isAnnotationPresent(annotationClass))
                    .forEach(f -> {
                        f.setAccessible(true);
                        set.add(f);
                    });
        }
        return set;
    }

    public static List<Object> extractObjectsWithClassAnnotationFrom(Object obj, Class<? extends Annotation> annotationClass) {
        if (obj == null)
            return Collections.emptyList();
        List<Object> businessEntities = Lists.newArrayList();
        if (ObjectHelper.isCollectionType(obj)) {
            Collection<Object> collection = ObjectHelper.transformToCollection(obj);
            for (Object o : collection)
                businessEntities.addAll(extractObjectsWithClassAnnotationFrom(o, annotationClass));
        } else if (obj.getClass().isAnnotationPresent(annotationClass)) {
            businessEntities.add(obj);
        }
        return businessEntities;
    }

    public static Object evaluateValue(Object bean, AnnotatedElement member) {
        if (member instanceof Method)
            return ObjectHelper.evaluateMethod(bean, (Method)member);
        return ObjectHelper.evaluateField(bean, (Field)member);
    }

//    public static <T, A> List<Pair<T, A>> getAnnotatedArguments(InvocationContext invocationContext, Annotation annotation) {
//        return getAnnotatedArguments(invocationContext.getMethod(), invocationContext.getParameters(), annotation);
//    }

    public static <T, A> List<Pair<T, A>> getAnnotatedArguments(Method method, Object[] arguments, Annotation annotation) {
        Parameter[] parameters = method.getParameters();
        List<Pair<T, A>> argumentAnnotationMap = new ArrayList<>();
        for (int i = 0; i < parameters.length; i++) {
            Parameter parameter = parameters[i];
            if (parameter.isAnnotationPresent(annotation.annotationType())) {
                Object annotationInstance = parameter.getAnnotation(annotation.annotationType());
                argumentAnnotationMap.add(new ImmutablePair(arguments[i], annotationInstance));
            }
        }
        return argumentAnnotationMap;
    }
}

