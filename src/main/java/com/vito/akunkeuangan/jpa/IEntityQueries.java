package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.jpa.system.EntityObject;

import java.util.Optional;

public interface IEntityQueries {
    boolean isValidFor(Class<? extends EntityObject> var1);

    boolean isAttached(Object var1);

    boolean isEntity(Object var1);

    Optional<IDynamicPersister> getPersister();
}
