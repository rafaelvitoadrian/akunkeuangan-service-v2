package com.vito.akunkeuangan.jpa.system;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;
import java.util.function.Predicate;

public abstract class EntityObject implements Auditable, Serializable {
    public static final long DEFAULT_ID = 0L;
    private long ident = 0L;

    protected EntityObject() {
        this.ident = 0L;
    }

    protected EntityObject(long ident) {
        this.setEntityIdent(ident);
    }

    public boolean hasIdent() {
        return 0L != this.ident;
    }

    public long getEntityIdent() {
        return this.ident;
    }

    public void setEntityIdent(long id) {
        this.ident = id < 0L ? 0L : id;
    }

    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE, false);
    }

    public int hashCode() {
        Object identity = this.identity();
        return identity != null ? identity.hashCode() : super.hashCode();
    }

    public boolean equals(Object other) {
        if (other == null) {
            return false;
        } else if (this == other) {
            return true;
        } else {
            return !(other instanceof EntityObject) ? false : this.identity().equals(((EntityObject)other).identity());
        }
    }

    public Object identity() {
        return this.hasIdent() ? this.getEntityIdent() : this.naturalKey();
    }

    public abstract Object naturalKey();

    public static Predicate<EntityObject> byNaturalKey(EntityObject objectWithNaturalKeyToFind) {
        return (obj) -> {
            return objectWithNaturalKeyToFind.naturalKey().equals(obj.naturalKey());
        };
    }

    public static boolean isValidId(Long id) {
        return id != null && id > 0L;
    }
}