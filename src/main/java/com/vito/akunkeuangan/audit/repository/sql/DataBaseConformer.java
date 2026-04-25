package com.vito.akunkeuangan.audit.repository.sql;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Arrays;

import com.vito.akunkeuangan.audit.model.AuditEvent;
import com.vito.akunkeuangan.audit.model.EventEntry;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

class DataBaseConformer {

    DataBaseConformer() {
    }

    EventEntryDb conformEntry(EventEntry entry) {
        return DataBaseConformer.EventEntryDb.of().data(entry.getData()).compressedData(entry.getCompressedData()).revisionId(entry.getRevisionId()).masterId(entry.getMasterId()).entityId(entry.getEntityId()).timeStamp(entry.getTimeStamp()).eventId(entry.getEventId()).nanoSecondsOnTimestamp(entry.getNanoSecondsOnTimestamp()).name(StringUtils.left(entry.getName(), 100)).businessIdentifier(StringUtils.left(entry.getBusinessIdentifier(), 512)).entityName(StringUtils.left(entry.getEntityName(), 255)).build();
    }

    AuditEventDb conformEvent(AuditEvent event) {
        return DataBaseConformer.AuditEventDb.of().userName(StringUtils.abbreviate(event.getUserName(), 120)).type(StringUtils.abbreviate(event.getType(), 50)).remoteHost(StringUtils.abbreviate(event.getRemoteHost(), 45)).name(StringUtils.abbreviate(event.getName(), 250)).timeStamp(event.getTimeStamp()).id(event.getId()).nanoSecondsOnTimestamp(event.getNanoSecondsOnTimestamp()).parentId(event.getParentId()).participantMainId(StringUtils.abbreviate(event.getParticipantMainId(), 120)).build();
    }

    static class AuditEventDb extends AuditEvent {

        AuditEventDb(String id, String name, String type, String parentId, String userName, String participantMainId, LocalDateTime timeStamp, Integer nanoSecondsOnTimestamp, String remoteHost) {
            super(id, name, type, parentId, userName, participantMainId, timeStamp, nanoSecondsOnTimestamp, remoteHost);
        }

        public Timestamp getDbTimestamp() {
            return SqlLocalDateTimeConverter.toDatabaseParam(this.getTimeStamp());
        }

        @Generated
        public static AuditEventDbBuilder of() {
            return new AuditEventDbBuilder();
        }

        @Generated
        public static class AuditEventDbBuilder {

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
            AuditEventDbBuilder() {
            }

            @Generated
            public AuditEventDbBuilder id(String id) {
                this.id = id;
                return this;
            }

            @Generated
            public AuditEventDbBuilder name(String name) {
                this.name = name;
                return this;
            }

            @Generated
            public AuditEventDbBuilder type(String type) {
                this.type = type;
                return this;
            }

            @Generated
            public AuditEventDbBuilder parentId(String parentId) {
                this.parentId = parentId;
                return this;
            }

            @Generated
            public AuditEventDbBuilder userName(String userName) {
                this.userName = userName;
                return this;
            }

            @Generated
            public AuditEventDbBuilder participantMainId(String participantMainId) {
                this.participantMainId = participantMainId;
                return this;
            }

            @Generated
            public AuditEventDbBuilder timeStamp(LocalDateTime timeStamp) {
                this.timeStamp = timeStamp;
                return this;
            }

            @Generated
            public AuditEventDbBuilder nanoSecondsOnTimestamp(Integer nanoSecondsOnTimestamp) {
                this.nanoSecondsOnTimestamp = nanoSecondsOnTimestamp;
                return this;
            }

            @Generated
            public AuditEventDbBuilder remoteHost(String remoteHost) {
                this.remoteHost = remoteHost;
                return this;
            }

            @Generated
            public AuditEventDb build() {
                return new AuditEventDb(this.id, this.name, this.type, this.parentId, this.userName, this.participantMainId, this.timeStamp, this.nanoSecondsOnTimestamp, this.remoteHost);
            }

            @Generated
            public String toString() {
                return "DataBaseConformer.AuditEventDb.AuditEventDbBuilder(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", parentId=" + this.parentId + ", userName=" + this.userName + ", participantMainId=" + this.participantMainId + ", timeStamp=" + this.timeStamp + ", nanoSecondsOnTimestamp=" + this.nanoSecondsOnTimestamp + ", remoteHost=" + this.remoteHost + ")";
            }
        }
    }

    static class EventEntryDb extends EventEntry {

        EventEntryDb(Long entryId, String eventId, String name, LocalDateTime timeStamp, Integer nanoSecondsOnTimestamp, String businessIdentifier, String data, byte[] compressedData, String entityName, Long entityId, Long masterId, Long revisionId) {
            super(entryId, eventId, name, timeStamp, nanoSecondsOnTimestamp, businessIdentifier, data, compressedData, entityName, entityId, masterId, revisionId);
        }

        public Timestamp getDbTimestamp() {
            return SqlLocalDateTimeConverter.toDatabaseParam(this.getTimeStamp());
        }

        @Generated
        public static EventEntryDbBuilder of() {
            return new EventEntryDbBuilder();
        }

        @Generated
        public static class EventEntryDbBuilder {

            @Generated
            private Long entryId;
            @Generated
            private String eventId;
            @Generated
            private String name;
            @Generated
            private LocalDateTime timeStamp;
            @Generated
            private Integer nanoSecondsOnTimestamp;
            @Generated
            private String businessIdentifier;
            @Generated
            private String data;
            @Generated
            private byte[] compressedData;
            @Generated
            private String entityName;
            @Generated
            private Long entityId;
            @Generated
            private Long masterId;
            @Generated
            private Long revisionId;

            @Generated
            EventEntryDbBuilder() {
            }

            @Generated
            public EventEntryDbBuilder entryId(Long entryId) {
                this.entryId = entryId;
                return this;
            }

            @Generated
            public EventEntryDbBuilder eventId(String eventId) {
                this.eventId = eventId;
                return this;
            }

            @Generated
            public EventEntryDbBuilder name(String name) {
                this.name = name;
                return this;
            }

            @Generated
            public EventEntryDbBuilder timeStamp(LocalDateTime timeStamp) {
                this.timeStamp = timeStamp;
                return this;
            }

            @Generated
            public EventEntryDbBuilder nanoSecondsOnTimestamp(Integer nanoSecondsOnTimestamp) {
                this.nanoSecondsOnTimestamp = nanoSecondsOnTimestamp;
                return this;
            }

            @Generated
            public EventEntryDbBuilder businessIdentifier(String businessIdentifier) {
                this.businessIdentifier = businessIdentifier;
                return this;
            }

            @Generated
            public EventEntryDbBuilder data(String data) {
                this.data = data;
                return this;
            }

            @Generated
            public EventEntryDbBuilder compressedData(byte[] compressedData) {
                this.compressedData = compressedData;
                return this;
            }

            @Generated
            public EventEntryDbBuilder entityName(String entityName) {
                this.entityName = entityName;
                return this;
            }

            @Generated
            public EventEntryDbBuilder entityId(Long entityId) {
                this.entityId = entityId;
                return this;
            }

            @Generated
            public EventEntryDbBuilder masterId(Long masterId) {
                this.masterId = masterId;
                return this;
            }

            @Generated
            public EventEntryDbBuilder revisionId(Long revisionId) {
                this.revisionId = revisionId;
                return this;
            }

            @Generated
            public EventEntryDb build() {
                return new EventEntryDb(this.entryId, this.eventId, this.name, this.timeStamp, this.nanoSecondsOnTimestamp, this.businessIdentifier, this.data, this.compressedData, this.entityName, this.entityId, this.masterId, this.revisionId);
            }

            @Generated
            public String toString() {
                Long var10000 = this.entryId;
                return "DataBaseConformer.EventEntryDb.EventEntryDbBuilder(entryId=" + var10000 + ", eventId=" + this.eventId + ", name=" + this.name + ", timeStamp=" + this.timeStamp + ", nanoSecondsOnTimestamp=" + this.nanoSecondsOnTimestamp + ", businessIdentifier=" + this.businessIdentifier + ", data=" + this.data + ", compressedData=" + Arrays.toString(this.compressedData) + ", entityName=" + this.entityName + ", entityId=" + this.entityId + ", masterId=" + this.masterId + ", revisionId=" + this.revisionId + ")";
            }
        }
    }
}

