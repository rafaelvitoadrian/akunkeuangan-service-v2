package com.vito.akunkeuangan.audit.model;

import com.google.common.collect.ImmutableSet;
import com.vito.akunkeuangan.audit.util.CompressionUtil;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Set;
import lombok.Generated;

public class EventEntry implements Comparable<EventEntry>, Serializable {
    public static final int COMPRESS_THRESHOLD = 90;
    public static final Set<String> DATA_HISTORY;
    private Long entryId;
    private String eventId;
    private String name;
    private LocalDateTime timeStamp;
    private Integer nanoSecondsOnTimestamp;
    private String businessIdentifier;
    private String data;
    private byte[] compressedData;
    private String entityName;
    private Long entityId;
    private Long masterId;
    private Long revisionId;

    public int compareTo(EventEntry o) {
        if (o == null) {
            return 1;
        } else {
            int comparison = this.getTimeStamp().compareTo(o.getTimeStamp());
            return comparison == 0 ? this.getNanoSecondsOnTimestamp().compareTo(o.getNanoSecondsOnTimestamp()) : comparison;
        }
    }

    public boolean isDataHistory() {
        return DATA_HISTORY.contains(this.name);
    }

    public void compressData() {
        this.compressedData = CompressionUtil.getCompressedData(this.data);
    }

    public boolean longerThanThreshold(int threshold) {
        return this.data != null && this.data.length() > threshold;
    }

    public String getData() {
        return (String) CompressionUtil.getUncompressedString(this.compressedData).orElse(this.data);
    }

    @Generated
    public static EventEntryBuilder builder() {
        return new EventEntryBuilder();
    }

    @Generated
    public EventEntry(Long entryId, String eventId, String name, LocalDateTime timeStamp, Integer nanoSecondsOnTimestamp, String businessIdentifier, String data, byte[] compressedData, String entityName, Long entityId, Long masterId, Long revisionId) {
        this.entryId = entryId;
        this.eventId = eventId;
        this.name = name;
        this.timeStamp = timeStamp;
        this.nanoSecondsOnTimestamp = nanoSecondsOnTimestamp;
        this.businessIdentifier = businessIdentifier;
        this.data = data;
        this.compressedData = compressedData;
        this.entityName = entityName;
        this.entityId = entityId;
        this.masterId = masterId;
        this.revisionId = revisionId;
    }

    @Generated
    private EventEntry() {
    }

    @Generated
    public Long getEntryId() {
        return this.entryId;
    }

    @Generated
    public String getEventId() {
        return this.eventId;
    }

    @Generated
    public String getName() {
        return this.name;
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
    public String getBusinessIdentifier() {
        return this.businessIdentifier;
    }

    @Generated
    public byte[] getCompressedData() {
        return this.compressedData;
    }

    @Generated
    public String getEntityName() {
        return this.entityName;
    }

    @Generated
    public Long getEntityId() {
        return this.entityId;
    }

    @Generated
    public Long getMasterId() {
        return this.masterId;
    }

    @Generated
    public Long getRevisionId() {
        return this.revisionId;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof EventEntry)) {
            return false;
        } else {
            EventEntry other = (EventEntry)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$entryId = this.getEntryId();
                Object other$entryId = other.getEntryId();
                if (this$entryId == null) {
                    if (other$entryId != null) {
                        return false;
                    }
                } else if (!this$entryId.equals(other$entryId)) {
                    return false;
                }

                Object this$nanoSecondsOnTimestamp = this.getNanoSecondsOnTimestamp();
                Object other$nanoSecondsOnTimestamp = other.getNanoSecondsOnTimestamp();
                if (this$nanoSecondsOnTimestamp == null) {
                    if (other$nanoSecondsOnTimestamp != null) {
                        return false;
                    }
                } else if (!this$nanoSecondsOnTimestamp.equals(other$nanoSecondsOnTimestamp)) {
                    return false;
                }

                Object this$entityId = this.getEntityId();
                Object other$entityId = other.getEntityId();
                if (this$entityId == null) {
                    if (other$entityId != null) {
                        return false;
                    }
                } else if (!this$entityId.equals(other$entityId)) {
                    return false;
                }

                label126: {
                    Object this$masterId = this.getMasterId();
                    Object other$masterId = other.getMasterId();
                    if (this$masterId == null) {
                        if (other$masterId == null) {
                            break label126;
                        }
                    } else if (this$masterId.equals(other$masterId)) {
                        break label126;
                    }

                    return false;
                }

                label119: {
                    Object this$revisionId = this.getRevisionId();
                    Object other$revisionId = other.getRevisionId();
                    if (this$revisionId == null) {
                        if (other$revisionId == null) {
                            break label119;
                        }
                    } else if (this$revisionId.equals(other$revisionId)) {
                        break label119;
                    }

                    return false;
                }

                Object this$eventId = this.getEventId();
                Object other$eventId = other.getEventId();
                if (this$eventId == null) {
                    if (other$eventId != null) {
                        return false;
                    }
                } else if (!this$eventId.equals(other$eventId)) {
                    return false;
                }

                label105: {
                    Object this$name = this.getName();
                    Object other$name = other.getName();
                    if (this$name == null) {
                        if (other$name == null) {
                            break label105;
                        }
                    } else if (this$name.equals(other$name)) {
                        break label105;
                    }

                    return false;
                }

                label98: {
                    Object this$timeStamp = this.getTimeStamp();
                    Object other$timeStamp = other.getTimeStamp();
                    if (this$timeStamp == null) {
                        if (other$timeStamp == null) {
                            break label98;
                        }
                    } else if (this$timeStamp.equals(other$timeStamp)) {
                        break label98;
                    }

                    return false;
                }

                Object this$businessIdentifier = this.getBusinessIdentifier();
                Object other$businessIdentifier = other.getBusinessIdentifier();
                if (this$businessIdentifier == null) {
                    if (other$businessIdentifier != null) {
                        return false;
                    }
                } else if (!this$businessIdentifier.equals(other$businessIdentifier)) {
                    return false;
                }

                Object this$data = this.getData();
                Object other$data = other.getData();
                if (this$data == null) {
                    if (other$data != null) {
                        return false;
                    }
                } else if (!this$data.equals(other$data)) {
                    return false;
                }

                if (!Arrays.equals(this.getCompressedData(), other.getCompressedData())) {
                    return false;
                } else {
                    Object this$entityName = this.getEntityName();
                    Object other$entityName = other.getEntityName();
                    if (this$entityName == null) {
                        if (other$entityName == null) {
                            return true;
                        }
                    } else if (this$entityName.equals(other$entityName)) {
                        return true;
                    }

                    return false;
                }
            }
        }
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof EventEntry;
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        Object $entryId = this.getEntryId();
        result = result * 59 + ($entryId == null ? 43 : $entryId.hashCode());
        Object $nanoSecondsOnTimestamp = this.getNanoSecondsOnTimestamp();
        result = result * 59 + ($nanoSecondsOnTimestamp == null ? 43 : $nanoSecondsOnTimestamp.hashCode());
        Object $entityId = this.getEntityId();
        result = result * 59 + ($entityId == null ? 43 : $entityId.hashCode());
        Object $masterId = this.getMasterId();
        result = result * 59 + ($masterId == null ? 43 : $masterId.hashCode());
        Object $revisionId = this.getRevisionId();
        result = result * 59 + ($revisionId == null ? 43 : $revisionId.hashCode());
        Object $eventId = this.getEventId();
        result = result * 59 + ($eventId == null ? 43 : $eventId.hashCode());
        Object $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Object $timeStamp = this.getTimeStamp();
        result = result * 59 + ($timeStamp == null ? 43 : $timeStamp.hashCode());
        Object $businessIdentifier = this.getBusinessIdentifier();
        result = result * 59 + ($businessIdentifier == null ? 43 : $businessIdentifier.hashCode());
        Object $data = this.getData();
        result = result * 59 + ($data == null ? 43 : $data.hashCode());
        result = result * 59 + Arrays.hashCode(this.getCompressedData());
        Object $entityName = this.getEntityName();
        result = result * 59 + ($entityName == null ? 43 : $entityName.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        Long var10000 = this.getEntryId();
        return "EventEntry(entryId=" + var10000 + ", eventId=" + this.getEventId() + ", name=" + this.getName() + ", timeStamp=" + this.getTimeStamp() + ", nanoSecondsOnTimestamp=" + this.getNanoSecondsOnTimestamp() + ", businessIdentifier=" + this.getBusinessIdentifier() + ", compressedData=" + Arrays.toString(this.getCompressedData()) + ", entityName=" + this.getEntityName() + ", entityId=" + this.getEntityId() + ", masterId=" + this.getMasterId() + ", revisionId=" + this.getRevisionId() + ")";
    }

    static {
        DATA_HISTORY = ImmutableSet.of(EventEntry.STATIC_NAME.CREATED.name(), EventEntry.STATIC_NAME.UPDATED.name(), EventEntry.STATIC_NAME.DELETED.name());
    }

    @Generated
    public static class EventEntryBuilder {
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
        EventEntryBuilder() {
        }

        @Generated
        public EventEntryBuilder entryId(Long entryId) {
            this.entryId = entryId;
            return this;
        }

        @Generated
        public EventEntryBuilder eventId(String eventId) {
            this.eventId = eventId;
            return this;
        }

        @Generated
        public EventEntryBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public EventEntryBuilder timeStamp(LocalDateTime timeStamp) {
            this.timeStamp = timeStamp;
            return this;
        }

        @Generated
        public EventEntryBuilder nanoSecondsOnTimestamp(Integer nanoSecondsOnTimestamp) {
            this.nanoSecondsOnTimestamp = nanoSecondsOnTimestamp;
            return this;
        }

        @Generated
        public EventEntryBuilder businessIdentifier(String businessIdentifier) {
            this.businessIdentifier = businessIdentifier;
            return this;
        }

        @Generated
        public EventEntryBuilder data(String data) {
            this.data = data;
            return this;
        }

        @Generated
        public EventEntryBuilder compressedData(byte[] compressedData) {
            this.compressedData = compressedData;
            return this;
        }

        @Generated
        public EventEntryBuilder entityName(String entityName) {
            this.entityName = entityName;
            return this;
        }

        @Generated
        public EventEntryBuilder entityId(Long entityId) {
            this.entityId = entityId;
            return this;
        }

        @Generated
        public EventEntryBuilder masterId(Long masterId) {
            this.masterId = masterId;
            return this;
        }

        @Generated
        public EventEntryBuilder revisionId(Long revisionId) {
            this.revisionId = revisionId;
            return this;
        }

        @Generated
        public EventEntry build() {
            return new EventEntry(this.entryId, this.eventId, this.name, this.timeStamp, this.nanoSecondsOnTimestamp, this.businessIdentifier, this.data, this.compressedData, this.entityName, this.entityId, this.masterId, this.revisionId);
        }

        @Generated
        public String toString() {
            Long var10000 = this.entryId;
            return "EventEntry.EventEntryBuilder(entryId=" + var10000 + ", eventId=" + this.eventId + ", name=" + this.name + ", timeStamp=" + this.timeStamp + ", nanoSecondsOnTimestamp=" + this.nanoSecondsOnTimestamp + ", businessIdentifier=" + this.businessIdentifier + ", data=" + this.data + ", compressedData=" + Arrays.toString(this.compressedData) + ", entityName=" + this.entityName + ", entityId=" + this.entityId + ", masterId=" + this.masterId + ", revisionId=" + this.revisionId + ")";
        }
    }

    public static enum STATIC_NAME {
        START,
        ERROR,
        STOP,
        WARN,
        CREATED,
        UPDATED,
        DELETED,
        RESULT,
        SENDING;

        private STATIC_NAME() {
        }
    }
}
