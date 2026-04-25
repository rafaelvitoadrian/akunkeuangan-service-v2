package com.vito.akunkeuangan.audit.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.Generated;

public class EventEntrySearch implements Serializable {

    private Set<Long> entryIDs;
    private String eventID;
    private LocalDateTime from;
    private LocalDateTime to;
    private String businessId;
    private Set<String> entryNames;
    private String businessEntityName;
    private Long businessEntityId;
    private String entryData;
    private boolean previousVersions;
    private EventSearch byEvent;
    private int limit;

    public boolean haveSearchParams() {
        return this.identParams() || this.byBusinesEntityProperties() || this.temporalParams() || this.searchHistoryEntryNames();
    }

    private boolean identParams() {
        return this.entryIDsIsSet() || this.eventID != null;
    }

    private boolean byBusinesEntityProperties() {
        return this.businessId != null || this.businessEntityName != null || this.entryData != null;
    }

    private boolean temporalParams() {
        return this.from != null || this.to != null;
    }

    private boolean searchHistoryEntryNames() {
        return this.isSearchForEvents() || this.isSearchForEventEntries();
    }

    private boolean isSearchForEvents() {
        return this.byEvent != null && this.byEvent.haveSearchParams();
    }

    private boolean isSearchForEventEntries() {
        return this.entryNamesIsSet() && !this.entryNames.equals(EventEntry.DATA_HISTORY);
    }

    private boolean entryNamesIsSet() {
        return this.entryNames != null && !this.entryNames.isEmpty();
    }

    private boolean entryIDsIsSet() {
        return this.entryIDs != null && !this.entryIDs.isEmpty();
    }

    @Generated
    public static EventEntrySearchBuilder builder() {
        return new EventEntrySearchBuilder();
    }

    @Generated
    public Set<Long> getEntryIDs() {
        return this.entryIDs;
    }

    @Generated
    public String getEventID() {
        return this.eventID;
    }

    @Generated
    public LocalDateTime getFrom() {
        return this.from;
    }

    @Generated
    public LocalDateTime getTo() {
        return this.to;
    }

    @Generated
    public String getBusinessId() {
        return this.businessId;
    }

    @Generated
    public Set<String> getEntryNames() {
        return this.entryNames;
    }

    @Generated
    public String getBusinessEntityName() {
        return this.businessEntityName;
    }

    @Generated
    public Long getBusinessEntityId() {
        return this.businessEntityId;
    }

    @Generated
    public String getEntryData() {
        return this.entryData;
    }

    @Generated
    public boolean isPreviousVersions() {
        return this.previousVersions;
    }

    @Generated
    public EventSearch getByEvent() {
        return this.byEvent;
    }

    @Generated
    public int getLimit() {
        return this.limit;
    }

    @Generated
    public EventEntrySearch(Set<Long> entryIDs, String eventID, LocalDateTime from, LocalDateTime to, String businessId, Set<String> entryNames, String businessEntityName, Long businessEntityId, String entryData, boolean previousVersions, EventSearch byEvent, int limit) {
        this.entryIDs = entryIDs;
        this.eventID = eventID;
        this.from = from;
        this.to = to;
        this.businessId = businessId;
        this.entryNames = entryNames;
        this.businessEntityName = businessEntityName;
        this.businessEntityId = businessEntityId;
        this.entryData = entryData;
        this.previousVersions = previousVersions;
        this.byEvent = byEvent;
        this.limit = limit;
    }

    @Generated
    public static class EventEntrySearchBuilder {

        @Generated
        private Set<Long> entryIDs;
        @Generated
        private String eventID;
        @Generated
        private LocalDateTime from;
        @Generated
        private LocalDateTime to;
        @Generated
        private String businessId;
        @Generated
        private Set<String> entryNames;
        @Generated
        private String businessEntityName;
        @Generated
        private Long businessEntityId;
        @Generated
        private String entryData;
        @Generated
        private boolean previousVersions;
        @Generated
        private EventSearch byEvent;
        @Generated
        private int limit;

        @Generated
        EventEntrySearchBuilder() {
        }

        @Generated
        public EventEntrySearchBuilder entryIDs(Set<Long> entryIDs) {
            this.entryIDs = entryIDs;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder eventID(String eventID) {
            this.eventID = eventID;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder from(LocalDateTime from) {
            this.from = from;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder to(LocalDateTime to) {
            this.to = to;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder businessId(String businessId) {
            this.businessId = businessId;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder entryNames(Set<String> entryNames) {
            this.entryNames = entryNames;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder businessEntityName(String businessEntityName) {
            this.businessEntityName = businessEntityName;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder businessEntityId(Long businessEntityId) {
            this.businessEntityId = businessEntityId;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder entryData(String entryData) {
            this.entryData = entryData;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder previousVersions(boolean previousVersions) {
            this.previousVersions = previousVersions;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder byEvent(EventSearch byEvent) {
            this.byEvent = byEvent;
            return this;
        }

        @Generated
        public EventEntrySearchBuilder limit(int limit) {
            this.limit = limit;
            return this;
        }

        @Generated
        public EventEntrySearch build() {
            return new EventEntrySearch(this.entryIDs, this.eventID, this.from, this.to, this.businessId, this.entryNames, this.businessEntityName, this.businessEntityId, this.entryData, this.previousVersions, this.byEvent, this.limit);
        }

        @Generated
        public String toString() {
            return "EventEntrySearch.EventEntrySearchBuilder(entryIDs=" + this.entryIDs + ", eventID=" + this.eventID + ", from=" + this.from + ", to=" + this.to + ", businessId=" + this.businessId + ", entryNames=" + this.entryNames + ", businessEntityName=" + this.businessEntityName + ", businessEntityId=" + this.businessEntityId + ", entryData=" + this.entryData + ", previousVersions=" + this.previousVersions + ", byEvent=" + this.byEvent + ", limit=" + this.limit + ")";
        }
    }
}

