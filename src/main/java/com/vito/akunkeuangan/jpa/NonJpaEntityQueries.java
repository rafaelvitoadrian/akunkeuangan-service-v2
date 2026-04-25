package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.jpa.system.EntityObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.util.Optional;
@Component
public class NonJpaEntityQueries implements IEntityQueries {
    @Autowired
    private DynamicPersister dynamicPersister;

    public NonJpaEntityQueries() {
    }

    public boolean isValidFor(Class<? extends EntityObject> clazz) {
        return !this.dynamicPersister.isValidFor(clazz);
    }

    public boolean isAttached(Object obj) {
        return false;
    }

    public boolean isEntity(Object srcObject) {
        return false;
    }

    public Optional<IDynamicPersister> getPersister() {
        return Optional.empty();
    }
}
