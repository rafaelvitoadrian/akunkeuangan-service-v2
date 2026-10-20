package com.vito.akunkeuangan.convert.users;

import com.vito.akunkeuangan.jpa.DynamicPersister;
import com.vito.akunkeuangan.jpa.security.*;
import com.vito.akunkeuangan.model.security.UserRole;
import com.vito.akunkeuangan.model.security.UserRoleFunction;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import lombok.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class UserRoleConverter {
    @Autowired
    private DynamicPersister dynamicPersister;


    public UserRoleConverter(DynamicPersister dynamicPersister) {
        this.dynamicPersister = dynamicPersister;
    }

    public UserRolePO convert(UserRole userRole) {
        return UserRolePO.builder().ident(userRole.getIdent()).shortname(userRole.getShortname()).name(userRole.getName()).lastUpdate(userRole.getLastUpdate()).activationStatus(userRole.getActivationStatus()).internal(userRole.isInternal()).userRoleFunctions(this.mapUserRoleFunctions(userRole.getUserRoleFunctions())).description(userRole.getDescription()).identUserAccount(ExecutingContext.get().effectiveUserIdent()).applicableForPOA(userRole.isApplicableForPOA()).build();
    }

    private Set<UserRoleFunctionPO> mapUserRoleFunctions(UserRoleFunction[] userRoleFunctions) {
        return (Set) Stream.of(userRoleFunctions).map((urf) -> {
            return UserRoleFunctionPO.builder().function(FunctionPO.builder().ident(urf.getFunction() != null ? urf.getFunction().getIdentFunction() : 0L).functionName(urf.getFunction() != null ? urf.getFunction().getFunctionName() : "").authLevel(AuthLevelPO.builder().ident(urf.getFunction().getAuthLevel() != null ? urf.getFunction().getAuthLevel().getIdent() : 0L).authLevelName(urf.getFunction().getAuthLevel() != null ? urf.getFunction().getAuthLevel().getAuthLevelName() : "").build()).build()).accessLevel(AccessLevelPO.builder().id(urf.getAccessLevel() != null ? urf.getAccessLevel().getIdentAccessLevel() : 0L).build()).build();
        }).collect(Collectors.toSet());
    }

    public void resolveAll(UserRolePO userRolePO) {
        userRolePO.getFunctionsInRole_().stream().map((urf) -> {
            return UserRoleFunctionPO.builder().function(urf.getFunction() == null ? null : (FunctionPO)this.dynamicPersister.findByPrimaryKey(urf.getFunction().getIdentFunction(), FunctionPO.class)).accessLevel(urf.getAccessLevel() == null ? null : (AccessLevelPO)this.dynamicPersister.findByPrimaryKey(urf.getAccessLevel().getIdentAccessLevel(), AccessLevelPO.class)).build();
        }).collect(Collectors.toSet());
    }

    @Generated
    public UserRoleConverter() {
    }
}
