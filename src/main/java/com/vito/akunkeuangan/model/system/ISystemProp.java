package com.vito.akunkeuangan.model.system;

public interface ISystemProp {
    long getIdentSystemProp();

    String getPropName();

    String getPropValue();

    boolean hasValue(String var1);

    boolean hasName(String var1);
}
