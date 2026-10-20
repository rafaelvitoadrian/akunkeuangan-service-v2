package com.vito.akunkeuangan.model.util.assembler;

public interface IPropertyTypeMapper<S, T> {
    T convert(S var1);

    Class<S> getSourceClass();

    Class<T> getDestinationClass();
}
