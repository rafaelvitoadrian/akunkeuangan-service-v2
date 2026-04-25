package com.vito.akunkeuangan.jpa.akunkeuangan;

import com.vito.akunkeuangan.jpa.JPALifecycleEntityPersister;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

@Component
public class AkunKeuanganPersister extends JPALifecycleEntityPersister<AkunKeuanganPO> {

    public AkunKeuanganPersister(EntityManager em) {
        super(em);
    }

    @Override
    protected String addFilterQuery(String var1) {
        return null;
    }

    @Override
    protected Class<AkunKeuanganPO> getEntityClass() {
        return AkunKeuanganPO.class;
    }
    @Transactional
    public AkunKeuanganPO createAkunKeuangan(AkunKeuanganPO akunKeuanganPO) {
        return (AkunKeuanganPO)this.createMasterAndRevision(akunKeuanganPO);
    }
    @Transactional
    public AkunKeuanganPO updateAkunKeuangan(AkunKeuanganPO akunKeuanganPO) {
        this.updateLifecycled(akunKeuanganPO);
        return (AkunKeuanganPO)this.findById(akunKeuanganPO.getEntityIdent());
    }

    public AkunKeuanganPO fetchAkunKeuangan(long identkunKeuangan) {
        return (AkunKeuanganPO)this.findById(identkunKeuangan);
    }

    public List<AkunKeuanganPO> fetchAkunKeuangans(String email) {
        TypedQuery<AkunKeuanganPO> q  = this.createNamedQuery(AkunKeuanganPO.FIND_ALL_BY_EMAIL);
        q.setParameter("email", email);
        return q.getResultList();
    }

    public AkunKeuanganPO fetchAkunKeuangansByAccountIdentifiers(String accountNumber) {
        String ql = "SELECT o FROM AkunKeuangan o WHERE o.accountNumber = :accountNumber AND o.identMaster is null";
        TypedQuery<AkunKeuanganPO> query = this.createFilteredQuery(ql).setParameter("accountNumber", accountNumber);
        return (AkunKeuanganPO)this.findSingleResult(query);
    }

    public List<AkunKeuanganPO> fetchAkunKeuangansByAccountNumber(String accountNumber) {
        String ql = "SELECT o FROM AkunKeuangan o WHERE o.accountNumber = :accountNumber AND o.identMaster is null";
        TypedQuery<AkunKeuanganPO> query = this.createFilteredQuery(ql).setParameter("accountNumber", accountNumber);
        return query.getResultList();
    }
}
