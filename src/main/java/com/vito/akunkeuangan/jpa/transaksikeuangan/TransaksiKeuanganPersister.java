package com.vito.akunkeuangan.jpa.transaksikeuangan;

import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.util.List;

@Component
public class TransaksiKeuanganPersister extends AbstractEntityJPAPersister<TransaksiKeuanganPO> {
    public TransaksiKeuanganPersister(EntityManager em) {
        super(em);
    }

    @Override
    protected Class<TransaksiKeuanganPO> getEntityClass() {
        return TransaksiKeuanganPO.class;
    }

    public List<TransaksiKeuanganPO> fetchTransaksiByAkun(long identAkun, String email) {
        TypedQuery<TransaksiKeuanganPO> query = this.createNamedQuery(TransaksiKeuanganPO.FIND_TRANSAKSI_BY_AKUN);
        query.setParameter("email", email);
        query.setParameter("idAkunKeuangan", identAkun);
        return query.getResultList();
    }

    public TransaksiKeuanganPO fetchTransaksiById(long identAkun,long identTransaksi, String email) {
        TypedQuery<TransaksiKeuanganPO> query = this.createNamedQuery(TransaksiKeuanganPO.FIND_TRANSAKSI_BY_ID);
        query.setParameter("email", email);
        query.setParameter("idAkunKeuangan", identAkun);
        query.setParameter("idTr", identTransaksi);
        return query.getSingleResult();
    }

    @Transactional
    public TransaksiKeuanganPO create(TransaksiKeuanganPO entity) {
        return (TransaksiKeuanganPO)super.create(entity);
    }
    @Transactional
    public TransaksiKeuanganPO update(TransaksiKeuanganPO entity) {
        return (TransaksiKeuanganPO)super.update(entity);
    }

    public List<TransaksiKeuanganPO> fetchTransaksiKeuanganNotInSettlementEnggine() {
        Query query = this.getEntityManager().createNativeQuery("select * from transaksikeuangan where " +
                "internalreference is not null and internalreference not in (select INSTRUCTIONREFERENCE from " +
                "csv_settlementinstruction_akunkeuangan)",TransaksiKeuanganPO.class);
        return query.getResultList();
    }
}
