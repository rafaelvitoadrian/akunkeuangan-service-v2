package com.vito.akunkeuangan.service.category;

import com.vito.akunkeuangan.jpa.cateogry.CategoryPO;
import com.vito.akunkeuangan.jpa.cateogry.CategoryPersister;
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
public class CategoryService extends AbstractService {
    private static final Logger log = LoggerFactory.getLogger(CategoryService.class);
    @Autowired
    private CategoryPersister categoryPersister;
    private static final Set<String> IMMUTABLE_UPDATE = Set.of(
            "id",
            "createdDate",
            "updatedDate"
    );
    public List<CategoryPO> fetchCategoryAkunKeuangan(Long identAkunKeuangan, Principal principal){
        return categoryPersister.fetchCategoryAkunKeuangan(identAkunKeuangan,principal.getName());
    }

    public CategoryPO fetchCategoryAkunKeuanganById(Long identAkunKeuangan,
                                                          Long identCateogry, Principal principal){
        return categoryPersister.fetchCategoryAkunKeuanganById(identAkunKeuangan,principal.getName(),identCateogry);
    }

    public CategoryPO createCategory(CategoryPO categoryPO){
        return categoryPersister.create(categoryPO);
    }

    public CategoryPO updateCategory(CategoryPO categoryPO){
        CategoryPO stored = this.categoryPersister.findById(categoryPO.getId());
        this.compareAndApply(stored,categoryPO,IMMUTABLE_UPDATE);
        stored.setUpdatedDate(DateUtil.convertToSqlTimestamp(DateUtil.getTime()));
        return categoryPersister.update(categoryPO);
    }
}
