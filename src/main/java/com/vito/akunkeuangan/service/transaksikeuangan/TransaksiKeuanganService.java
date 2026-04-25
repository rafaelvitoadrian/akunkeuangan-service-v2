package com.vito.akunkeuangan.service.transaksikeuangan;

import com.vito.akunkeuangan.controller.IntegrationController;
import com.vito.akunkeuangan.model.integration.settlementinstruction.SettlementInstruction;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPersister;
import com.vito.akunkeuangan.persistence.commit.TransactionObserver;
import com.vito.akunkeuangan.service.AbstractService;
import com.vito.akunkeuangan.util.DateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;
import java.util.Set;

@Service
public class TransaksiKeuanganService extends AbstractService {
    private static final Logger log = LoggerFactory.getLogger(TransaksiKeuanganService.class);
    @Autowired
    private TransaksiKeuanganPersister transaksiKeuanganPersister;
    @Autowired
    private IntegrationController integrationController;
    @Autowired
    protected TransactionObserver transactionObserver;
    private static final Set<String> IMMUTABLE_UPDATE_TRANSAKSI = Set.of(
            "id",
            "createdDate",
            "updatedDate",
            "externalreference",
            "internalreference"
    );
    public List<TransaksiKeuanganPO> fetchTransaksiKeuanganByIdAkun(Long identAkunKeuangan, Principal principal){
        return transaksiKeuanganPersister.fetchTransaksiByAkun(identAkunKeuangan,principal.getName());
    }

    public TransaksiKeuanganPO fetchTransaksiKeuanganByIdTransaksi(Long identAkunKeuangan,
                                                    Long identTransaksi, Principal principal){
        return transaksiKeuanganPersister.fetchTransaksiById(identAkunKeuangan,identTransaksi,principal.getName());
    }

    public TransaksiKeuanganPO createTransaksi(TransaksiKeuanganPO transaksiKeuanganPO){
        TransaksiKeuanganPO resultTransaksiKeuanganPO = transaksiKeuanganPersister.create(transaksiKeuanganPO);
        this.transactionObserver.register(new TKSIUpdateHandler.TKSIUpdateCommitAction(List.of(transaksiKeuanganPO)));
        return resultTransaksiKeuanganPO;
    }

    public TransaksiKeuanganPO updateTransaksi(TransaksiKeuanganPO transaksiKeuanganPO){
        TransaksiKeuanganPO stored = this.transaksiKeuanganPersister.findById(transaksiKeuanganPO.getId());
        this.compareAndApply(stored,transaksiKeuanganPO,IMMUTABLE_UPDATE_TRANSAKSI);
        stored.setUpdatedDate(DateUtil.convertToSqlTimestamp(DateUtil.getTime()));
        return transaksiKeuanganPersister.update(transaksiKeuanganPO);
    }
}
