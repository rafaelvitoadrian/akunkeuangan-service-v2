package com.vito.akunkeuangan.messaging.outgoing.replication.replicators.util;

import com.vito.akun.xemp.generated.base.CRUDAction;
import com.vito.akunkeuangan.jpa.system.ActivationTypePO;
import com.vito.akunkeuangan.jpa.system.IActivationType;
import com.vito.akunkeuangan.jpa.system.LifecycleEntityPO;
import com.vito.akunkeuangan.persistence.crud.Crud;
import com.vito.vcip.messages.ActivationType;
import com.vito.vcip.messages.EntityOperation;
import lombok.Generated;

public class ReplicatorUtil {
    public static CRUDAction getCrudAction(LifecycleEntityPO lifecycleEntity, Crud action) {
        if (action != null) {
            return lifecycleEntity != null && lifecycleEntity.isDeactivated() && action == Crud.UPDATE ? CRUDAction.DELETE : CRUDAction.valueOf(action.name());
        } else {
            return null;
        }
    }

    public static CRUDAction getCrudAction(ActivationTypePO activationType, Crud action) {
        if (action != null) {
            return activationType != null && activationType.isDeactivated() && action == Crud.UPDATE ? CRUDAction.DELETE : CRUDAction.valueOf(action.name());
        } else {
            return null;
        }
    }

    public static ActivationType getActivationType(IActivationType activationTypePO) {
        if (activationTypePO.getIdentActivationType() == 1L) {
            return ActivationType.ACTIVE;
        } else if (activationTypePO.getIdentActivationType() == 4L) {
            return ActivationType.SUSPENDED;
        } else {
            return activationTypePO.getIdentActivationType() == 2L ? ActivationType.DEACTIVATED : ActivationType.INACTIVE;
        }
    }

    public static EntityOperation getEntityOperation(ActivationTypePO activationTypePO, Crud action) {
        CRUDAction crudAction = getCrudAction(activationTypePO, action);
        if (crudAction == null) {
            return EntityOperation.MODIFY;
        } else {
            switch (crudAction) {
                case CREATE:
                    return EntityOperation.ADD;
                case DELETE:
                    return EntityOperation.DELETE;
                default:
                    return EntityOperation.MODIFY;
            }
        }
    }

    @Generated
    private ReplicatorUtil() {
    }
}
