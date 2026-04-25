package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.jpa.system.EntityObject;

public abstract class JpaEntity extends EntityObject {
    protected JpaEntity() {
    }

    protected JpaEntity(long ident) {
        super(ident);
    }
}
