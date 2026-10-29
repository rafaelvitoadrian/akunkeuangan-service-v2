package com.vito.akunkeuangan.jpa.akunkeuangan;

import com.vito.akunkeuangan.jpa.JPALifecycleEntityPersister;
import com.vito.akunkeuangan.jpa.user.UserPO;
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

    public AkunKeuanganPO[] fetchAkunKeuangans(String email) {
        TypedQuery<AkunKeuanganPO> query  = this.createNamedQuery(AkunKeuanganPO.FIND_ALL_BY_EMAIL);
        query.setParameter("email", email);
        List<AkunKeuanganPO> userAccounts = query.getResultList();
        return (AkunKeuanganPO[]) userAccounts.toArray(new AkunKeuanganPO[0]);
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
