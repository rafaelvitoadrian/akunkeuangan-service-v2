package com.vito.akunkeuangan.jpa.replication;

import com.vito.akunkeuangan.jpa.system.EntityObject;
import com.vito.akunkeuangan.persistence.crud.Crud;
import lombok.Generated;

public final class BusinessEntityReplicationRequest {
    private final long id;
    private final Class<? extends EntityObject> entityClass;
    private final Crud action;

    @Generated
    BusinessEntityReplicationRequest(long id, Class<? extends EntityObject> entityClass, Crud action) {
        this.id = id;
        this.entityClass = entityClass;
        this.action = action;
    }

    @Generated
    public static BusinessEntityReplicationRequestBuilder builder() {
        return new BusinessEntityReplicationRequestBuilder();
    }

    @Generated
    public long getId() {
        return this.id;
    }

    @Generated
    public Class<? extends EntityObject> getEntityClass() {
        return this.entityClass;
    }

    @Generated
    public Crud getAction() {
        return this.action;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof BusinessEntityReplicationRequest)) {
            return false;
        } else {
            BusinessEntityReplicationRequest other = (BusinessEntityReplicationRequest)o;
            if (this.getId() != other.getId()) {
                return false;
            } else {
                Object this$entityClass = this.getEntityClass();
                Object other$entityClass = other.getEntityClass();
                if (this$entityClass == null) {
                    if (other$entityClass != null) {
                        return false;
                    }
                } else if (!this$entityClass.equals(other$entityClass)) {
                    return false;
                }

                Object this$action = this.getAction();
                Object other$action = other.getAction();
                if (this$action == null) {
                    if (other$action != null) {
                        return false;
                    }
                } else if (!this$action.equals(other$action)) {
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
        Object $entityClass = this.getEntityClass();
        result = result * 59 + ($entityClass == null ? 43 : $entityClass.hashCode());
        Object $action = this.getAction();
        result = result * 59 + ($action == null ? 43 : $action.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        long var10000 = this.getId();
        return "BusinessEntityReplicationRequest(id=" + var10000 + ", entityClass=" + this.getEntityClass() + ", action=" + this.getAction() + ")";
    }

    @Generated
    public static class BusinessEntityReplicationRequestBuilder {
        @Generated
        private long id;
        @Generated
        private Class<? extends EntityObject> entityClass;
        @Generated
        private Crud action;

        @Generated
        BusinessEntityReplicationRequestBuilder() {
        }

        @Generated
        public BusinessEntityReplicationRequestBuilder id(long id) {
            this.id = id;
            return this;
        }

        @Generated
        public BusinessEntityReplicationRequestBuilder entityClass(Class<? extends EntityObject> entityClass) {
            this.entityClass = entityClass;
            return this;
        }

        @Generated
        public BusinessEntityReplicationRequestBuilder action(Crud action) {
            this.action = action;
            return this;
        }

        @Generated
        public BusinessEntityReplicationRequest build() {
            return new BusinessEntityReplicationRequest(this.id, this.entityClass, this.action);
        }

        @Generated
        public String toString() {
            return "BusinessEntityReplicationRequest.BusinessEntityReplicationRequestBuilder(id=" + this.id + ", entityClass=" + this.entityClass + ", action=" + this.action + ")";
        }
    }
}

