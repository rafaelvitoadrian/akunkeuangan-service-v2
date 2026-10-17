package com.vito.akunkeuangan.convert;

import com.vito.akunkeuangan.jpa.system.ActivationTypePO;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.jpa.system.LifecycleEntityPO;
import com.vito.akunkeuangan.jpa.DynamicPersister;
import com.vito.akunkeuangan.jpa.JPALifecycleEntityPersister;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.model.common.entityproperties.EntityPropertiesSection;
import com.vito.akunkeuangan.model.system.ActivationType;
import com.vito.akunkeuangan.model.system.IGetLifecycleEntity;
import com.vito.akunkeuangan.model.system.LifecycleEntity;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;

@Component
public class LifecycleEntityConverter {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(LifecycleEntityConverter.class);
    private DynamicPersister dynamicPersister;

    @Autowired
    public LifecycleEntityConverter(DynamicPersister dynamicPersister) {
        this.dynamicPersister = dynamicPersister;
    }

    public <T extends LifecycleEntityPO> T mergeWithPersistentOrNew(Class<T> lifecycleEntityPOClass, IGetLifecycleEntity model, JPALifecycleEntityPersister<T> persister) {
        try {
            LifecycleEntity lifecycleEntity = model.getLifecycleEntity();
            LifecycleEntityPO newEntityPO;
            if (EntityObject.isValidId(lifecycleEntity.getIdentEntity())) {
                newEntityPO = (LifecycleEntityPO)persister.findByPrimaryKey(lifecycleEntity.getIdentEntity());
                T clone = (T) newEntityPO.cloneWithLifecycle();
                this.convertModifiableFields(clone, lifecycleEntity);
                return clone;
            } else {
                newEntityPO = (LifecycleEntityPO)lifecycleEntityPOClass.getDeclaredConstructor().newInstance();
                this.convertModifiableFields(newEntityPO, lifecycleEntity);
                return (T) newEntityPO;
            }
        } catch (Throwable var7) {
            try {
                throw var7;
            } catch (InstantiationException e) {
                throw new RuntimeException(e);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e);
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public <T extends LifecycleEntityPO> T convertModifiableFields(T lifecycleEntityPO, LifecycleEntity lifecycleEntity) {
        lifecycleEntityPO.setRequestedActivationDate(lifecycleEntity.getRequestedActivationDate());
        lifecycleEntityPO.setActivationType(this.resolveActivationType(lifecycleEntity.getActivationType()));
        if (ExecutingContext.get() != null){
            lifecycleEntityPO.setLastUpdateUserIdent(ExecutingContext.get().effectiveUserIdent());
        }
        return lifecycleEntityPO;
    }

    private ActivationTypePO resolveActivationType(ActivationType activationType) {
        return activationType == null ? null : (ActivationTypePO)this.dynamicPersister.findByPrimaryKey(ActivationTypePO.class, activationType.getIdentActivationType());
    }

    public EntityPropertiesSection toProperties(LifecycleEntity lifecycleEntity) {
        return (new EntityPropertiesSection("Revision")).add("Activation type",
                lifecycleEntity.getActivationType().getTypeName()).add("Revision state",
                lifecycleEntity.getRevisionState() != null ? lifecycleEntity.getRevisionState().getName() : "").addLocalDateTime("Effective from", lifecycleEntity.getRevisionEffectiveFrom(), true).addLocalDateTime("Effective to", lifecycleEntity.getRevisionEffectiveTo(), true).add("Last update user", lifecycleEntity.getLastUpdateUser() != null ? lifecycleEntity.getLastUpdateUser().getName() : "").addLocalDateTime("Last update time", lifecycleEntity.getLastUpdateTime(), true);
    }
//
    public EntityPropertiesSection toProperties(LifecycleEntityPO po) {
        return (new EntityPropertiesSection("Revision")).add("Activation type", po.getActivationType() != null ? po.getActivationType().getTypeName() : "").add("Revision state", po.getRevisionState() != null ? po.getRevisionState().getName() : "").addLocalDateTime("Effective from", po.getRevisionEffectiveFrom(), true).addLocalDateTime("Effective to", po.getRevisionEffectiveTo(), true).add("Last update user", this.resolveUserName(po.getLastUpdateUserIdent())).addLocalDateTime("Last update time", po.getLastUpdateTime(), true);
    }
//
    private String resolveUserName(Long userAccountIdent) {
        try {
            if (userAccountIdent != null && userAccountIdent >= 1L) {
                UserPO userAccount = (UserPO)this.dynamicPersister.findByPrimaryKey(UserPO.class,
                        userAccountIdent);
                return "AKN/ " + userAccount.getUsername().toUpperCase();
            } else {
                return "";
            }
        } catch (RuntimeException var3) {
            log.error("LifecycleEntityConverter.resolveUserName(): could not find UserAccount for ident = {}", userAccountIdent, var3);
            return "";
        }
    }

    @Generated
    public LifecycleEntityConverter() {
    }
}
