package com.vito.akunkeuangan.jpa;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.jpa.query.Parameter;
import com.vito.akunkeuangan.jpa.query.QueryWithParameters;
import com.vito.akunkeuangan.persistence.commit.TransactionObserver;
import lombok.Generated;
import org.hibernate.Criteria;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class AbstractEntityJPAPersister<E extends EntityObject> extends AbstractJPAPersister implements IEntityPersisterActions<E> {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(AbstractEntityJPAPersister.class);
    private static final String NO_RESULT = "No result found.";
    @Autowired
    private TransactionObserver transactionObserver;
    public AbstractEntityJPAPersister(EntityManager em) {
        super(em);
    }

    protected abstract Class<E> getEntityClass();

    protected String getEntityName() {
        return this.getEntityClass().getSimpleName();
    }

    public TypedQuery<E> createDynamicQuery(QueryWithParameters queryWithParameters) {
        TypedQuery<E> q = this.createDynamicQuery(queryWithParameters.getQuery().toString());
        Iterator var3 = queryWithParameters.getParameters().iterator();

        while(var3.hasNext()) {
            Parameter p = (Parameter)var3.next();
            q.setParameter(p.getName(), p.getValue());
        }

        return q;
    }

    public TypedQuery<E> createNamedQuery(String queryName) {
        return this.getEntityManager().createNamedQuery(queryName, this.getEntityClass());
    }

    public <T> TypedQuery<T> createNamedQuery(String queryName, Class<T> entityClass) {
        return this.getEntityManager().createNamedQuery(queryName, entityClass);
    }

    public TypedQuery<E> createDynamicQuery(String queryString) {
        return this.getEntityManager().createQuery(queryString, this.getEntityClass());
    }

    public List<E> findAll() {
        return this.getEntityManager().createQuery("select o from " + this.getEntityClass().getCanonicalName() + " o", this.getEntityClass()).getResultList();
    }

    public E[] findAllAsArray() {
        List<E> resultList = this.findAll();
        return (E[]) resultList.toArray((EntityObject[])Array.newInstance(this.getEntityClass(), resultList.size()));
    }

    public List<E> findAllOrderBy(String column) {
        return this.getEntityManager().createQuery("select o from " + this.getEntityClass().getCanonicalName() + " o order by o." + column, this.getEntityClass()).getResultList();
    }

    public E[] findAllAsArrayOrderBy(String column) {
        List<E> resultList = this.findAllOrderBy(column);
        return (E[]) resultList.toArray((EntityObject[])Array.newInstance(this.getEntityClass(), resultList.size()));
    }

    public E findByObjectId(Object id) {
        return this.getEntityManager().find(this.getEntityClass(), id);
    }

    public E findById(long id) {
        return this.getEntityManager().find(this.getEntityClass(), id);
    }

    public E findByPrimaryKey(long id) {
        E entity = this.getEntityManager().find(this.getEntityClass(), id);
        if (entity == null) {
            String var10002 = this.getEntityClass().getName();
            throw new RuntimeException("No entity of type '" + var10002 + "' found for ident=" + id);
        } else {
            return entity;
        }
    }

    public E findByPrimaryKeyPure(long id) {
        return this.getEntityManager().find(this.getEntityClass(), id);
    }

    public E[] findByNamedQuery(Query q) {
        List<E> resultList = this.findListByNamedQuery(q);
        return (E[]) resultList.toArray((EntityObject[])Array.newInstance(this.getEntityClass(), resultList.size()));
    }

    public List<E> findListByNamedQuery(Query q) {
        return q.getResultList();
    }

    public List<E> findByNamedQuery(TypedQuery<E> q) {
        return q.getResultList();
    }

    public E findSingleResult(Query q) {
        try {
            return (E) q.getSingleResult();
        } catch (NoResultException var3) {
            log.trace("No result found.", var3);
            return null;
        }
    }

//    public List<E> findByPagedQuery(TypedQuery<E> q, Searchable searchParams) {
//        if (searchParams.getOffset() > 0) {
//            q.setFirstResult(searchParams.getOffset());
//        }
//
//        if (searchParams.getMaxResults() > 0) {
//            q.setMaxResults(searchParams.getMaxResults() + 1);
//        }
//
//        List<E> resultList = q.getResultList();
//        if (searchParams.getMaxResults() > 0 && resultList.size() > searchParams.getMaxResults()) {
//            searchParams.setMore(true);
//            resultList.remove(resultList.size() - 1);
//        } else {
//            searchParams.setMore(false);
//        }
//
//        return resultList;
//    }

    public E createAndFlush(E entity) {
        return (E) this.createAndFlushWithPrimaryKeyConsumer(entity, (Consumer)null);
    }

    public E createAndFlushWithPrimaryKeyConsumer(E entity, Consumer<Long> primaryKeyConsumer) {
        this.getEntityManager().persist(entity);
        this.getEntityManager().flush();
        if (primaryKeyConsumer != null) {
            primaryKeyConsumer.accept(entity.getEntityIdent());
        }

        this.registerCreate(entity);
        return entity;
    }

    public E create(E entity) {
        this.getEntityManager().persist(entity);
        this.registerCreate(entity);
        return entity;
    }

    public E importCreate(E entity) {
        this.getEntityManager().persist(entity);
        return entity;
    }

    public Collection<E> create(Collection<E> entities) {
        entities.forEach((e) -> {
            this.getEntityManager().persist(e);
        });
        this.registerCreate(entities);
        return entities;
    }

    public E update(E entity) {
        E merged = this.getEntityManager().merge(entity);
        this.registerUpdate(merged);
        return merged;
    }

    public Collection<E> update(Collection<E> entities) {
        List<E> merged = (List)entities.stream().map((e) -> {
            return (EntityObject)this.getEntityManager().merge(e);
        }).collect(Collectors.toList());
        this.registerUpdate((Collection)merged);
        return merged;
    }

    public E updateAndFlush(E entity) {
        E merged = this.update(entity);
        this.getEntityManager().flush();
        return merged;
    }

    public void remove(E entity) {
        this.registerDelete(entity);
        this.getEntityManager().remove(entity);
    }

    private boolean usePostTransactionHandling() {
        return true;
    }

    protected void registerCreate(E object) {
        if (this.usePostTransactionHandling()) {
            this.transactionObserver.registerCreate(object);
        }

    }

    protected void registerCreate(Collection<E> objects) {
        if (this.usePostTransactionHandling()) {
            objects.forEach((o) -> {
                this.transactionObserver.registerCreate(o);
            });
        }

    }

    protected void registerUpdate(E object) {
        if (this.usePostTransactionHandling()) {
            this.transactionObserver.registerUpdate(object);
        }

    }

    protected void registerUpdate(Collection<E> objects) {
        if (this.usePostTransactionHandling()) {
            objects.forEach((o) -> {
                this.transactionObserver.registerUpdate(o);
            });
        }

    }

    protected void registerDelete(E object) {
        if (this.usePostTransactionHandling()) {
            this.transactionObserver.registerDelete(object);
        }

    }

    public AbstractDynamicJPAPersister asDynamicPersister() {
        return new DynamicPersister(this.getEntityManager());
    }

    protected Criteria createCriteria() {
        return this.createCriteria(this.getEntityClass());
    }
}
