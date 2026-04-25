package com.vito.akunkeuangan.jpa.system;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.Supplier;

public interface ILifecycleEntity<T> extends ICloneableEntity<T> {
    LocalDateTime getLastUpdateTime();

    Long getLastUpdateUserIdent();

    long getEntityIdent();

    Long getIdentMaster();

    Long getIdentRevision();

    LocalDate getRequestedActivationDate();

    LocalDateTime getRevisionEffectiveFrom();

    LocalDateTime getRevisionEffectiveTo();

    IActivationType getActivationType();

    IRevisionState getRevisionState();

    boolean haveEffectiveRevision();

    boolean isMaster();

    boolean isRevision();

    boolean isActive();

    boolean isInActive();

    boolean isSuspended();

    boolean isDeactivated();

    boolean isInactive();

    boolean isPending();

    boolean isRevisionStatePending();

    boolean isRevisionStateError();

    boolean isRevisionStateReady();

    void setEntityIdent(long var1);

    <L extends ILifecycleEntity<T>> L cloneWithLifecycle();

    <L extends ILifecycleEntity<T>> L cloneWithLifecycle(Supplier<L> var1);

    <L extends ILifecycleEntity<T>> void setLifeCycleAttributes(L var1);

    <L extends ILifecycleEntity<T>> void copyLifecycleFrom(L var1);
}

