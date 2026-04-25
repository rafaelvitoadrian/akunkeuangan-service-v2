package com.vito.akunkeuangan.jpa;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javax.inject.Inject;

import com.vito.akun.xemp.generated.base.XempMessage;
import com.vito.akunkeuangan.jpa.system.EntityKey;
import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.messaging.incoming.XempMessageObserver;
import com.vito.akunkeuangan.util.StreamUtils;
import lombok.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JpaEntityResolver {
    private List<IDynamicPersister> allDynamicPersisters = new ArrayList();
    private NonJpaEntityQueries nonJpaDynamicPersister;

    public JpaEntityResolver(List<IDynamicPersister> observerBeans,NonJpaEntityQueries nonJpaDynamicPersister) {
        this.allDynamicPersisters = (List) StreamUtils.streamOf(observerBeans).collect(Collectors.toList());
        this.nonJpaDynamicPersister = nonJpaDynamicPersister;
    }

    public void withDynamicPersisterForEntity(EntityObject obj, Consumer<IDynamicPersister> dynamicPersisterConsumer) {
        IEntityQueries dynamicPersister = this.getDynamicPersister(obj);
        dynamicPersister.getPersister().ifPresent(dynamicPersisterConsumer);
    }

    public IEntityQueries getDynamicPersister(EntityObject obj) {
        return this.allDynamicPersisters.stream()
                .filter(p -> p.isValidFor(obj.getClass()))
                .map(p -> (IEntityQueries) p)
                .findFirst()
                .orElse(this.nonJpaDynamicPersister);
    }
    public static EntityObject attachWithPersister(EntityObject obj, IDynamicPersister dynamicPersister) {
        if (obj != null && obj.hasIdent()) {
            return dynamicPersister.isAttached(obj) ? obj : (EntityObject)dynamicPersister.getPersister().map((actions) -> {
                return (EntityObject)actions.findByPrimaryKey(obj.getEntityIdent(), obj.getClass());
            }).orElseThrow(() -> {
                EntityKey var10002 = EntityKey.of(obj);
                return new IllegalStateException("Failed to resolve jpa entity of object:" + var10002 + " Persister:" + dynamicPersister.getClass().getSimpleName());
            });
        } else {
            return obj;
        }
    }

}
