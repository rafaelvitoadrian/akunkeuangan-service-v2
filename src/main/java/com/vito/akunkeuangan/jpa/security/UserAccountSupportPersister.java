package com.vito.akunkeuangan.jpa.security;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import com.vito.akunkeuangan.jpa.AbstractDynamicJPAPersister;
import com.vito.akunkeuangan.model.security.AuthLevel;
import com.vito.akunkeuangan.model.security.Function;
import com.vito.akunkeuangan.model.security.IAuthLevel;
import com.vito.akunkeuangan.model.security.IFunction;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class UserAccountSupportPersister extends AbstractDynamicJPAPersister  {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UserAccountSupportPersister.class);

    public UserAccountSupportPersister(EntityManager em) {
        super(em);
    }


    public void deletePasswordHistoryOnUserAccount(long identUserAccount) {
        Query query = this.createDynamicQuery("DELETE PasswordHistory o WHERE o.userAccount.id = :identUserAccount").setParameter("identUserAccount", identUserAccount);
        query.executeUpdate();
    }

    public IFunction[] fetchAllOperations() {
        return (IFunction[])this.findAllAsArray(FunctionPO.class);
    }

    public IFunction[] updateOperations(Function[] operations) {
        List<IFunction> functionList = new ArrayList();
        Function[] var3 = operations;
        int var4 = operations.length;

        for(int var5 = 0; var5 < var4; ++var5) {
            Function function = var3[var5];
            FunctionPO functionPO = (FunctionPO)this.findByPrimaryKey(FunctionPO.class, function.getIdentFunction());
            if (functionPO.getAuthLevel().getIdentAuthLevel() != function.getAuthLevel().getIdentAuthLevel()) {
                AuthLevel authLevel = function.getAuthLevel();
                AuthLevelPO authLevelPO = new AuthLevelPO();
                authLevelPO.setIdentAuthLevel(authLevel.getIdentAuthLevel());
                authLevelPO.setAuthLevelName(authLevel.getAuthLevelName());
                functionPO.setAuthLevel(authLevelPO);
                functionPO = (FunctionPO)this.update(functionPO);
            }

            functionList.add(functionPO);
        }

        return (IFunction[])functionList.toArray(new IFunction[functionList.size()]);
    }

    public IAuthLevel[] getAuthLevels() {
        Query q = this.createNamedQuery("AuthLevel.fetchAllAuthLevels");
        return (IAuthLevel[])this.findByNamedQuery(q, AuthLevelPO.class);
    }

    public IAccessLevel[] getAccessLevels() {
        Query q = this.createNamedQuery("AccessLevel.fetchAllAccessLevels");
        return (IAccessLevel[])this.findByNamedQuery(q, AccessLevelPO.class);
    }

}

