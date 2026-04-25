package com.vito.akunkeuangan.jpa;

import java.util.List;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

public interface IDynamicPersisterActions {
    <I> I findByStringId(String var1, Class<I> var2);

    <I> I findByPrimaryKey(long var1, Class<I> var3);

    <I> I findByPrimaryKey(Class<I> var1, long var2);

    <I> I[] findAllAsArrayOrderBy(Class<I> var1, String var2);

    <I> I findById(Class<I> var1, long var2);

    <I> I[] findAllAsArray(Class<I> var1);

    <I> List<I> findAll(Class<I> var1);

    <I> I create(I var1);

    <I> I update(I var1);

    <I> void remove(I var1);

    Query createNamedQuery(String var1);

    <I> TypedQuery<I> createNamedQuery(String var1, Class var2);

    <I> TypedQuery<I> createDynamicQuery(String var1, Class<I> var2);

    <I> I findSingleResult(Query var1, Class<I> var2);

    <I> I findSingleResult(TypedQuery<I> var1);

    <I> I findSingle(Query var1);

    <I> I[] findByNamedQuery(Query var1, Class<I> var2);

    <I> List<I> findListByNamedQuery(Query var1, Class<I> var2);

    <I> I findReference(Class<I> var1, long var2);

    <I> I getReference(Class<I> var1, long var2);
}
