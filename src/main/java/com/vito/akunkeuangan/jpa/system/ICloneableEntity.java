package com.vito.akunkeuangan.jpa.system;

@FunctionalInterface
public interface ICloneableEntity<T> {
    T cloneEntity();
}
