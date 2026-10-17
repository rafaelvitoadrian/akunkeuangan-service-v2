package com.vito.akunkeuangan.model.system;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.vito.akunkeuangan.audit.model.User;
import com.vito.akunkeuangan.model.users.Users;
import lombok.Generated;

public class LifecycleEntity implements Serializable {
    private long identEntity;
    private Long identMaster;
    private Long identRevision;
    private LocalDateTime revisionEffectiveFrom;
    private LocalDateTime revisionEffectiveTo;
    private LocalDate requestedActivationDate;
    private ActivationType activationType;
    private Users lastUpdateUser;
    private LocalDateTime lastUpdateTime;
    private RevisionState revisionState;
    private String workflowStatus;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    public void setLastUpdateTime(LocalDateTime lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }
    public void setLastUpdateUser(Users lastUpdateUser) {
        this.lastUpdateUser = lastUpdateUser;
    }

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    public void setRevisionEffectiveFrom(LocalDateTime revisionEffectiveFrom) {
        this.revisionEffectiveFrom = revisionEffectiveFrom;
    }

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    public void setRevisionEffectiveTo(LocalDateTime revisionEffectiveTo) {
        this.revisionEffectiveTo = revisionEffectiveTo;
    }

    @JsonFormat(pattern = "yyyy-MM-dd")
    public void setRequestedActivationDate(LocalDate requestedActivationDate) {
        this.requestedActivationDate = requestedActivationDate;
    }
    @Generated
    public Users getLastUpdateUser() {
        return this.lastUpdateUser;
    }

    @Generated
    public static LifecycleEntityBuilder builder() {
        return new LifecycleEntityBuilder();
    }

    @Generated
    public long getIdentEntity() {
        return this.identEntity;
    }

    @Generated
    public Long getIdentMaster() {
        return this.identMaster;
    }

    @Generated
    public Long getIdentRevision() {
        return this.identRevision;
    }

    @Generated
    public LocalDateTime getRevisionEffectiveFrom() {
        return this.revisionEffectiveFrom;
    }

    @Generated
    public LocalDateTime getRevisionEffectiveTo() {
        return this.revisionEffectiveTo;
    }

    @Generated
    public LocalDate getRequestedActivationDate() {
        return this.requestedActivationDate;
    }

    @Generated
    public ActivationType getActivationType() {
        return this.activationType;
    }

//    @Generated
//    public UserAccountBase getLastUpdateUser() {
//        return this.lastUpdateUser;
//    }

    @Generated
    public LocalDateTime getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    @Generated
    public RevisionState getRevisionState() {
        return this.revisionState;
    }

    @Generated
    public String getWorkflowStatus() {
        return this.workflowStatus;
    }

    @Generated
    public void setIdentEntity(long identEntity) {
        this.identEntity = identEntity;
    }

    @Generated
    public void setIdentMaster(Long identMaster) {
        this.identMaster = identMaster;
    }

    @Generated
    public void setIdentRevision(Long identRevision) {
        this.identRevision = identRevision;
    }

    @Generated
    public void setActivationType(ActivationType activationType) {
        this.activationType = activationType;
    }

    @Generated
    public void setRevisionState(RevisionState revisionState) {
        this.revisionState = revisionState;
    }

    @Generated
    public void setWorkflowStatus(String workflowStatus) {
        this.workflowStatus = workflowStatus;
    }

    @Generated
    public LifecycleEntity() {
    }

    @Generated
    public LifecycleEntity(long identEntity, Long identMaster, Long identRevision, LocalDateTime revisionEffectiveFrom, LocalDateTime revisionEffectiveTo, LocalDate requestedActivationDate, ActivationType activationType, LocalDateTime lastUpdateTime, RevisionState revisionState, String workflowStatus) {
        this.identEntity = identEntity;
        this.identMaster = identMaster;
        this.identRevision = identRevision;
        this.revisionEffectiveFrom = revisionEffectiveFrom;
        this.revisionEffectiveTo = revisionEffectiveTo;
        this.requestedActivationDate = requestedActivationDate;
        this.activationType = activationType;
        this.lastUpdateTime = lastUpdateTime;
        this.revisionState = revisionState;
        this.workflowStatus = workflowStatus;
    }

    @Generated
    public static class LifecycleEntityBuilder {
        @Generated
        private long identEntity;
        @Generated
        private Long identMaster;
        @Generated
        private Long identRevision;
        @Generated
        private LocalDateTime revisionEffectiveFrom;
        @Generated
        private LocalDateTime revisionEffectiveTo;
        @Generated
        private LocalDate requestedActivationDate;
        @Generated
        private ActivationType activationType;
//        @Generated
//        private UserAccountBase lastUpdateUser;
        @Generated
        private LocalDateTime lastUpdateTime;
        @Generated
        private RevisionState revisionState;
        @Generated
        private String workflowStatus;

        @Generated
        LifecycleEntityBuilder() {
        }

        @Generated
        public LifecycleEntityBuilder identEntity(long identEntity) {
            this.identEntity = identEntity;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder identMaster(Long identMaster) {
            this.identMaster = identMaster;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder identRevision(Long identRevision) {
            this.identRevision = identRevision;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder revisionEffectiveFrom(LocalDateTime revisionEffectiveFrom) {
            this.revisionEffectiveFrom = revisionEffectiveFrom;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder revisionEffectiveTo(LocalDateTime revisionEffectiveTo) {
            this.revisionEffectiveTo = revisionEffectiveTo;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder requestedActivationDate(LocalDate requestedActivationDate) {
            this.requestedActivationDate = requestedActivationDate;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder activationType(ActivationType activationType) {
            this.activationType = activationType;
            return this;
        }

//        @Generated
//        public LifecycleEntityBuilder lastUpdateUser(UserAccountBase lastUpdateUser) {
//            this.lastUpdateUser = lastUpdateUser;
//            return this;
//        }

        @Generated
        public LifecycleEntityBuilder lastUpdateTime(LocalDateTime lastUpdateTime) {
            this.lastUpdateTime = lastUpdateTime;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder revisionState(RevisionState revisionState) {
            this.revisionState = revisionState;
            return this;
        }

        @Generated
        public LifecycleEntityBuilder workflowStatus(String workflowStatus) {
            this.workflowStatus = workflowStatus;
            return this;
        }

        @Generated
        public LifecycleEntity build() {
            return new LifecycleEntity(this.identEntity, this.identMaster, this.identRevision, this.revisionEffectiveFrom, this.revisionEffectiveTo, this.requestedActivationDate, this.activationType, this.lastUpdateTime, this.revisionState, this.workflowStatus);
        }

        @Generated
        public String toString() {
            return "LifecycleEntity.LifecycleEntityBuilder(identEntity=" + this.identEntity + ", identMaster=" + this.identMaster + ", identRevision=" + this.identRevision + ", revisionEffectiveFrom=" + this.revisionEffectiveFrom + ", revisionEffectiveTo=" + this.revisionEffectiveTo + ", requestedActivationDate=" + this.requestedActivationDate + ", activationType=" + this.activationType + ", lastUpdateTime=" + this.lastUpdateTime + ", revisionState=" + this.revisionState + ", workflowStatus=" + this.workflowStatus + ")";
        }
    }
}
