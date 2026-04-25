package com.vito.akunkeuangan.jpa;

public abstract class EditableJpaEntity extends JpaEntity {
    protected EditableJpaEntity() {
    }

    protected EditableJpaEntity(long ident) {
        super(ident);
    }
}
