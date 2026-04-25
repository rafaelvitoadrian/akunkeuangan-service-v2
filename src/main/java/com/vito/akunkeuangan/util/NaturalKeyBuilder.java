package com.vito.akunkeuangan.util;

import com.vito.akunkeuangan.jpa.system.EntityObject;
import lombok.Generated;

import java.time.temporal.Temporal;

public class NaturalKeyBuilder {
    private final StringBuilderWithSeparator builder = new StringBuilderWithSeparator(",");

    public static NaturalKeyBuilder aNaturalKey() {
        return new NaturalKeyBuilder();
    }

    public NaturalKeyBuilder withEntity(EntityObject entityObject) {
        if (entityObject != null) {
            this.builder.append(entityObject.identity());
        }

        return this;
    }

    public NaturalKeyBuilder withObject(Object value) {
        if (value != null) {
            this.builder.append(value);
        }

        return this;
    }

    public NaturalKeyBuilder withTemporal(Temporal date) {
        if (date != null) {
            this.builder.append(date);
        }

        return this;
    }

    public String build() {
        return this.builder.toString();
    }

    @Generated
    private NaturalKeyBuilder() {
    }
}
