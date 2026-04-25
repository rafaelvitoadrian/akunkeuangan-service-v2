package com.vito.akunkeuangan.persistence.crud;

import java.time.LocalDateTime;

import com.vito.akunkeuangan.jpa.system.EntityKey;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.jpa.system.ILifecycleEntity;
import com.vito.akunkeuangan.model.business.BusinessEntities;
import com.vito.akunkeuangan.persistence.commit.CommitAction;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrudAction implements CommitAction {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(CrudAction.class);
    private EntityObject entity;
    private LocalDateTime timeStamp;
    private Crud operation;
    private ExecutingContext context;
    private BusinessEntities.BusinessData preformattedData;
    private boolean isJpaEntity;

    public boolean isOnLifecycledEntity() {
        return this.entity instanceof ILifecycleEntity;
    }

    public boolean isOnAuditableEntity() {
        return BusinessEntities.isAuditableEntity(this.entity);
    }

    public boolean isOnJpaEntity() {
        return this.isJpaEntity;
    }

    public void mergeWith(CommitAction other) {
        log.debug("Merging {} with {}", this, other);
        CrudAction o = (CrudAction)other;
        this.entity = o.getEntity();
        this.preformattedData = o.getPreformattedData();
        this.timeStamp = o.getTimeStamp();
    }

    public EntityKey getHashKey() {
        return EntityKey.of(this.entity);
    }

    @Generated
    public static CrudActionBuilder builder() {
        return new CrudActionBuilder();
    }

    @Generated
    public String toString() {
        EntityObject var10000 = this.getEntity();
        return "CrudAction(entity=" + var10000 + ", timeStamp=" + this.getTimeStamp() + ", operation=" + this.getOperation() + ", context=" + this.getContext() + ", isJpaEntity=" + this.isJpaEntity() + ")";
    }

    @Generated
    public CrudAction(EntityObject entity, LocalDateTime timeStamp, Crud operation,
                      BusinessEntities.BusinessData preformattedData, ExecutingContext context, boolean isJpaEntity) {
        this.entity = entity;
        this.timeStamp = timeStamp;
        this.operation = operation;
        this.context = context;
        this.preformattedData = preformattedData;
        this.isJpaEntity = isJpaEntity;
    }

    @Generated
    public EntityObject getEntity() {
        return this.entity;
    }

    @Generated
    public LocalDateTime getTimeStamp() {
        return this.timeStamp;
    }

    @Generated
    public Crud getOperation() {
        return this.operation;
    }

    @Generated
    public ExecutingContext getContext() {
        return this.context;
    }

    @Generated
    public BusinessEntities.BusinessData getPreformattedData() {
        return this.preformattedData;
    }

    @Generated
    public boolean isJpaEntity() {
        return this.isJpaEntity;
    }

    @Generated
    public void setPreformattedData(BusinessEntities.BusinessData preformattedData) {
        this.preformattedData = preformattedData;
    }

    @Generated
    public static class CrudActionBuilder {
        @Generated
        private EntityObject entity;
        @Generated
        private LocalDateTime timeStamp;
        @Generated
        private Crud operation;
        @Generated
        private ExecutingContext context;
        @Generated
        private BusinessEntities.BusinessData preformattedData;
        @Generated
        private boolean isJpaEntity;

        @Generated
        CrudActionBuilder() {
        }

        @Generated
        public CrudActionBuilder entity(EntityObject entity) {
            this.entity = entity;
            return this;
        }

        @Generated
        public CrudActionBuilder timeStamp(LocalDateTime timeStamp) {
            this.timeStamp = timeStamp;
            return this;
        }

        @Generated
        public CrudActionBuilder operation(Crud operation) {
            this.operation = operation;
            return this;
        }

        @Generated
        public CrudActionBuilder context(ExecutingContext context) {
            this.context = context;
            return this;
        }

        @Generated
        public CrudActionBuilder preformattedData(BusinessEntities.BusinessData preformattedData) {
            this.preformattedData = preformattedData;
            return this;
        }

        @Generated
        public CrudActionBuilder isJpaEntity(boolean isJpaEntity) {
            this.isJpaEntity = isJpaEntity;
            return this;
        }

        @Generated
        public CrudAction build() {
            return new CrudAction(this.entity, this.timeStamp, this.operation, this.preformattedData,this.context,
                    this.isJpaEntity);
        }

        @Generated
        public String toString() {
            return "CrudAction.CrudActionBuilder(entity=" + this.entity + ", timeStamp=" + this.timeStamp + ", operation=" + this.operation + ", context=" + this.context + ", isJpaEntity=" + this.isJpaEntity + ")";
        }
    }
}

