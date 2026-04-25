package com.vito.akunkeuangan.audit.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.Generated;

public class EventSearch implements Serializable {

    private String id;
    private String name;
    private Set<String> eventType;
    private String user;
    private String participant;
    private LocalDateTime from;
    private LocalDateTime to;
    private EventEntrySearch byEntryValues;
    private int limit;

    public boolean haveSearchParams() {
        return this.byEventProperties() || this.byEventPerformer() || this.byTemporal() || this.byEntry();
    }

    private boolean byEventProperties() {
        return this.id != null || this.name != null || this.eventType != null && !this.eventType.isEmpty();
    }

    private boolean byEventPerformer() {
        return this.participant != null || this.user != null;
    }

    private boolean byTemporal() {
        return this.from != null || this.to != null;
    }

    private boolean byEntry() {
        return this.byEntryValues != null && this.byEntryValues.getByEvent() != null;
    }

    @Generated
    EventSearch(String id, String name, Set<String> eventType, String user, String participant, LocalDateTime from, LocalDateTime to, EventEntrySearch byEntryValues, int limit) {
        this.id = id;
        this.name = name;
        this.eventType = eventType;
        this.user = user;
        this.participant = participant;
        this.from = from;
        this.to = to;
        this.byEntryValues = byEntryValues;
        this.limit = limit;
    }

    @Generated
    public static EventSearchBuilder builder() {
        return new EventSearchBuilder();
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
    public Set<String> getEventType() {
        return this.eventType;
    }

    @Generated
    public String getUser() {
        return this.user;
    }

    @Generated
    public String getParticipant() {
        return this.participant;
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
    public EventEntrySearch getByEntryValues() {
        return this.byEntryValues;
    }

    @Generated
    public int getLimit() {
        return this.limit;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof EventSearch)) {
            return false;
        } else {
            EventSearch other = (EventSearch) o;
            if (!other.canEqual(this)) {
                return false;
            } else if (this.getLimit() != other.getLimit()) {
                return false;
            } else {
                label109:
                {
                    Object this$id = this.getId();
                    Object other$id = other.getId();
                    if (this$id == null) {
                        if (other$id == null) {
                            break label109;
                        }
                    } else if (this$id.equals(other$id)) {
                        break label109;
                    }

                    return false;
                }

                label102:
                {
                    Object this$name = this.getName();
                    Object other$name = other.getName();
                    if (this$name == null) {
                        if (other$name == null) {
                            break label102;
                        }
                    } else if (this$name.equals(other$name)) {
                        break label102;
                    }

                    return false;
                }

                Object this$eventType = this.getEventType();
                Object other$eventType = other.getEventType();
                if (this$eventType == null) {
                    if (other$eventType != null) {
                        return false;
                    }
                } else if (!this$eventType.equals(other$eventType)) {
                    return false;
                }

                label88:
                {
                    Object this$user = this.getUser();
                    Object other$user = other.getUser();
                    if (this$user == null) {
                        if (other$user == null) {
                            break label88;
                        }
                    } else if (this$user.equals(other$user)) {
                        break label88;
                    }

                    return false;
                }

                Object this$participant = this.getParticipant();
                Object other$participant = other.getParticipant();
                if (this$participant == null) {
                    if (other$participant != null) {
                        return false;
                    }
                } else if (!this$participant.equals(other$participant)) {
                    return false;
                }

                label74:
                {
                    Object this$from = this.getFrom();
                    Object other$from = other.getFrom();
                    if (this$from == null) {
                        if (other$from == null) {
                            break label74;
                        }
                    } else if (this$from.equals(other$from)) {
                        break label74;
                    }

                    return false;
                }

                Object this$to = this.getTo();
                Object other$to = other.getTo();
                if (this$to == null) {
                    if (other$to != null) {
                        return false;
                    }
                } else if (!this$to.equals(other$to)) {
                    return false;
                }

                Object this$byEntryValues = this.getByEntryValues();
                Object other$byEntryValues = other.getByEntryValues();
                if (this$byEntryValues == null) {
                    if (other$byEntryValues != null) {
                        return false;
                    }
                } else if (!this$byEntryValues.equals(other$byEntryValues)) {
                    return false;
                }

                return true;
            }
        }
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof EventSearch;
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        result = result * 59 + this.getLimit();
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Object $eventType = this.getEventType();
        result = result * 59 + ($eventType == null ? 43 : $eventType.hashCode());
        Object $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : $user.hashCode());
        Object $participant = this.getParticipant();
        result = result * 59 + ($participant == null ? 43 : $participant.hashCode());
        Object $from = this.getFrom();
        result = result * 59 + ($from == null ? 43 : $from.hashCode());
        Object $to = this.getTo();
        result = result * 59 + ($to == null ? 43 : $to.hashCode());
        Object $byEntryValues = this.getByEntryValues();
        result = result * 59 + ($byEntryValues == null ? 43 : $byEntryValues.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        String var10000 = this.getId();
        return "EventSearch(id=" + var10000 + ", name=" + this.getName() + ", eventType=" + this.getEventType() + ", user=" + this.getUser() + ", participant=" + this.getParticipant() + ", from=" + this.getFrom() + ", to=" + this.getTo() + ", byEntryValues=" + this.getByEntryValues() + ", limit=" + this.getLimit() + ")";
    }

    @Generated
    public static class EventSearchBuilder {

        @Generated
        private String id;
        @Generated
        private String name;
        @Generated
        private Set<String> eventType;
        @Generated
        private String user;
        @Generated
        private String participant;
        @Generated
        private LocalDateTime from;
        @Generated
        private LocalDateTime to;
        @Generated
        private EventEntrySearch byEntryValues;
        @Generated
        private int limit;

        @Generated
        EventSearchBuilder() {
        }

        @Generated
        public EventSearchBuilder id(String id) {
            this.id = id;
            return this;
        }

        @Generated
        public EventSearchBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public EventSearchBuilder eventType(Set<String> eventType) {
            this.eventType = eventType;
            return this;
        }

        @Generated
        public EventSearchBuilder user(String user) {
            this.user = user;
            return this;
        }

        @Generated
        public EventSearchBuilder participant(String participant) {
            this.participant = participant;
            return this;
        }

        @Generated
        public EventSearchBuilder from(LocalDateTime from) {
            this.from = from;
            return this;
        }

        @Generated
        public EventSearchBuilder to(LocalDateTime to) {
            this.to = to;
            return this;
        }

        @Generated
        public EventSearchBuilder byEntryValues(EventEntrySearch byEntryValues) {
            this.byEntryValues = byEntryValues;
            return this;
        }

        @Generated
        public EventSearchBuilder limit(int limit) {
            this.limit = limit;
            return this;
        }

        @Generated
        public EventSearch build() {
            return new EventSearch(this.id, this.name, this.eventType, this.user, this.participant, this.from, this.to, this.byEntryValues, this.limit);
        }

        @Generated
        public String toString() {
            return "EventSearch.EventSearchBuilder(id=" + this.id + ", name=" + this.name + ", eventType=" + this.eventType + ", user=" + this.user + ", participant=" + this.participant + ", from=" + this.from + ", to=" + this.to + ", byEntryValues=" + this.byEntryValues + ", limit=" + this.limit + ")";
        }
    }
}

