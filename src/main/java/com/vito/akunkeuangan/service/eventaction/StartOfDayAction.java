package com.vito.akunkeuangan.service.eventaction;

import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPersister;
import com.vito.akunkeuangan.operation.domain.dailyschedule.DailyScheduleEventData;
import com.vito.akunkeuangan.operation.domain.dailyschedule.eventexecution.EventExecution;
import com.vito.akunkeuangan.persistence.commit.TransactionObserver;
import com.vito.akunkeuangan.service.transaksikeuangan.TKSIUpdateHandler;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.List;

@Component("StartOfDay")
public class StartOfDayAction implements EventExecution {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(DownTimeAction.class);
    @Autowired
    private TransaksiKeuanganPersister transaksiKeuanganPersister;
    @Autowired
    protected TransactionObserver transactionObserver;
    public StartOfDayAction() {
    }

    public void execute(DailyScheduleEventData eventData) {
        log.info("Starting StartOfDay.");
        List<TransaksiKeuanganPO> transaksiKeuanganPOList =
                this.transaksiKeuanganPersister.fetchTransaksiKeuanganNotInSettlementEnggine();

        int processedBatches = 0;
        int totalBatches = transaksiKeuanganPOList.size();

        Iterator var9 = transaksiKeuanganPOList.iterator();

        while(var9.hasNext()) {
            TransaksiKeuanganPO transaksiKeuanganPO = (TransaksiKeuanganPO) var9.next();
            log.info("Start resend transaksi batch for: [" + transaksiKeuanganPO.getInternalreference() + "], [" + transaksiKeuanganPO.getTransactionDate().toString() + "]");
            ++processedBatches;
            this.transactionObserver.register(new TKSIUpdateHandler.TKSIUpdateCommitAction(List.of(transaksiKeuanganPO)));
            log.info("Processed {} batches out of {}", processedBatches, totalBatches);
        }
    }
}
