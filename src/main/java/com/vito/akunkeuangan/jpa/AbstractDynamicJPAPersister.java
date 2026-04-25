package com.vito.akunkeuangan.jpa;

import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Root;
import javax.persistence.metamodel.SingularAttribute;

import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.util.HibernateUtils;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractDynamicJPAPersister extends AbstractJPAPersister implements IDynamicPersisterActions {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(AbstractDynamicJPAPersister.class);
    public static final String NO_RESULT = "No result found.";
    private static final String OR_REVISION_STATE_EQUAL = " OR o.revisionState = ";
    private static final String LEFT_JOIN_FETCH = "LEFT JOIN FETCH ";


    public AbstractDynamicJPAPersister(EntityManager em) {
        super(em);
    }
    public <T> TypedQuery<T> createNamedQuery(String queryString, Class clazz) {
        return this.getEntityManager().createNamedQuery(queryString, clazz);
    }

    public <T> TypedQuery<T> createDynamicQuery(String queryString, Class<T> clazz) {
        return this.getEntityManager().createQuery(queryString, clazz);
    }

    public <T> List<T> findAll(Class<T> className) {
        return this.getEntityManager().createQuery("select o from " + className.getCanonicalName() + " o", className).getResultList();
    }

    public <T> List<T> findAllById(Class<T> className, SingularAttribute<? super T, Long> id, Set<Long> ids, Collection<SingularAttribute<? super T, ?>> fetchAttributes) {
//        AssertsValidator.whenFalse("Supplied SingularAttribute is not an id field of class " + className, id.isId());
//        AssertsValidator.whenTrue("fetchAttributes must not be null", fetchAttributes == null);
        CriteriaBuilder criteriaBuilder = this.getEntityManager().getCriteriaBuilder();
        ArrayList<Long> idsList = new ArrayList(ids);
        int batchSize = 1000;
        return (List)IntStream.range(0, (idsList.size() + batchSize - 1) / batchSize).mapToObj((i) -> {
            return idsList.subList(i * batchSize, Math.min((i + 1) * batchSize, idsList.size()));
        }).map((idsBatch) -> {
            CriteriaQuery<T> criteriaQuery = criteriaBuilder.createQuery(className);
            Root<T> entityType = criteriaQuery.from(className);
            criteriaQuery.where(entityType.get(id).in(idsBatch));
            if (!fetchAttributes.isEmpty()) {
                fetchAttributes.forEach((fetchAttribute) -> {
                    entityType.fetch(fetchAttribute, JoinType.LEFT);
                });
            }

            TypedQuery<T> query = this.getEntityManager().createQuery(criteriaQuery);
            return query.getResultList();
        }).flatMap(Collection::stream).collect(Collectors.toList());
    }

    public <T> T[] findAllByIdAsArray(Class<T> className, SingularAttribute<? super T, Long> id, Set<Long> ids, Collection<SingularAttribute<? super T, ?>> fetchAttributes) {
        List<T> resultList = this.findAllById(className, id, ids, fetchAttributes);
        return (T[]) resultList.toArray((Object[])Array.newInstance(className, resultList.size()));
    }

    public <T> T[] findAllAsArray(Class<T> classI) {
        List<T> resultList = this.getEntityManager().createQuery("select o from " + classI.getCanonicalName() + " o", classI).getResultList();
        return (T[]) resultList.toArray((Object[])Array.newInstance(classI, resultList.size()));
    }

    public <T> T[] findAllAsArrayOrderBy(Class<T> classI, String column) {
        List<T> resultList = this.getEntityManager().createQuery("select o from " + classI.getCanonicalName() + " o order by o." + column, classI).getResultList();
        return (T[]) resultList.toArray((Object[])Array.newInstance(classI, resultList.size()));
    }

    public <T> T findByStringId(String id, Class<T> clazz) {
        return this.getEntityManager().find(clazz, id);
    }

    public <T> T findByPrimaryKey(long id, Class<T> clazz) {
        return this.getEntityManager().find(clazz, id);
    }

    public <T> T findById(Class<T> className, long id) {
        return this.getEntityManager().find(className, id);
    }

    public <T> T findByPrimaryKey(Class<T> className, long id) {
        T entity = this.findById(className, id);
        if (entity == null) {
            String var10002 = className.getName();
            throw new RuntimeException("No entity of type '" + var10002 + "' found for ident=" + id);
        } else {
            return entity;
        }
    }

    public <T> T findReference(Class<T> className, long id) {
        return this.getEntityManager().getReference(className, id);
    }

    public <T> T getReference(Class<T> className, long id) {
        T entity = this.findReference(className, id);
        if (entity == null) {
            String var10002 = className.getName();
            throw new RuntimeException("No entity of type '" + var10002 + "' found for ident=" + id);
        } else {
            return entity;
        }
    }

    public <T> T[] findByNamedQuery(Query q, Class<T> classI) {
        List<T> resultList = this.findListByNamedQuery(q, classI);
        return (T[]) resultList.toArray((Object[])Array.newInstance(classI, resultList.size()));
    }

    public <T> List<T> findListByNamedQuery(Query q, Class<T> classI) {
        return q.getResultList();
    }

    public <T> List<T> findByNamedQuery(TypedQuery<T> q) {
        return q.getResultList();
    }

    public <T> T findSingleResult(Query q, Class<T> classI) {
        try {
            return (T) q.getSingleResult();
        } catch (NoResultException var4) {
            log.trace("No result found.", var4);
            return null;
        }
    }

    public <T> T findSingleResult(TypedQuery<T> q) {
        try {
            return q.getSingleResult();
        } catch (NoResultException var3) {
            log.trace("No result found.", var3);
            return null;
        }
    }

    public <T> T findSingle(Query q) {
        try {
            return (T) q.getSingleResult();
        } catch (NoResultException var3) {
            log.trace("No result found.", var3);
            return null;
        }
    }

    public <T> T createAndFlush(T entity) {
        this.getEntityManager().persist(entity);
        this.getEntityManager().flush();
        return entity;
    }

    public <T> T create(T entity) {
        this.getEntityManager().persist(entity);
        return entity;
    }

    public <T> T update(T entity) {
        return this.getEntityManager().merge(entity);
    }

    public <T> void remove(T entity) {
        this.getEntityManager().remove(entity);
    }

    public boolean isValidFor(Class<? extends EntityObject> clazz) {
        return this.getEntityManager().getMetamodel().getEntities().stream().anyMatch((entityType) -> {
            return entityType.getBindableJavaType().equals(clazz);
        });
    }

    public String getFutureRevisionsQueryString(Class clazz, String identMasterParamName) {
        String var10000 = clazz.getCanonicalName();
        return "SELECT o FROM " + var10000 + " o WHERE o.identMaster = " + identMasterParamName + " AND o.revisionEffectiveFrom is null";
    }

    public String getFutureRevisionsCountQueryString(Class clazz, String identMasterParamName) {
        String var10000 = clazz.getCanonicalName();
        return "SELECT COUNT(o) FROM " + var10000 + " o WHERE o.identMaster IN (" + identMasterParamName + ") AND o.revisionEffectiveFrom is null";
    }

    public <T> List<T> fetchFutureRevisions(Class<T> clazz, long identMaster) {
        String var10000 = this.getFutureRevisionsQueryString(clazz, ":identMaster");
        String queryString = var10000 + " AND (o.revisionState = 1 OR o.revisionState = 2 OR o.revisionState = 8)";
        TypedQuery<T> q = this.createDynamicQuery(queryString, clazz).setParameter("identMaster", identMaster);
        return q.getResultList();
    }

    public <T> long countFutureRevisions(Class<T> clazz, Collection<Long> identMaster) {
        long count = 0L;

        TypedQuery q;
        for(Iterator var5 = Iterables.partition(identMaster, 1000).iterator(); var5.hasNext(); count += (Long)q.getSingleResult()) {
            List<Long> idents = (List)var5.next();
            String var10000 = this.getFutureRevisionsCountQueryString(clazz, ":identMaster");
            String queryString = var10000 + " AND (o.revisionState = 1 OR o.revisionState = 2 OR o.revisionState = 8)";
            q = this.createDynamicQuery(queryString, Long.class).setParameter("identMaster", idents);
        }

        return count;
    }

    public <T> boolean hasFutureRevisions(Class<T> clazz, long identMaster) {
        return this.countFutureRevisions(clazz, List.of(identMaster)) > 0L;
    }

    public <T> boolean hasFutureRevisions(Class<T> clazz, Collection<Long> identMaster) {
        return this.countFutureRevisions(clazz, identMaster) > 0L;
    }

    public <T extends EntityObject> T fetchFields(T entity, List<String> fetchFields) {
        String var10000 = entity.getClass().getCanonicalName();
        String ql = "SELECT o FROM " + var10000 + " o " + this.allJoins(fetchFields) + " WHERE o.id = :ident";
        TypedQuery<T> q = (TypedQuery<T>) this.createDynamicQuery(ql, entity.getClass()).setParameter("ident", entity.getEntityIdent());
        T result = q.getSingleResult();
        return  HibernateUtils.unProxy(result);
    }

    protected String allJoins(List<String> fetchFields) {
        Set<JoinField> joins = Sets.newLinkedHashSet();
        Iterator var3 = fetchFields.iterator();

        while(true) {
            while(var3.hasNext()) {
                String field = (String)var3.next();
                if (field.contains(".")) {
                    String[] splitFields = field.split("\\.");
                    joins.add(new JoinField("o", splitFields[0], "o" + splitFields[0]));

                    for(int i = 1; i < splitFields.length; ++i) {
                        String joinFrom = "o";

                        for(int j = 0; j < i; ++j) {
                            joinFrom = joinFrom + splitFields[j];
                        }

                        String joinToField = splitFields[i];
                        joins.add(new JoinField(joinFrom, joinToField, joinFrom + joinToField));
                    }
                } else {
                    joins.add(new JoinField("o", field, "o" + field));
                }
            }

            return this.joinFetch(joins);
        }
    }

    private String joinFetch(Set<JoinField> fetchFields) {
        return (String)fetchFields.stream().map((f) -> {
            return "LEFT JOIN FETCH " + f.joinFrom + "." + f.field + " as " + f.as;
        }).collect(Collectors.joining(" "));
    }

    private static class JoinField {
        public String joinFrom;
        public String field;
        public String as;

        @Generated
        public JoinField(String joinFrom, String field, String as) {
            this.joinFrom = joinFrom;
            this.field = field;
            this.as = as;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof JoinField)) {
                return false;
            } else {
                JoinField other = (JoinField)o;
                if (!other.canEqual(this)) {
                    return false;
                } else {
                    label47: {
                        Object this$joinFrom = this.joinFrom;
                        Object other$joinFrom = other.joinFrom;
                        if (this$joinFrom == null) {
                            if (other$joinFrom == null) {
                                break label47;
                            }
                        } else if (this$joinFrom.equals(other$joinFrom)) {
                            break label47;
                        }

                        return false;
                    }

                    Object this$field = this.field;
                    Object other$field = other.field;
                    if (this$field == null) {
                        if (other$field != null) {
                            return false;
                        }
                    } else if (!this$field.equals(other$field)) {
                        return false;
                    }

                    Object this$as = this.as;
                    Object other$as = other.as;
                    if (this$as == null) {
                        if (other$as != null) {
                            return false;
                        }
                    } else if (!this$as.equals(other$as)) {
                        return false;
                    }

                    return true;
                }
            }
        }

        @Generated
        protected boolean canEqual(Object other) {
            return other instanceof JoinField;
        }

        @Generated
        public int hashCode() {
            boolean PRIME = true;
            int result = 1;
            Object $joinFrom = this.joinFrom;
            result = result * 59 + ($joinFrom == null ? 43 : $joinFrom.hashCode());
            Object $field = this.field;
            result = result * 59 + ($field == null ? 43 : $field.hashCode());
            Object $as = this.as;
            result = result * 59 + ($as == null ? 43 : $as.hashCode());
            return result;
        }
    }
}

