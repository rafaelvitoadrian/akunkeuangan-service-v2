package com.vito.akunkeuangan.service.akunkeuangan;

import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPO;
import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.kernel.validation.Validate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AkunKeuanganService {
    @Autowired
    private AkunKeuanganPersister akunKeuanganPersister;
    @Transactional
    public AkunKeuanganPO createAkun(@Validate({AkunKeuanganCreatePreValidator.class}) AkunKeuanganPO akunKeuanganPO){
        return akunKeuanganPersister.createAkunKeuangan(akunKeuanganPO);
    }
}
