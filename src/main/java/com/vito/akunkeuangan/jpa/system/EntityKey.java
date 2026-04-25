package com.vito.akunkeuangan.jpa.system;

import lombok.Generated;

public final class EntityKey {
    private final long id;
    private final Class<? extends EntityObject> clazz;

    public static EntityKey of(EntityObject entity) {
        return new EntityKey(entity.getEntityIdent(), entity.getClass());
    }

    @Generated
    public EntityKey(long id, Class<? extends EntityObject> clazz) {
        this.id = id;
        this.clazz = clazz;
    }

    @Generated
    public long getId() {
        return this.id;
    }

    @Generated
    public Class<? extends EntityObject> getClazz() {
        return this.clazz;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof EntityKey)) {
            return false;
        } else {
            EntityKey other = (EntityKey)o;
            if (this.getId() != other.getId()) {
                return false;
            } else {
                Object this$clazz = this.getClazz();
                Object other$clazz = other.getClazz();
                if (this$clazz == null) {
                    if (other$clazz != null) {
                        return false;
                    }
                } else if (!this$clazz.equals(other$clazz)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        long $id = this.getId();
        result = result * 59 + (int)($id >>> 32 ^ $id);
        Object $clazz = this.getClazz();
        result = result * 59 + ($clazz == null ? 43 : $clazz.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        long var10000 = this.getId();
        return "EntityKey(id=" + var10000 + ", clazz=" + this.getClazz() + ")";
    }
}
