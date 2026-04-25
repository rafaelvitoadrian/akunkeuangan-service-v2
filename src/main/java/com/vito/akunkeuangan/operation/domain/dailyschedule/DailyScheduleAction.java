package com.vito.akunkeuangan.operation.domain.dailyschedule;


import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Generated;

public final class DailyScheduleAction implements Serializable {
    private final Type type;
    private final long eventId;
    private final LocalDateTime time;
    private final boolean force;
    private final String reason;

    public static DailyScheduleAction trigger(long eventId, boolean force) {
        return builder().type(DailyScheduleAction.Type.TRIGGER).eventId(eventId).force(force).build();
    }

    public static DailyScheduleAction complete(long eventId, String reason) {
        return builder().type(DailyScheduleAction.Type.COMPLETE).eventId(eventId).reason(reason).build();
    }

    public static DailyScheduleAction fail(long eventId, String reason) {
        return builder().type(DailyScheduleAction.Type.FAIL).eventId(eventId).reason(reason).build();
    }

    @Generated
    DailyScheduleAction(Type type, long eventId, LocalDateTime time, boolean force, String reason) {
        this.type = type;
        this.eventId = eventId;
        this.time = time;
        this.force = force;
        this.reason = reason;
    }

    @Generated
    public static DailyScheduleActionBuilder builder() {
        return new DailyScheduleActionBuilder();
    }

    @Generated
    public Type getType() {
        return this.type;
    }

    @Generated
    public long getEventId() {
        return this.eventId;
    }

    @Generated
    public LocalDateTime getTime() {
        return this.time;
    }

    @Generated
    public boolean isForce() {
        return this.force;
    }

    @Generated
    public String getReason() {
        return this.reason;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof DailyScheduleAction)) {
            return false;
        } else {
            DailyScheduleAction other = (DailyScheduleAction)o;
            if (this.getEventId() != other.getEventId()) {
                return false;
            } else if (this.isForce() != other.isForce()) {
                return false;
            } else {
                label49: {
                    Object this$type = this.getType();
                    Object other$type = other.getType();
                    if (this$type == null) {
                        if (other$type == null) {
                            break label49;
                        }
                    } else if (this$type.equals(other$type)) {
                        break label49;
                    }

                    return false;
                }

                Object this$time = this.getTime();
                Object other$time = other.getTime();
                if (this$time == null) {
                    if (other$time != null) {
                        return false;
                    }
                } else if (!this$time.equals(other$time)) {
                    return false;
                }

                Object this$reason = this.getReason();
                Object other$reason = other.getReason();
                if (this$reason == null) {
                    if (other$reason != null) {
                        return false;
                    }
                } else if (!this$reason.equals(other$reason)) {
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
        long $eventId = this.getEventId();
        result = result * 59 + (int)($eventId >>> 32 ^ $eventId);
        result = result * 59 + (this.isForce() ? 79 : 97);
        Object $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        Object $time = this.getTime();
        result = result * 59 + ($time == null ? 43 : $time.hashCode());
        Object $reason = this.getReason();
        result = result * 59 + ($reason == null ? 43 : $reason.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        Type var10000 = this.getType();
        return "DailyScheduleAction(type=" + var10000 + ", eventId=" + this.getEventId() + ", time=" + this.getTime() + ", force=" + this.isForce() + ", reason=" + this.getReason() + ")";
    }

    @Generated
    public static class DailyScheduleActionBuilder {
        @Generated
        private Type type;
        @Generated
        private long eventId;
        @Generated
        private LocalDateTime time;
        @Generated
        private boolean force;
        @Generated
        private String reason;

        @Generated
        DailyScheduleActionBuilder() {
        }

        @Generated
        public DailyScheduleActionBuilder type(Type type) {
            this.type = type;
            return this;
        }

        @Generated
        public DailyScheduleActionBuilder eventId(long eventId) {
            this.eventId = eventId;
            return this;
        }

        @Generated
        public DailyScheduleActionBuilder time(LocalDateTime time) {
            this.time = time;
            return this;
        }

        @Generated
        public DailyScheduleActionBuilder force(boolean force) {
            this.force = force;
            return this;
        }

        @Generated
        public DailyScheduleActionBuilder reason(String reason) {
            this.reason = reason;
            return this;
        }

        @Generated
        public DailyScheduleAction build() {
            return new DailyScheduleAction(this.type, this.eventId, this.time, this.force, this.reason);
        }

        @Generated
        public String toString() {
            return "DailyScheduleAction.DailyScheduleActionBuilder(type=" + this.type + ", eventId=" + this.eventId + ", time=" + this.time + ", force=" + this.force + ", reason=" + this.reason + ")";
        }
    }

    public static enum Type {
        TRIGGER,
        COMPLETE,
        FAIL;

        private Type() {
        }
    }
}


