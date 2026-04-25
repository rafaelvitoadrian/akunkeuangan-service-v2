package com.vito.akunkeuangan.persistence.audit;


import com.vito.akunkeuangan.audit.model.AuditEvent;
import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.jpa.system.Auditable;
import com.vito.akunkeuangan.jpa.system.ILifecycleEntity;
import java.time.LocalDateTime;
import java.util.Optional;
import javax.inject.Inject;

import com.vito.akunkeuangan.model.business.BusinessEntities;
import com.vito.akunkeuangan.persistence.crud.Crud;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import com.vito.akunkeuangan.server.context.ExecutingEvent;
import lombok.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AuditFactory {
    @Autowired
    private BusinessEntities businessEntities;
    static final String DATA_FOR_DELETED = "DELETED";
    static final String SYSTEM_USER_NAME = "CSD";

    public AuditEvent eventOf(ExecutingContext ctx, LocalDateTime eventTime) {
        String stakeholderId = evaluateStakeholderId(ctx);
        String remoteHost = this.evaluateRemoteHost(ctx.event().getEventExtension());
        return AuditEvent.builder().id(ctx.event().getId()).name(ctx.event().getName()).type(ctx.event().getType().name()).userName(ctx.effectiveUserName()).parentId((String) ctx.event().getParent().orElse(null)).participantMainId(stakeholderId).timeStamp(eventTime).nanoSecondsOnTimestamp(eventTime.getNano()).remoteHost(remoteHost).build();
    }

    private String evaluateRemoteHost(Optional<? extends ExecutingEvent.EventExtension> eventExtension) {
        return eventExtension.isPresent() && eventExtension.get() instanceof ExecutingEvent.WebEventData ? ((ExecutingEvent.WebEventData) eventExtension.get()).getRemoteHost() : null;
    }

    private String evaluateStakeholderId(ExecutingContext ctx) {
        return ctx.isRunningAsSystem() ? "AKN" : "AKN/"+ctx.executingUser().get().getAuthenticatedUser().getEmail().toUpperCase();
    }

    public EventEntry entryOn(AuditEvent event, String name, LocalDateTime systemTime, Optional<String> data, Optional<String> businessIdentifier) {
        return EventEntry.builder().eventId(event.getId()).name(name).timeStamp(systemTime).nanoSecondsOnTimestamp(systemTime.getNano()).data((String) data.orElse(null)).businessIdentifier((String) businessIdentifier.orElse(null)).build();
    }

    public EventEntry dataHistoryEntryOn(AuditEvent event, Crud operation, Object obj, LocalDateTime timestamp) {
        Auditable auditable = this.auditableOf(obj, operation);
        BusinessEntities.BusinessData businessData = this.businessDataFor(auditable, operation);
        return this.dataHistoryEntryOn(event, operation, auditable, timestamp, businessData);
    }

    public Auditable auditableOf(Object object, Crud operation) {
        return (Auditable) object;
    }

    public EventEntry dataHistoryEntryOn(AuditEvent event, Crud operation, Auditable auditable, LocalDateTime timestamp, BusinessEntities.BusinessData businessData) {
        EntityIds ids = AuditFactory.EntityIds.of(auditable);
        return EventEntry.builder().eventId(event.getId()).name(this.auditEntryNameOf(operation)).timeStamp(timestamp).nanoSecondsOnTimestamp(timestamp.getNano()).data(businessData.getData()).businessIdentifier(businessData.getKey().getId()).entityName(businessData.getKey().getName()).entityId(ids.entityId).masterId(ids.masterId).revisionId(ids.revisionId).build();
    }

    public BusinessEntities.BusinessData businessDataFor(Auditable auditable, Crud operation) {
        return operation == Crud.DELETE ? BusinessEntities.BusinessData.builder().key(BusinessEntities.BusinessEntityKey.of(auditable)).data("DELETED").build() : this.businessEntities.businessDataOf(auditable);
    }

    private String auditEntryNameOf(Crud operation) {
        if (operation == Crud.CREATE) {
            return EventEntry.STATIC_NAME.CREATED.name();
        } else if (operation == Crud.UPDATE) {
            return EventEntry.STATIC_NAME.UPDATED.name();
        } else {
            return operation == Crud.DELETE ? EventEntry.STATIC_NAME.DELETED.name() : null;
        }
    }

    public static class EntityIds {

        public final Long entityId;
        public final Long revisionId;
        public final Long masterId;

        public static EntityIds of(com.vito.akunkeuangan.jpa.system.Auditable entity) {
            if (entity instanceof ILifecycleEntity) {
                ILifecycleEntity lifecycled = (ILifecycleEntity) entity;
                return new EntityIds(lifecycled.getEntityIdent(), lifecycled.getIdentRevision(), lifecycled.getIdentMaster());
            } else {
                return new EntityIds(entity.getEntityIdent(), (Long) null, (Long) null);
            }
        }

        @Generated
        private EntityIds(Long entityId, Long revisionId, Long masterId) {
            this.entityId = entityId;
            this.revisionId = revisionId;
            this.masterId = masterId;
        }
    }
}

