package com.vito.akunkeuangan.convert.akunkeuangan;

import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.convert.LifecycleEntityConverter;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.model.akunkeuangan.AkunKeuangan;
import com.vito.akunkeuangan.server.context.ExecutingContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Objects;

@Component
public class AkunKeuanganConverter {

    @Autowired
    private LifecycleEntityConverter lifecycleEntityConverter;

    @Autowired
    private AkunKeuanganPersister akunKeuanganPersister;


    public AkunKeuanganConverter() {
    }

    public AkunKeuanganPO convert(AkunKeuangan akunKeuangan) {
        AkunKeuanganPO akunKeuanganPO = this.convertAkunKeuangan(akunKeuangan);
        return akunKeuanganPO;
    }

    private AkunKeuanganPO convertAkunKeuangan(AkunKeuangan akunKeuangan) {
        AkunKeuanganPO akunKeuanganPO =
                (AkunKeuanganPO)this.lifecycleEntityConverter.mergeWithPersistentOrNew(AkunKeuanganPO.class, akunKeuangan, this.akunKeuanganPersister);
        akunKeuanganPO.setAccountNumber(akunKeuangan.getAccountNumber());
        akunKeuanganPO.setDescription(akunKeuangan.getDescription());
        if (ExecutingContext.get() != null){
            akunKeuanganPO.setIdUser(Objects.requireNonNull(ExecutingContext.get()).effectiveUserIdent());
        }else{
            akunKeuanganPO.setIdUser(akunKeuangan.getIdUser());
        }
        akunKeuanganPO.setName(akunKeuangan.getName());
        akunKeuanganPO.setSaldo(BigDecimal.ZERO);
        return akunKeuanganPO;
    }

    public AkunKeuanganPO resolveAccountNumber(AkunKeuanganPO akunKeuanganPO){
        AkunKeuanganPO stored = akunKeuanganPersister.findById(akunKeuanganPO.getIdent());
        akunKeuanganPO.setAccountNumber(stored.getAccountNumber());
        return akunKeuanganPO;
    }
}
