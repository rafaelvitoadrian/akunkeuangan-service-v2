package com.vito.akunkeuangan.jpa;

import org.hibernate.type.EntityType;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class DynamicPersister extends AbstractDynamicJPAPersister implements IDynamicPersister {
    private static final String COUNT_UPDATED = "SELECT COUNT(*) FROM %s WHERE SYSMODIFIED >= ?";

//    public DynamicPersister() {
//    }

    public DynamicPersister(EntityManager em) {
        super(em);
    }

    public List<String> sqlQueryForStrings(String sql) {
        return this.getEntityManager().createNativeQuery(sql).getResultList();
    }

    public void executeSql(String sql) {
        this.getEntityManager().createNativeQuery(sql).executeUpdate();
    }

    public Optional<IDynamicPersister> getPersister() {
        return Optional.of(this);
    }

    public <T> long countUpdatedEntities(Class<T> entityClass, LocalDateTime from) {
        EntityManager em = this.getEntityManager();
        String tableName = getTableName(em, entityClass);
        Query query = em.createNativeQuery(String.format("SELECT COUNT(*) FROM %s WHERE SYSMODIFIED >= ?", tableName)).setParameter(1, from);
        return ((Number)query.getSingleResult()).longValue();
    }

    public static <T> String getTableName(EntityManager em, Class<T> entityClass) {
        EntityType entityType = (EntityType) em.getMetamodel().entity(entityClass);
        Table t = entityClass.<Table>getAnnotation(Table.class);
        return (t == null) ? entityType.getName().toUpperCase() : t.name();
    }
}