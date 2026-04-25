package com.vito.akunkeuangan.service;

import java.lang.reflect.Field;
import java.util.Objects;
import java.util.Set;

public class AbstractService {
    protected  <T> void compareAndApply(
            T oldObj,
            T newObj,
            Set<String> immutableFields
    ) {

        if (!oldObj.getClass().equals(newObj.getClass())) {
            throw new RuntimeException("Object type tidak sama");
        }

        Field[] fields = oldObj.getClass().getDeclaredFields();

        for (Field field : fields) {
            field.setAccessible(true);
            String fieldName = field.getName();

            try {
                Object oldValue = field.get(oldObj);
                Object newValue = field.get(newObj);

                // ==============================
                // FIELD IMMUTABLE
                // ==============================
                if (immutableFields.contains(fieldName)) {

                    // Paksa newObj ikut nilai lama
                    field.set(newObj, oldValue);

                    continue;
                }

                // ==============================
                // FIELD BOLEH DIUBAH
                // ==============================
                if (!Objects.equals(oldValue, newValue)) {

//                    System.out.println(fieldName +
//                            " berubah dari " + oldValue +
//                            " -> " + newValue);

                    // Apply ke old entity (managed JPA)
                    field.set(oldObj, newValue);
                }

            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
