package com.vito.akunkeuangan.jpa;

import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.util.NaturalKeyBuilder;
import lombok.Generated;

public abstract class JpaEntityType extends EntityObject {

    private String name;

    public JpaEntityType(long id, String name) {
        super(id);
        this.name = name;
    }

    public Object naturalKey() {
        return NaturalKeyBuilder.aNaturalKey().withObject(this.name).build();
    }

    @Generated
    public JpaEntityType() {
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }
}

