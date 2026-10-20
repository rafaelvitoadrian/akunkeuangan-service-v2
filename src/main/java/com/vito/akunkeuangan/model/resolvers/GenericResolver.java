package com.vito.akunkeuangan.model.resolvers;


import com.vito.akunkeuangan.jpa.DynamicPersister;
import com.vito.akunkeuangan.model.Base;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
//import javax.enterprise.context.Dependent;
//import javax.inject.Inject;

@Component
public class GenericResolver {
    @Autowired
    private DynamicPersister persistence;

    public GenericResolver() {
    }

    public <T, I extends Base> T resolve(Class<T> poClass, I model) {
        return model == null ? null : this.persistence.findByPrimaryKey(poClass, model.getIdent());
    }

    public <T> T resolve(Class<T> poClass, long ident) {
        return this.persistence.findByPrimaryKey(poClass, ident);
    }

    public <T> T resolve(Class<T> poClass, String ident) {
        return this.persistence.findByStringId(ident, poClass);
    }

    public <T> T resolveNullable(Class<T> poClass, long ident) {
        return this.persistence.findById(poClass, ident);
    }

    public <T, I extends Base> Set<T> resolve(Class<T> poClass, I[] models) {
        Set<I> modelSet = new HashSet();
        Collections.addAll(modelSet, models);
        return this.resolve(poClass, (Set)modelSet);
    }

    public <T, I extends Base> Set<T> resolve(Class<T> poClass, Set<I> models) {
        return (Set)models.stream().map((model) -> {
            return this.resolve(poClass, model);
        }).filter(Objects::nonNull).collect(Collectors.toSet());
    }

    public <T> T[] resolveAll(Class<T> poClass) {
        return this.persistence.findAllAsArray(poClass);
    }
}

