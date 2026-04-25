package com.vito.akunkeuangan.jpa.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.vito.akunkeuangan.jpa.JpaEntityType;
import lombok.Generated;
import org.hibernate.annotations.Immutable;

@Entity(
        name = "RevisionState"
)
@Immutable
@Table(
        name = "REVISIONSTATE",
        uniqueConstraints = {}
)
public class RevisionStatePO extends JpaEntityType implements IRevisionState {
    public RevisionStatePO(long identRevisionState) {
        this(identRevisionState, (String)null);
    }

    public RevisionStatePO(long id, String name) {
        super(id, name);
    }

    @Id
    @Column(
            name = "IDENT_REVISIONSTATE",
            nullable = false,
            precision = 15
    )
    public long getIdentRevisionState() {
        return this.getEntityIdent();
    }

    public void setIdentRevisionState(long ident) {
        this.setEntityIdent(ident);
    }

    @Column(
            name = "NAME",
            unique = true,
            nullable = false,
            length = 40
    )
    public String getName() {
        return super.getName();
    }

    @Transient
    public boolean isReady() {
        return 1L == this.getIdentRevisionState();
    }

    @Transient
    public boolean isPending() {
        return 8L == this.getIdentRevisionState();
    }

    @Transient
    public boolean isRejected() {
        return 4L == this.getIdentRevisionState();
    }

    @Transient
    public boolean isDeleted() {
        return 6L == this.getIdentRevisionState();
    }

    @Transient
    public boolean isValidationFailed() {
        return 3L == this.getIdentRevisionState();
    }

    @Transient
    public boolean isAwaitingApproval() {
        return 2L == this.getIdentRevisionState();
    }

    @Transient
    public boolean isError() {
        return 7L == this.getIdentRevisionState();
    }

    @Generated
    public static RevisionStatePOBuilder builder() {
        return new RevisionStatePOBuilder();
    }

    @Generated
    public RevisionStatePO() {
    }

    @Generated
    public static class RevisionStatePOBuilder {
        @Generated
        private long id;
        @Generated
        private String name;

        @Generated
        RevisionStatePOBuilder() {
        }

        @Generated
        public RevisionStatePOBuilder id(long id) {
            this.id = id;
            return this;
        }

        @Generated
        public RevisionStatePOBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public RevisionStatePO build() {
            return new RevisionStatePO(this.id, this.name);
        }

        @Generated
        public String toString() {
            return "RevisionStatePO.RevisionStatePOBuilder(id=" + this.id + ", name=" + this.name + ")";
        }
    }
}
