package com.vito.akunkeuangan.persistence.crud;

import com.vito.akunkeuangan.jpa.IEntityQueries;
import com.vito.akunkeuangan.jpa.JpaEntityResolver;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.persistence.audit.AuditFactory;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.util.ObjectHelper;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.time.LocalDateTime;
@Component
public class CrudActionFactory {
    @Autowired
    private AuditFactory auditFactory;
    @Autowired
    private JpaEntityResolver entityResolver;

    public CrudActionFactory() {
    }

    public CrudAction aCreateActionFor(EntityObject entity) {
        return this.crudActionFor(entity, Crud.CREATE);
    }

    public CrudAction anUpdateActionFor(EntityObject entity) {
        return this.crudActionFor(entity, Crud.UPDATE);
    }

    public CrudAction aDeleteActionFor(EntityObject entity) {
        return this.crudActionFor(entity, Crud.DELETE);
    }

    private CrudAction crudActionFor(EntityObject entity, Crud operation) {
        IEntityQueries entityQueries = this.entityResolver.getDynamicPersister(entity);
        return this.createCrudAction(entity, operation, entityQueries.isEntity(entity));
    }

    private @NotNull CrudAction createCrudAction(EntityObject entity, Crud operation, boolean isJpaEntity) {
        CrudAction action = CrudAction.builder().entity((EntityObject) ObjectHelper.resolveHibernateProxy(entity)).operation(operation).context(ExecutingContext.get()).timeStamp(LocalDateTime.now()).isJpaEntity(isJpaEntity).build();
        if (action.isOnAuditableEntity() && action.isOnJpaEntity()) {
            action.setPreformattedData(this.auditFactory.businessDataFor(action.getEntity(), operation));
        }

        return action;
    }
}
