package com.vito.akunkeuangan.persistence.crud;

import com.vito.akunkeuangan.jpa.replication.BusinessEntityReplication;
import com.vito.akunkeuangan.jpa.system.EntityKey;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.model.business.BusinessIdentifiers;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DataHistoryLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.persistence.commit.CommitAction;
import com.vito.akunkeuangan.persistence.commit.CommitActionHandler;
import com.vito.akunkeuangan.server.asynchronous.CdiAsynchronous;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.SystemEventCreator;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;

@Component
public class CrudActionHandler implements CommitActionHandler {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(CrudActionHandler.class);
    @Autowired
    private BusinessEntityReplication businessEntityReplication;
    @Autowired
    private CrudActionHandler self;
    @Autowired
    private AkunLogger akunLogger;
    @Autowired
    protected DataHistoryLogger dataHistoryLogger;
    public boolean validFor(CommitAction action) {
        return action instanceof CrudAction;
    }

    @Override
    public void handle(CommitAction commitAction) {
        CrudAction action = (CrudAction)commitAction;
        if (action.getContext() != null) {
            ExecutingContext.set(action.getContext());
        }

        try {
            log.debug("Handling crud post {} for {}", action.getOperation(), EntityKey.of(action.getEntity()));
            this.self.handleReplication(action);
        } catch (Exception var6) {
            DualLogger.of(this.akunLogger, log).logError("Failed to handle crud operations of " + EntityKey.of(action.getEntity()), this.businessIdentifierOf(action.getEntity()), var6);
        }

        try {
            log.debug("Handling crud post {} for {}", action.getOperation(), EntityKey.of(action.getEntity()));
//            this.self.handleReplication(action);
        } catch (Exception var5) {
            DualLogger.of(this.akunLogger, log).logError("Failed to handle crud operations of " + EntityKey.of(action.getEntity()), this.businessIdentifierOf(action.getEntity()), var5);
        }

        try {
            log.debug("Handling crud post {} for {}", action.getOperation(), EntityKey.of(action.getEntity()));
            this.self.handleAudit(action);
        } catch (Exception var4) {
            DualLogger.of(this.akunLogger, log).logError("Failed to handle crud operations of " + EntityKey.of(action.getEntity()), this.businessIdentifierOf(action.getEntity()), var4);
        }
    }

//    @Transactional(TxType.REQUIRES_NEW)
    public void handleReplication(CrudAction action) {
        this.businessEntityReplication.replicate(action.getEntity(), action.getOperation());
    }

    @CdiAsynchronous
    @SystemEventCreator(
            eventName = "CRUD Action Handler Audit"
    )
    public void handleAudit(CrudAction action) {
        if (action.isOnAuditableEntity() && !this.shouldNotBeAuditLogged(action)) {
            if (action.isOnJpaEntity()) {
                this.dataHistoryLogger.logEntity(action.getEntity(), action.getOperation(), action.getTimeStamp(), action.getPreformattedData());
            } else {
                this.dataHistoryLogger.logEntity(action.getEntity(), action.getOperation(), action.getTimeStamp());
            }

        }
    }
    protected boolean shouldNotBeAuditLogged(CrudAction action) {
        return false;
    }
    private String businessIdentifierOf(EntityObject entity) {
        try {
            return BusinessIdentifiers.valueOf(entity);
        } catch (Exception var3) {
            log.warn("Failed to get business identifier of: " + EntityKey.of(entity), var3);
            return null;
        }
    }
}
