package com.vito.akunkeuangan.jpa.cateogry;

import com.vito.akunkeuangan.jpa.AbstractEntityJPAPersister;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;
@Component
public class CategoryPersister extends AbstractEntityJPAPersister<CategoryPO> {
    public CategoryPersister(EntityManager em) {
        super(em);
    }

    @Override
    protected Class<CategoryPO> getEntityClass() {
        return CategoryPO.class;
    }

    public List<CategoryPO> fetchCategoryAkunKeuangan(long identAkun, String email) {
        TypedQuery<CategoryPO> query = this.createNamedQuery(CategoryPO.FIND_CATEGORY_BY_AKUN);
        query.setParameter("email", email);
        query.setParameter("idAkunKeuangan", identAkun);
        return query.getResultList();
    }

    public List<CategoryPO> findCategoryKeuanganByAkunKeuanganBypass(Long id) {
        TypedQuery<CategoryPO> query = this.createNamedQuery(CategoryPO.FIND_CATEGORY_BY_AKUN_BYPASS);
        query.setParameter("idAkunKeuangan", id);
        return query.getResultList();
    }

    public CategoryPO fetchCategoryAkunKeuanganById(long identAkun, String email, long identCategory) {
        TypedQuery<CategoryPO> query = this.createNamedQuery(CategoryPO.FIND_CATEGORY_BY_ID);
        query.setParameter("email", email);
        query.setParameter("idAkunKeuangan", identAkun);
        query.setParameter("idC", identCategory);
        return query.getSingleResult();
    }
    @Transactional
    public CategoryPO create(CategoryPO entity) {
        return (CategoryPO)super.create(entity);
    }
    @Transactional
    public CategoryPO update(CategoryPO entity) {
        return (CategoryPO)super.update(entity);
    }

}
