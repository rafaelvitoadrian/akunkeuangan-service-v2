package com.vito.akunkeuangan.convert.category;

import com.vito.akunkeuangan.jpa.akunkeuangan.AkunKeuanganPersister;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.model.category.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoryConverter {
    @Autowired
    private AkunKeuanganPersister akunKeuanganPersister;

    public CategoryPO convert(Category request) {
        CategoryPO result = new CategoryPO();
        result.setId(request.getIdent());
        result.setCategory_name(request.getCategory_name());
        result.setCategory_type(request.getCategory_type());
        result.setCreatedDate(request.getCreatedDate());
        result.setUpdatedDate(request.getUpdatedDate());
        if (request.getAkunKeuangan() != null) {
            long id = request.getAkunKeuangan().getIdent();
            // Legacy requests used { akunKeuangan: { id: ... } }.
            if (id <= 0L) throw new IllegalArgumentException("ID akun kategori harus diisi");
            result.setAkunKeuangan(akunKeuanganPersister.findByPrimaryKey(id));
        }
        return result;
    }
}
