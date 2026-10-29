package com.vito.akunkeuangan.model.util.assembler;

import com.google.common.collect.Sets;
import com.vito.akunkeuangan.jpa.system.ILifecycleEntity;
import lombok.Generated;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

public class JavaTypes {
    private static Set<Class> types;

    public static boolean isJavaType(Class clazz) {
        return types.contains(clazz) || java.sql.Timestamp.class.equals(clazz);
    }

    @Generated
    private JavaTypes() {
    }

    static {
        types = Sets.newHashSet(new Class[]{Long.class, Integer.class, Short.class, Double.class, Float.class, BigDecimal.class, String.class, Long.TYPE, Integer.TYPE, Double.TYPE, Short.TYPE, Boolean.class, Boolean.TYPE, ILifecycleEntity.class, LocalDateTime.class, LocalDate.class});
    }
}
