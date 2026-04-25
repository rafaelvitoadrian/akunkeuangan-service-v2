package com.vito.akunkeuangan.service.transaksikeuangan.listener;

import com.google.common.collect.ImmutableSet;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;

public class SettlementInstructionToDistributionMapper {
    private static final ImmutableSet<Long> SEPARATE_THREAD_TRANSACTION_TYPES = ImmutableSet.of(6L, 48L);
    private final int distributionSize;

    public SettlementInstructionToDistributionMapper(int distributionSize) {
        this.distributionSize = distributionSize;
    }

    public int map(TransaksiKeuanganPO si) {
        return   (int)(si.getId() % (long)(this.distributionSize - 1));
    }

    private boolean shouldUseSeparateThread(TransaksiKeuanganPO si) {
        return SEPARATE_THREAD_TRANSACTION_TYPES.contains(si.getCategory().getId());
    }
}

