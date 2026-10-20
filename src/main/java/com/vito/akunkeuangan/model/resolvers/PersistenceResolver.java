package com.vito.akunkeuangan.model.resolvers;

import javax.inject.Inject;
import javax.validation.constraints.NotNull;

import com.vito.akunkeuangan.jpa.DynamicPersister;
import com.vito.akunkeuangan.model.Base;
import com.vito.akunkeuangan.util.ObjectHelper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

@Component
public class PersistenceResolver {
    public static final String CLASS_CANNOT_BE_NULL = "Class cannot be null";
    @Inject
    private DynamicPersister dynamicPersister;

    public PersistenceResolver() {
    }

    public <I> I resolve(Class<I> clazz, Base base) {
//        AssertsValidator.verify(clazz != null, "Class cannot be null");
        return base != null && base.getIdent() >= 1L ? this.dynamicPersister.findByPrimaryKey(clazz, base.getIdent()) : null;
    }

    public <I> I friendlyResolve(@NotNull Class<I> clazz, Base base) {
        return base != null && base.getIdent() >= 1L ? this.dynamicPersister.findByPrimaryKey(base.getIdent(), clazz) : null;
    }

    public <I> I resolveByStringId(Class<I> clazz, String id) {
//        AssertsValidator.verify(clazz != null, "Class cannot be null");
        return StringUtils.isBlank(id) ? null : this.dynamicPersister.findByStringId(id, clazz);
    }

    public <I> I resolveOrInstantiate(Class<I> clazz, long ident) {
//        AssertsValidator.verify(clazz != null, "Class cannot be null");
        return ident > 0L ? this.dynamicPersister.findByPrimaryKey(clazz, ident) : ObjectHelper.instantiate(clazz);
    }
}

