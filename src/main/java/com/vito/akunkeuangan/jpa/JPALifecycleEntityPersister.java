package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.common.util.execption.AkunException;
import com.vito.akunkeuangan.jpa.system.*;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import lombok.Generated;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public abstract class JPALifecycleEntityPersister<P extends LifecycleEntityPO> extends AbstractFilteredEntityPersister<P>{
    @Generated
    private static final Logger log = LoggerFactory.getLogger(JPALifecycleEntityPersister.class);
    public static final String IDENT_MASTER = "identMaster";
    public static final String WHERE_REVISIONSTATE_AND_MASTER = " o WHERE o.revisionState.identRevisionState=:identRevisionState AND o.identMaster=:";
    public static final String IDENT_REVISION_STATE = "identRevisionState";
    protected String permissionFunction;
    public JPALifecycleEntityPersister(EntityManager em) {
        super(em);
    }
    public P createMasterAndRevision(P master) {
        return this.createMasterAndRevisionUpdateTime(master, (LocalDateTime)null);
    }
    private P createMasterAndRevisionUpdateTime(P master, LocalDateTime updateTime) {
        if (EntityObject.isValidId(master.getEntityIdent())) {
            throw new IllegalStateException("createMasterAndRevision(): Entity with primary key value was provided.");
        } else {
            this.setRevisionStateReadyIfBlank(master);
            master.setLastUpdateTime(updateTime != null ? updateTime : LocalDateTime.now());
            P entityRevision = (P) master.cloneWithLifecycle();
            master.setActivationType(this.fetchActivationType(5L));
            Objects.requireNonNull(entityRevision);
            this.createAndFlushWithPrimaryKeyConsumer(master, entityRevision::setIdentMaster);
            Objects.requireNonNull(master);
            this.createAndFlushWithPrimaryKeyConsumer(entityRevision, master::setIdentRevision);
            return master;
        }
    }

    private void setRevisionStateReadyIfBlank(P revision) {
        if (revision.getRevisionState() == null) {
            revision.setRevisionState(this.fetchRevisionState(1L));
        }

    }

    public RevisionStatePO fetchRevisionState(long id) {
        return (RevisionStatePO)this.getEntityManager().find(RevisionStatePO.class, id);
    }

    public ActivationTypePO fetchActivationType(long id) {
        return (ActivationTypePO)this.getEntityManager().find(ActivationTypePO.class, id);
    }
    protected void registerCreate(P entity) {
        super.registerCreate(entity);
        this.ifRevisionReadyThenMakeEffective(entity);
    }

//    protected void registerCreate(Collection<P> entities) {
//        super.registerCreate(entities);
//        this.ifRevisionReadyThenMakeEffective(entities);
//    }

    protected void registerUpdate(P entity) {
        super.registerUpdate(entity);
        this.ifRevisionReadyThenMakeEffective(entity);
    }

//    protected void registerUpdate(Collection<P> entities) {
//        super.registerUpdate(entities);
//        this.ifRevisionReadyThenMakeEffective(entities);
//    }

    public P updateLifecycled(P entity) {
        if (!EntityObject.isValidId(entity.getEntityIdent())) {
            throw new IllegalStateException("updateLifecycled(): Entity without valid primary key value was provided.");
        } else {
            return entity.isRevision() ? this.updateRevision(entity) : this.createRevisionOf(entity);
        }
    }
    private P createRevisionOf(P master) {
        return this.createRevision(master, (LocalDateTime)null);
    }
    protected void detach(P entity) {
        this.getEntityManager().detach(entity);
    }
    private P createRevision(P master, LocalDateTime updateTime) {
        long identMaster = master.getEntityIdent();
        LifecycleEntityPO newRevision;
        if (master.getActivationType().isInActive() && this.hasFutureRevisions(identMaster)) {
            newRevision = (LifecycleEntityPO)master.cloneWithLifecycle();
            newRevision.setEntityIdent(master.getIdentRevision());
            P revision = (P) this.findById(master.getIdentRevision());
            newRevision.copyLifecycleFrom(revision);
            newRevision.setRevisionState(master.getRevisionState());
            newRevision.setLastUpdateUserIdent(master.getLastUpdateUserIdent());
            newRevision.setLastUpdateTime(master.getLastUpdateTime());
            newRevision.setRequestedActivationDate(master.getRequestedActivationDate());
            this.getEntityManager().merge(newRevision);
            return this.update(master);
        } else {
            newRevision = (LifecycleEntityPO)master.cloneWithLifecycle();
            this.detach(master);
            if (this.hasFutureRevisions(identMaster)) {
                throw new RuntimeException("lifecycleentity.pending.future.revisions");
            } else {
                this.fillNewRevision((P) newRevision, updateTime, identMaster);
                return this.create((P) newRevision);
            }
        }
    }

    public boolean hasFutureRevisions(long identMaster) {
        return this.asDynamicPersister().hasFutureRevisions(this.getEntityClass(), identMaster);
    }

    private void fillNewRevision(P newRevision, LocalDateTime updateTime, long identMaster) {
        newRevision.setEntityIdent(0L);
        newRevision.setIdentMaster(identMaster);
        newRevision.setIdentRevision((Long)null);
        newRevision.setRevisionEffectiveFrom((LocalDateTime)null);
        newRevision.setLastUpdateTime(updateTime != null ? updateTime : LocalDateTime.now());
        this.setRevisionStateReadyIfBlank(newRevision);
    }

    private P updateRevision(P revision) {
        P master = (P) this.findById(revision.getIdentMaster());
        if (master.getActivationType().isInActive()) {
            P clonedRevision = (P) revision.cloneWithLifecycle();
            clonedRevision.setEntityIdent(revision.getIdentMaster());
            clonedRevision.copyLifecycleFrom(master);
            clonedRevision.setLastUpdateTime(revision.getLastUpdateTime());
            clonedRevision.setLastUpdateUserIdent(revision.getLastUpdateUserIdent());
            clonedRevision.setRequestedActivationDate(revision.getRequestedActivationDate());
            this.getEntityManager().merge(clonedRevision);
        }

        return (P) this.update(revision);
    }

    private void ifRevisionReadyThenMakeEffective(P entity) {
        if (entity.isRevision() && entity.isRevisionStateReady() && entity.getRevisionEffectiveFrom() == null) {
//        if (entity.isRevision() && entity.getRevisionEffectiveFrom() == null) {
//            log.info("Hasil {},{}",entity.getRevisionState() != null, entity.getRevisionState().isReady());
            log.info("Revision {} (identMaster = {}) is ready to become effective", EntityKey.of(entity), entity.getIdentMaster());
            this.validateAndMakeEffective(entity);
        }
    }

    public void validateAndMakeEffective(P revision) {
        this.validateAndMakeEffective((Collection)List.of(revision));
    }

    public boolean check(){
        return true;
    }

    public void validateAndMakeEffective(Collection<P> revisions) {
        List<Pair<P, P>> masters = (List)revisions.stream().map((r) -> {
            P attachedRevision = (P) this.findById(r.getEntityIdent());
//            if (this.getLifecycleController().validateFutureRevision(attachedRevision)) {
            if (check()) {
                P oldMaster = (P) ((LifecycleEntityPO)this.findById(attachedRevision.getIdentMaster())).cloneWithLifecycle();
                P newMaster = this.copyRevisionToMaster(attachedRevision);
                return Pair.of(newMaster, oldMaster);
            } else {
                return null;
            }
        }).filter(Objects::nonNull).collect(Collectors.toList());
        this.getEntityManager().flush();
//        if (this.eventBus != null) {
//            masters.forEach((m) -> {
//                this.eventBus.fire(new NewRevisionMadeEffectiveEvent((ILifecycleEntity)m.getLeft(), (ILifecycleEntity)m.getRight()));
//            });
//        }

    }

    private P copyRevisionToMaster(P revision) {
        LocalDateTime now = LocalDateTime.now();
        revision.setRevisionEffectiveFrom(now);
        this.registerUpdate(revision);
        P currentMaster = (P) this.findById(revision.getIdentMaster());
        LifecycleEntityPO newMaster;
        if (EntityObject.isValidId(currentMaster.getIdentRevision()) && currentMaster.getIdentRevision() != revision.getEntityIdent()) {
            newMaster = (LifecycleEntityPO)this.findById(currentMaster.getIdentRevision());
            newMaster.setRevisionEffectiveTo(now);
            this.registerUpdate((P) newMaster);
        }

        newMaster = this.createMasterFromRevision(revision, currentMaster);
        this.prepareNewMasterEntity((P) newMaster, currentMaster);
        return this.update((P) newMaster);
    }

    protected void prepareNewMasterEntity(P newMaster, P oldMaster) {
    }

    protected P createMasterFromRevision(P revision, P currentMaster) {
        P newMaster = (P) revision.cloneWithLifecycle();
        newMaster.setEntityIdent(revision.getIdentMaster());
        newMaster.setIdentRevision(revision.getEntityIdent());
        newMaster.setIdentMaster((Long)null);
        return newMaster;
    }

    public void deleteLifecycleEntity(long ident) {
        P entityToDelete = (P) this.findById(ident);
        if (this.isFutureReadyRevision(entityToDelete)) {
            entityToDelete.setRevisionState(this.fetchRevisionState(6L));
            this.update(entityToDelete);
        } else {
            throw new AkunException(ErrorMessages.msg("lifecycle.not.allowed.to.delete.revision"));
        }
    }

    private boolean isFutureReadyRevision(LifecycleEntityPO lifecycleEntityPO) {
        return lifecycleEntityPO.isRevisionStateReady() && lifecycleEntityPO.getRevisionEffectiveFrom() == null && lifecycleEntityPO.getRevisionEffectiveTo() == null;
    }
}
