package com.vito.akunkeuangan.model.util.assembler;

import java.lang.reflect.Method;

public class Mapping {
    private Method[] getters = null;
    private Class[] getterClasses = null;
    private Method[] setters = null;
    private Class[] setterClasses = null;
    private Class srcClass;
    private Class destClass;

    public Mapping(Class srcClass, Class destClass, Method[] getters, Method[] setters) {
        this.srcClass = srcClass;
        this.destClass = destClass;
        this.getters = getters;
        this.setters = setters;
        this.getterClasses = new Class[getters.length];
        this.setterClasses = new Class[getters.length];

        for(int i = 0; i < getters.length; ++i) {
            this.getterClasses[i] = getters[i].getReturnType();
            this.setterClasses[i] = setters[i].getParameterTypes()[0];
        }

    }

    public Class getSrcClass() {
        return this.srcClass;
    }

    public Class getDestClass() {
        return this.destClass;
    }

    public Class[] getGetterClasses() {
        return this.getterClasses;
    }

    public Class[] getSetterClasses() {
        return this.setterClasses;
    }

    public Method[] getGetter() {
        return this.getters;
    }

    public Method[] getSetters() {
        return this.setters;
    }
}
