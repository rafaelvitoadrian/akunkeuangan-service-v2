package com.vito.akunkeuangan.convert.transaksikeuangan;

import com.vito.akunkeuangan.jpa.cateogry.CategoryPersister;
import com.vito.akunkeuangan.jpa.transaksikeuangan.TransaksiKeuanganPO;
import com.vito.akunkeuangan.model.transaksikeuangan.TransaksiKeuangan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TransaksiKeuanganConverter {
    @Autowired
    private CategoryPersister categoryPersister;

    public TransaksiKeuanganPO convert(TransaksiKeuangan request) {
        TransaksiKeuanganPO result = new TransaksiKeuanganPO();
        result.setId(request.getIdent());
        result.setName(request.getName());
        result.setDescription(request.getDescription());
        result.setIdAkunKeuangan(request.getIdAkunKeuangan());
        result.setJenis(request.getJenis());
        result.setNominal(request.getNominal());
        result.setTransactionDate(request.getTransactionDate());
        result.setCreatedDate(request.getCreatedDate());
        result.setUpdatedDate(request.getUpdatedDate());
        result.setExternalreference(request.getExternalreference());
        result.setInternalreference(request.getInternalreference());
        if (request.getCategory() != null) {
            long id = request.getCategory().getIdent();
            if (id <= 0L) throw new IllegalArgumentException("ID kategori transaksi harus diisi");
            result.setCategory(categoryPersister.findByPrimaryKey(id));
        }
        return result;
    }
}
