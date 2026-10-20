package com.vito.akunkeuangan.jpa.security;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.Query;

import com.vito.akunkeuangan.common.util.AssertsValidator;
import com.vito.akunkeuangan.common.util.JpaUtil;
import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class UserRolePersister extends AbstractEntityJPAPersister<UserRolePO>  {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(UserRolePersister.class);

    public UserRolePersister(EntityManager em) {
        super(em);
    }


    protected Class<UserRolePO> getEntityClass() {
        return UserRolePO.class;
    }

    public UserRolePO update(UserRolePO userRole) {
        UserRolePO current = (UserRolePO)this.findByPrimaryKeyPure(userRole.getIdentUserRole());
        current.getFunctionsInRole_().stream().filter((urf) -> {
            return !userRole.hasFunction(urf);
        }).forEach((urf) -> {
            this.asDynamicPersister().remove(urf);
        });
        return (UserRolePO)super.update(userRole);
    }

    public List<UserRolePO> fetchUserRoles(String shortNamePattern) {
        String query = "SELECT o FROM UserRole o WHERE upper(o.shortname) LIKE upper(:shortnamePattern) AND o.internal = :internal";
        AssertsValidator.validateSearchString(shortNamePattern, "shortName");
        Query q = this.createDynamicQuery(query);
        q.setParameter("shortnamePattern", JpaUtil.makeLikeable(shortNamePattern));
        q.setParameter("internal", false);
        return this.findListByNamedQuery(q);
    }

    public List<UserRolePO> fetchPoAUserRoles() {
        String query = "SELECT o FROM UserRole o WHERE o.applicableForPOA = true";
        Query q = this.createDynamicQuery(query);
        return this.findListByNamedQuery(q);
    }

    public List<UserRolePO> fetchUserRoles() {
        String query = "SELECT o FROM UserRole o";
        Query q = this.createDynamicQuery(query);
        return this.findListByNamedQuery(q);
    }
}

