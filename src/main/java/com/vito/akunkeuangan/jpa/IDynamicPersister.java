package com.vito.akunkeuangan.jpa;

import java.time.LocalDateTime;

public interface IDynamicPersister extends IEntityQueries, IDynamicPersisterActions {
    <T> long countUpdatedEntities(Class<T> var1, LocalDateTime var2);
}