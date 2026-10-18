package com.vito.akunkeuangan.jpa.transaksikeuangan;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/** JMS snapshot containing only the scalar values used by SIUpdateWorker; not a JPA entity. */
public final class SIUpdateNotification implements Serializable {
    private static final long serialVersionUID = 1L;

    private final long id;
    private final Long idAkunKeuangan;
    private final String internalreference;
    private final BigDecimal nominal;
    private final String transactionDate;

    private SIUpdateNotification(TransaksiKeuanganPO entry) {
        this.id = entry.getId();
        this.idAkunKeuangan = entry.getIdAkunKeuangan();
        this.internalreference = entry.getInternalreference();
        this.nominal = entry.getNominal();
        Timestamp date = entry.getTransactionDate();
        this.transactionDate = date == null ? null : date.toString();
    }

    public static SIUpdateNotification from(TransaksiKeuanganPO entry) {
        return new SIUpdateNotification(entry);
    }

    public TransaksiKeuanganPO toTransaction() {
        TransaksiKeuanganPO entry = new TransaksiKeuanganPO();
        entry.setId(id);
        entry.setIdAkunKeuangan(idAkunKeuangan);
        entry.setInternalreference(internalreference);
        entry.setNominal(nominal);
        entry.setTransactionDate(transactionDate == null ? null : Timestamp.valueOf(transactionDate));
        return entry;
    }
}
