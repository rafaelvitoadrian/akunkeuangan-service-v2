package com.vito.akunkeuangan.jpa.system;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.vito.akunkeuangan.util.HibernateUtils;
import lombok.Generated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.Supplier;
import javax.persistence.Access;
import javax.persistence.AccessType;
import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

@MappedSuperclass
@Access(AccessType.FIELD)
public abstract class LifecycleEntityPO<T extends LifecycleEntityPO> extends EntityObject implements ILifecycleEntity<T> {
    public static final long REJECTED_MASTER_ID = -1L;
    @Column(
            name = "IDENT_MASTER",
            precision = 15
    )
    private Long identMaster;
    @Column(
            name = "IDENT_REVISION",
            precision = 15
    )
    private Long identRevision;

    @Column(
            name = "REVISION_EFFECTIVE_FROM"
    )
    private LocalDateTime revisionEffectiveFrom;

    @Column(
            name = "REVISION_EFFECTIVE_TO"
    )
    private LocalDateTime revisionEffectiveTo;

    @Column(
            name = "REQUESTED_ACTIVATION_DATE"
    )
    private LocalDate requestedActivationDate;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "ident_activationtype"
    )
    private ActivationTypePO activationType;
    @Column(
            name = "ident_activationtype",
            insertable = false,
            updatable = false
    )
    private long identActivationType;

    @Column(
            name = "IDENT_LASTUPDATEUSER"
    )
    private Long lastUpdateUserIdent;

    @Column(
            name = "LASTUPDATETIME"
    )
    private LocalDateTime lastUpdateTime;

    @ManyToOne(
            fetch = FetchType.LAZY
    )
    @JoinColumn(
            name = "IDENT_REVISIONSTATE"
    )
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private RevisionStatePO revisionState;

    public LifecycleEntityPO() {
    }

    public LifecycleEntityPO(long id) {
        super(id);
    }

    public <L extends ILifecycleEntity<T>> void setLifeCycleAttributes(L clone) {
        clone.setEntityIdent(this.getEntityIdent());
        clone.copyLifecycleFrom(this);
    }

    public <L extends ILifecycleEntity<T>> L cloneWithLifecycle(Supplier<L> cloneEntity) {
        L clone = cloneEntity.get();
        this.setLifeCycleAttributes(clone);
        return clone;
    }

    @Transient
    public <L extends ILifecycleEntity<T>> void copyLifecycleFrom(L entity) {
        this.copyLifecycleFrom(entity, entity.getRequestedActivationDate(), entity.getActivationType());
    }

    @Transient
    public void copyLifecycleFrom(ILifecycleEntity entity, LocalDate requestedActivationDate, IActivationType activationTypePO) {
        this.setIdentMaster(entity.getIdentMaster());
        this.setIdentRevision(entity.getIdentRevision());
        this.setRevisionEffectiveFrom(entity.getRevisionEffectiveFrom());
        this.setRevisionEffectiveTo(entity.getRevisionEffectiveTo());
        this.setActivationType((IActivationType)HibernateUtils.unProxy((ActivationTypePO)activationTypePO));
        this.setRevisionState((RevisionStatePO)HibernateUtils.unProxy((RevisionStatePO)entity.getRevisionState()));
        this.setRequestedActivationDate(requestedActivationDate);
        this.setLastUpdateUserIdent(entity.getLastUpdateUserIdent());
        this.setLastUpdateTime(entity.getLastUpdateTime());
    }
    @JsonIgnore
    public ILifecycleEntity getLifecycleEntity() {
        return this;
    }

    public boolean isActive() {
        return this.getActivationType() != null && this.getActivationType().isActive();
    }

    public boolean isInActive() {
        return this.isInactive();
    }

    public boolean isSuspended() {
        return this.getActivationType() != null && this.getActivationType().isSuspended();
    }

    public boolean isDeactivated() {
        return this.getActivationType() != null && this.getActivationType().isDeactivated();
    }

    public boolean isInactive() {
        return this.getActivationType() != null && this.getActivationType().isInActive();
    }

    public boolean isPending() {
        return this.getActivationType() != null && this.getActivationType().isInActive();
    }

    public boolean isRevisionStatePending() {
        return this.getRevisionState() != null && this.getRevisionState().isPending();
    }

    public boolean isRevisionStateWaitingForApproval() {
        return this.getRevisionState() != null && this.getRevisionState().isAwaitingApproval();
    }

    public boolean isRevisionStateError() {
        return this.getRevisionState() != null && this.getRevisionState().isError();
    }

    public boolean isRevisionStateDeleted() {
        return this.getRevisionState() != null && this.getRevisionState().isDeleted();
    }

    public boolean isRevisionStateValidationFailed() {
        return this.getRevisionState() != null && this.getRevisionState().isValidationFailed();
    }

    public boolean isRevisionStateReady() {
        return this.getRevisionState() != null && this.getRevisionState().isReady();
    }

    public boolean isRevisionStateRejected() {
        return this.getRevisionState() != null && this.getRevisionState().isRejected();
    }

    public boolean haveEffectiveRevision() {
        return this.getRevisionEffectiveFrom() != null;
    }

    public boolean isMaster() {
        return this.getIdentMaster() == null;
    }

    public boolean isRevision() {
        return this.getIdentMaster() != null;
    }

    public boolean hasBecomeSuspended(LifecycleEntityPO<T> previous) {
        return this.isSuspended() && !previous.isSuspended();
    }

    public boolean hasBecomeActiveFromSuspension(LifecycleEntityPO<T> previous) {
        return this.isActive() && previous.isSuspended();
    }

    public boolean hasBecomeActive(LifecycleEntityPO<T> previous) {
        return this.isActive() && !previous.isActive();
    }

    public boolean hasBecomeDeactivated(LifecycleEntityPO<T> previous) {
        return this.isDeactivated() && !previous.isDeactivated();
    }

    public void setActivationType(IActivationType activationType) {
        this.activationType = (ActivationTypePO)activationType;
    }

    @Generated
    public Long getIdentMaster() {
        return this.identMaster;
    }

    @Generated
    public Long getIdentRevision() {
        return this.identRevision;
    }

    @Generated
    public LocalDateTime getRevisionEffectiveFrom() {
        return this.revisionEffectiveFrom;
    }

    @Generated
    public LocalDateTime getRevisionEffectiveTo() {
        return this.revisionEffectiveTo;
    }

    @Generated
    public LocalDate getRequestedActivationDate() {
        return this.requestedActivationDate;
    }

    @Generated
    public ActivationTypePO getActivationType() {
        return this.activationType;
    }

    @Generated
    public Long getLastUpdateUserIdent() {
        return this.lastUpdateUserIdent;
    }

    @Generated
    public LocalDateTime getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    @Generated
    public RevisionStatePO getRevisionState() {
        return this.revisionState;
    }

    @Generated
    public void setIdentMaster(Long identMaster) {
        this.identMaster = identMaster;
    }

    @Generated
    public void setIdentRevision(Long identRevision) {
        this.identRevision = identRevision;
    }

    @Generated
    public void setRevisionEffectiveFrom(LocalDateTime revisionEffectiveFrom) {
        this.revisionEffectiveFrom = revisionEffectiveFrom;
    }

    @Generated
    public void setRevisionEffectiveTo(LocalDateTime revisionEffectiveTo) {
        this.revisionEffectiveTo = revisionEffectiveTo;
    }

    @Generated
    public void setRequestedActivationDate(LocalDate requestedActivationDate) {
        this.requestedActivationDate = requestedActivationDate;
    }

    @Generated
    public void setIdentActivationType(long identActivationType) {
        this.identActivationType = identActivationType;
    }

    @Generated
    public void setLastUpdateUserIdent(Long lastUpdateUserIdent) {
        this.lastUpdateUserIdent = lastUpdateUserIdent;
    }

    @Generated
    public void setLastUpdateTime(LocalDateTime lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    @Generated
    public void setRevisionState(RevisionStatePO revisionState) {
        this.revisionState = revisionState;
    }

    /** @deprecated */
    @Deprecated(
            forRemoval = true
    )
    @Generated
    public long getIdentActivationType() {
        return this.identActivationType;
    }
}

