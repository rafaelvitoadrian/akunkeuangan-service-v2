package com.vito.akunkeuangan.jpa.security;


import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

@Component
public class PermissionProfilePersister extends AbstractEntityJPAPersister<PermissionProfilePO> {

    public PermissionProfilePersister(EntityManager em) {
        super(em);
    }

    protected Class<PermissionProfilePO> getEntityClass() {
        return PermissionProfilePO.class;
    }
    @Transactional
    public PermissionProfilePO createPermissionProfile(PermissionProfilePO permissionProfile) {
        return (PermissionProfilePO)this.create(permissionProfile);
    }
    @Transactional
    public PermissionProfilePO updatePermissionProfile(PermissionProfilePO permissionProfile) {
        return (PermissionProfilePO)this.update(permissionProfile);
    }

    public PermissionProfilePO fetchPermissionProfileByIdent(long ident) {
        return (PermissionProfilePO)this.findById(ident);
    }

    public PermissionProfilePO fetchPermissionProfile(PermissionProfilePO permissionProfile) {
        return this.fetchPermissionProfileByIdent(permissionProfile.getIdentPermissionProfile());
    }

    public Optional<PermissionProfilePO> fetchPermissionProfileByNameAndOwner(String name, long identOwner) {
        TypedQuery<PermissionProfilePO> query = this.createNamedQuery("permissionProfile.findByNameAndOwner");
        query.setParameter("name", name);
        query.setParameter("owner", identOwner);
        List<PermissionProfilePO> result = this.asDynamicPersister().findByNamedQuery(query);
        return result.isEmpty() ? Optional.empty() : Optional.of((PermissionProfilePO)result.get(0));
    }

    public Optional<PermissionProfilePO> fetchPermissionProfileByUserAccountAndParticipant(long identUserAccount, long identParticipant) {
        TypedQuery<PermissionProfilePO> query = this.createNamedQuery("permissionProfile.findByUserAccountAndStakeHolder");
        query.setParameter("identUserAccount", identUserAccount);
        query.setParameter("identParticipant", identParticipant);
        List<PermissionProfilePO> profiles = this.asDynamicPersister().findByNamedQuery(query);
        return profiles.isEmpty() ? Optional.empty() : Optional.of((PermissionProfilePO)profiles.get(0));
    }

    public List<PermissionProfilePO> fetchPermissionProfilesByParticipant(long identParticipant) {
        TypedQuery<PermissionProfilePO> query = this.createNamedQuery("permissionProfile.findByParticipant");
        query.setParameter("identParticipant", identParticipant);
        return this.asDynamicPersister().findByNamedQuery(query);
    }

    public List<PermissionProfilePO> fetchPermissionProfilesByAgreement(long identStakeholderRelation) {
        TypedQuery<PermissionProfilePO> query = this.createNamedQuery("permissionProfile.findByAgreement");
        query.setParameter("identAgreement", identStakeholderRelation);
        return this.asDynamicPersister().findByNamedQuery(query);
    }

    public Optional<PermissionProfilePO> fetchIndvidualPermissionProfileByUserAccount(long identUserAccount) {
        TypedQuery<PermissionProfilePO> query = this.createNamedQuery("permissionProfile.findIndividualByUserAccount");
        query.setParameter("identUserAccount", identUserAccount);
        List<PermissionProfilePO> profiles = this.asDynamicPersister().findByNamedQuery(query);
        return profiles.isEmpty() ? Optional.empty() : Optional.of((PermissionProfilePO)profiles.get(0));
    }

    public List<PermissionProfilePO> fetchPermissionProfileByUserRole(long identUserRole) {
        TypedQuery<PermissionProfilePO> query = this.createNamedQuery("permissionProfile.findByUserRole");
        query.setParameter("identUserRole", identUserRole);
        return this.asDynamicPersister().findByNamedQuery(query);
    }
}

