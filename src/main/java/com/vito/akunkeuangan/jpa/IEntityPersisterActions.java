package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.jpa.system.EntityObject;

import java.util.Collection;
import java.util.List;

public interface IEntityPersisterActions<E extends EntityObject> {
    E findByObjectId(Object var1);

    E findByPrimaryKeyPure(long var1);

    E findByPrimaryKey(long var1);

    E findById(long var1);

    E[] findAllAsArrayOrderBy(String var1);

    List<E> findAllOrderBy(String var1);

    E[] findAllAsArray();

    List<E> findAll();

    E create(E var1);

    Collection<E> create(Collection<E> var1);

    E update(E var1);

    Collection<E> update(Collection<E> var1);

    void remove(E var1);
}
