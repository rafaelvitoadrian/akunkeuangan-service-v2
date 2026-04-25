package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.jpa.query.Parameter;
import com.vito.akunkeuangan.jpa.query.QueryWithParameters;
import com.vito.akunkeuangan.util.JDBCOperations;
import org.hibernate.Criteria;
import org.hibernate.Session;

import javax.persistence.EntityManager;
import java.util.Iterator;
import java.util.List;
import javax.persistence.Query;

public abstract class AbstractJPAPersister {

    protected static final String SELECT_O_FROM = "select o from ";

//    private final ObjectProvider<EntityManager> emProvider;
//
//    public AbstractJPAPersister(ObjectProvider<EntityManager> emProvider) {
//        this.emProvider = emProvider;
//    }
//
//    protected EntityManager getEntityManager() {
//        return emProvider.getObject();
//    }

    private final EntityManager entityManager;

    public AbstractJPAPersister(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    protected EntityManager getEntityManager() {
        return entityManager;
    }

    public boolean isAttached(Object obj) {
        return this.getEntityManager().contains(obj);
    }

    public <T> boolean isEntity(Class<T> cls) {
        try {
            this.getEntityManager().getMetamodel().entity(cls);
            return true;
        } catch (Exception var3) {
            return false;
        }
    }

    public boolean isEntity(Object obj) {
        return this.isEntity(obj.getClass());
    }

    protected Query createDynamicQuery(QueryWithParameters queryWithParameters) {
        Query q = this.createDynamicQuery(queryWithParameters.getQuery().toString());
        Iterator var3 = queryWithParameters.getParameters().iterator();

        while(var3.hasNext()) {
            Parameter<?> p = (Parameter)var3.next();
            q.setParameter(p.getName(), p.getValue());
        }

        return q;
    }

    public Query createNamedQuery(String queryName) {
        return this.getEntityManager().createNamedQuery(queryName);
    }

    public Query createDynamicQuery(String queryString) {
        return this.getEntityManager().createQuery(queryString);
    }

    public void flush() {
        this.getEntityManager().flush();
    }

    protected void nullSafeDetach(Object object) {
        if (object != null) {
            this.getEntityManager().detach(object);
        }

    }

    public long nextSequenceNumber(String sequenceName) {
        Query query = this.getEntityManager().createNativeQuery(JDBCOperations.getNextSequenceValueSQL(sequenceName));
        Number number = (Number)query.getSingleResult();
        return number.longValue();
    }

    public void resetSequence(String sequenceName) {
        Query query = this.getEntityManager().createNativeQuery(JDBCOperations.resetSequenceSQL()).setParameter(1, sequenceName);
        query.executeUpdate();
    }

    protected Object getIdentifier(Object entity) {
        return this.getEntityManager().getEntityManagerFactory().getPersistenceUnitUtil().getIdentifier(entity);
    }

    protected <T> Criteria createCriteria(Class<T> clazz) {
        return ((Session)this.getEntityManager().unwrap(Session.class)).createCriteria(clazz);
    }

    protected <I> List<I> executeCritera(Criteria criteria) {
        return criteria.list();
    }

//    @Generated
//    public AbstractJPAPersister() {
//    }
}
