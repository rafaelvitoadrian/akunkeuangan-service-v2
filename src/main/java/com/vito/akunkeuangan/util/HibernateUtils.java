package com.vito.akunkeuangan.util;

import lombok.Generated;
import org.hibernate.proxy.HibernateProxy;

public class HibernateUtils {
    static HibernateUtils create() {
        return new HibernateUtils();
    }

    public static <T> T unProxy(T entity) {
        return entity instanceof HibernateProxy ? (T) ((HibernateProxy)entity).getHibernateLazyInitializer().getImplementation() : entity;
    }

    public static <T, Y> Y unProxyToClass(T entity, Class<Y> clazz) {
        return (Y) unProxy(entity);
    }

    @Generated
    private HibernateUtils() {
    }
}
