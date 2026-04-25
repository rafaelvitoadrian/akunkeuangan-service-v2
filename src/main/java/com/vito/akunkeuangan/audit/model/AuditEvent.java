package com.vito.akunkeuangan.audit.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Generated;

public class AuditEvent implements Comparable<AuditEvent>, Serializable {
    private String id;
    private String name;
    private String type;
    private String parentId;
    private String userName;
    private String participantMainId;
    private LocalDateTime timeStamp;
    private Integer nanoSecondsOnTimestamp;
    private String remoteHost;

    public int compareTo(AuditEvent o) {
        if (o == null) {
            return 1;
        } else {
            int comparison = this.getTimeStamp().compareTo(o.getTimeStamp());
            return comparison == 0 ? this.getNanoSecondsOnTimestamp().compareTo(o.getNanoSecondsOnTimestamp()) : comparison;
        }
    }

    @Generated
    public static AuditEventBuilder builder() {
        return new AuditEventBuilder();
    }

    @Generated
    public AuditEvent(String id, String name, String type, String parentId, String userName, String participantMainId, LocalDateTime timeStamp, Integer nanoSecondsOnTimestamp, String remoteHost) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.parentId = parentId;
        this.userName = userName;
        this.participantMainId = participantMainId;
        this.timeStamp = timeStamp;
        this.nanoSecondsOnTimestamp = nanoSecondsOnTimestamp;
        this.remoteHost = remoteHost;
    }

    @Generated
    private AuditEvent() {
    }

    @Generated
    public String getId() {
        return this.id;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getType() {
        return this.type;
    }

    @Generated
    public String getParentId() {
        return this.parentId;
    }

    @Generated
    public String getUserName() {
        return this.userName;
    }

    @Generated
    public String getParticipantMainId() {
        return this.participantMainId;
    }

    @Generated
    public LocalDateTime getTimeStamp() {
        return this.timeStamp;
    }

    @Generated
    public Integer getNanoSecondsOnTimestamp() {
        return this.nanoSecondsOnTimestamp;
    }

    @Generated
    public String getRemoteHost() {
        return this.remoteHost;
    }

    @Generated
    public void setId(String id) {
        this.id = id;
    }

    @Generated
    public void setName(String name) {
        this.name = name;
    }

    @Generated
    public void setType(String type) {
        this.type = type;
    }

    @Generated
    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    @Generated
    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Generated
    public void setParticipantMainId(String participantMainId) {
        this.participantMainId = participantMainId;
    }

    @Generated
    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    @Generated
    public void setNanoSecondsOnTimestamp(Integer nanoSecondsOnTimestamp) {
        this.nanoSecondsOnTimestamp = nanoSecondsOnTimestamp;
    }

    @Generated
    public void setRemoteHost(String remoteHost) {
        this.remoteHost = remoteHost;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof AuditEvent)) {
            return false;
        } else {
            AuditEvent other = (AuditEvent)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof AuditEvent;
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        String var10000 = this.getId();
        return "AuditEvent(id=" + var10000 + ", name=" + this.getName() + ", type=" + this.getType() + ", parentId=" + this.getParentId() + ", userName=" + this.getUserName() + ", participantMainId=" + this.getParticipantMainId() + ", timeStamp=" + this.getTimeStamp() + ", nanoSecondsOnTimestamp=" + this.getNanoSecondsOnTimestamp() + ", remoteHost=" + this.getRemoteHost() + ")";
    }

    @Generated
    public static class AuditEventBuilder {
        @Generated
        private String id;
        @Generated
        private String name;
        @Generated
        private String type;
        @Generated
        private String parentId;
        @Generated
        private String userName;
        @Generated
        private String participantMainId;
        @Generated
        private LocalDateTime timeStamp;
        @Generated
        private Integer nanoSecondsOnTimestamp;
        @Generated
        private String remoteHost;

        @Generated
        AuditEventBuilder() {
        }

        @Generated
        public AuditEventBuilder id(String id) {
            this.id = id;
            return this;
        }

        @Generated
        public AuditEventBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public AuditEventBuilder type(String type) {
            this.type = type;
            return this;
        }

        @Generated
        public AuditEventBuilder parentId(String parentId) {
            this.parentId = parentId;
            return this;
        }

        @Generated
        public AuditEventBuilder userName(String userName) {
            this.userName = userName;
            return this;
        }

        @Generated
        public AuditEventBuilder participantMainId(String participantMainId) {
            this.participantMainId = participantMainId;
            return this;
        }

        @Generated
        public AuditEventBuilder timeStamp(LocalDateTime timeStamp) {
            this.timeStamp = timeStamp;
            return this;
        }

        @Generated
        public AuditEventBuilder nanoSecondsOnTimestamp(Integer nanoSecondsOnTimestamp) {
            this.nanoSecondsOnTimestamp = nanoSecondsOnTimestamp;
            return this;
        }

        @Generated
        public AuditEventBuilder remoteHost(String remoteHost) {
            this.remoteHost = remoteHost;
            return this;
        }

        @Generated
        public AuditEvent build() {
            return new AuditEvent(this.id, this.name, this.type, this.parentId, this.userName, this.participantMainId, this.timeStamp, this.nanoSecondsOnTimestamp, this.remoteHost);
        }

        @Generated
        public String toString() {
            return "AuditEvent.AuditEventBuilder(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", parentId=" + this.parentId + ", userName=" + this.userName + ", participantMainId=" + this.participantMainId + ", timeStamp=" + this.timeStamp + ", nanoSecondsOnTimestamp=" + this.nanoSecondsOnTimestamp + ", remoteHost=" + this.remoteHost + ")";
        }
    }
}
