package com.vito.akunkeuangan.kernel;

import com.vito.akunkeuangan.jpa.DynamicPersister;
import com.vito.akunkeuangan.jpa.system.IActivationType;
import com.vito.akunkeuangan.jpa.system.ILifecycleEntity;
import com.vito.akunkeuangan.jpa.system.IRevisionState;
import com.vito.akunkeuangan.jpa.user.UserPO;
import com.vito.akunkeuangan.model.system.ActivationType;
import com.vito.akunkeuangan.model.system.LifecycleEntity;
import com.vito.akunkeuangan.model.system.RevisionState;
import com.vito.akunkeuangan.model.users.Users;
import com.vito.akunkeuangan.model.util.assembler.IPropertyTypeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
@Component
public class LifecycleEntityMapper implements IPropertyTypeMapper<ILifecycleEntity, LifecycleEntity> {
    @Autowired
    private DynamicPersister dynamicPersister;
//    @Inject
//    private WorkflowKernel workflowKernel;

    public LifecycleEntityMapper() {
    }

    public Class<ILifecycleEntity> getSourceClass() {
        return ILifecycleEntity.class;
    }

    public Class<LifecycleEntity> getDestinationClass() {
        return LifecycleEntity.class;
    }

    public LifecycleEntity convert(ILifecycleEntity sourceEntity) {
        if (sourceEntity == null) {
            return null;
        } else {
            LifecycleEntity result = new LifecycleEntity();
            result.setIdentEntity(sourceEntity.getEntityIdent());
            result.setRequestedActivationDate(sourceEntity.getRequestedActivationDate());
            result.setIdentMaster(sourceEntity.getIdentMaster());
            result.setIdentRevision(sourceEntity.getIdentRevision());
            result.setLastUpdateUser(this.convertUserAccount(sourceEntity.getLastUpdateUserIdent()));
            result.setActivationType(this.convertActivationType(sourceEntity.getActivationType()));
            result.setRevisionState(this.convertRevisionState(sourceEntity.getRevisionState()));
            result.setLastUpdateTime(sourceEntity.getLastUpdateTime());
            result.setRevisionEffectiveFrom(sourceEntity.getRevisionEffectiveFrom());
            result.setRevisionEffectiveTo(sourceEntity.getRevisionEffectiveTo());
//            if (sourceEntity.isRevisionStatePending()) {
//                this.workflowKernel.findActiveWorkflowFor((LifecycleEntityPO)sourceEntity).ifPresent((w) -> {
//                    result.setWorkflowStatus(w.getStatus());
//                });
//            }

            return result;
        }
    }

    public <I extends ILifecycleEntity> List<LifecycleEntity> convert(List<I> sourceList) {
        if (CollectionUtils.isEmpty(sourceList)) {
            return Collections.emptyList();
        } else {
            List<LifecycleEntity> result = new ArrayList(sourceList.size());
            Iterator var3 = sourceList.iterator();

            while(var3.hasNext()) {
                I source = (I) var3.next();
                result.add(this.convert(source));
            }

            return result;
        }
    }

    private RevisionState convertRevisionState(IRevisionState source) {
        if (source == null) {
            return null;
        } else {
            RevisionState result = new RevisionState();
            result.setIdentRevisionState(source.getIdentRevisionState());
            result.setName(source.getName());
            return result;
        }
    }

    private ActivationType convertActivationType(IActivationType source) {
        if (source == null) {
            return null;
        } else {
            ActivationType result = new ActivationType(source.getIdentActivationType());
            result.setTypeName(source.getTypeName());
            return result;
        }
    }

    private Users convertUserAccount(Long userAccountIdent) {
        if (userAccountIdent == null) {
            return null;
        } else {
            UserPO source = (UserPO)this.dynamicPersister.findByPrimaryKey(UserPO.class,
                    userAccountIdent);
            Users result = new Users(source.getId());
            result.setEmail(source.getEmail());
            result.setName(source.getName());
            result.setUsername(source.getUsername());
            return result;
        }
    }
}

