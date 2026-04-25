package com.vito.akunkeuangan.jpa.replication;

import com.google.common.collect.Lists;
import com.vito.akunkeuangan.jpa.DynamicPersister;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.jpa.system.ILifecycleEntity;
import com.vito.akunkeuangan.model.business.BusinessEntities;
import com.vito.akunkeuangan.persistence.audit.AkunLogger;
import com.vito.akunkeuangan.persistence.audit.DualLogger;
import com.vito.akunkeuangan.persistence.crud.Crud;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;
import org.apache.deltaspike.core.util.metadata.AnnotationInstanceProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.List;

@Component
public class BusinessEntityReplication {
    @Autowired
    private DynamicPersister dynamicPersister;
    @Generated
    private static final Logger log = LoggerFactory.getLogger(BusinessEntityReplication.class);
    @Autowired
    private ApplicationEventPublisher eventBus;
    @Inject
    private AkunLogger akunLogger;
    private boolean replicationEnabled;
    private List<String> entitiesForReplication = Lists.newArrayList();

    public BusinessEntityReplication() {
    }

    @PostConstruct
    public void initialize() {
        this.replicationEnabled = true;
        if (this.replicationEnabled) {
            this.entitiesForReplication = this.dynamicPersister.sqlQueryForStrings("select businessentityname from businessentityreplication");
            log.info("BusinessEntityReplication is enabled and will replicate create/update of " + StringUtils.join(this.entitiesForReplication, ", "));
        } else {
            log.info("BusinessEntityReplication is disabled");
        }
    }

    public void replicate(EntityObject entity, Crud action) {
        if (this.shouldReplicateEntity(entity)) {
            BusinessEntityReplicationRequest request = BusinessEntityReplicationRequest.builder().id(entity.getEntityIdent()).entityClass(entity.getClass()).action(action).build();
            try {
                this.eventBus.publishEvent(request);
            } catch (Exception var5) {
                DualLogger.of(this.akunLogger, log).logError("Unable to process BusinessEntityReplicationRequest: " + request,
                        var5);
            }

        }
    }

    public boolean shouldReplicateEntity(EntityObject entity) {
        if (!this.replicationEnabled) {
            return false;
        } else {
            return entity instanceof ILifecycleEntity && !this.isMasterWithEffectiveRevisionOrWithRequestedActivationDate((ILifecycleEntity)entity) ? false : this.entitiesForReplication.contains(BusinessEntities.businessEntityName(entity));
//             return true;
//            return entity instanceof ILifecycleEntity && !this.isMasterWithEffectiveRevisionOrWithRequestedActivationDate((ILifecycleEntity)entity);
        }
    }

    private boolean isMasterWithEffectiveRevisionOrWithRequestedActivationDate(ILifecycleEntity object) {
        return object.isMaster() && (object.haveEffectiveRevision() || this.haveRequestActivationDate(object));
    }

    private boolean haveRequestActivationDate(ILifecycleEntity object) {
        return object.getRequestedActivationDate() != null;
    }
}
