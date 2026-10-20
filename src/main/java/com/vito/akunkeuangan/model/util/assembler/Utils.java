package com.vito.akunkeuangan.model.util.assembler;


public class Utils {
    private Utils() {
    }

    public static Class findActualClass(Class clazz) {
        return clazz.isArray() ? clazz.getComponentType() : clazz;
    }
}
