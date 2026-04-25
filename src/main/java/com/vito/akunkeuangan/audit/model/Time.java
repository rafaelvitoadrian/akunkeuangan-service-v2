package com.vito.akunkeuangan.audit.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import lombok.Generated;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

public class Time implements Comparable<Time>, Serializable {

    private LocalDateTime timeStamp;
    private Integer nanoSeconds;

    public static Time of(ZonedDateTime zonedDateTime) {
        return new Time(zonedDateTime.toLocalDateTime(), zonedDateTime.getNano());
    }

    public int compareTo(Time o) {
        if (o == null) {
            return 1;
        } else {
            int comparison = this.getTimeStamp().compareTo(o.getTimeStamp());
            return comparison == 0 ? this.getNanoSeconds().compareTo(o.getNanoSeconds()) : comparison;
        }
    }

    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this, new String[0]);
    }

    public boolean equals(Object obj) {
        return EqualsBuilder.reflectionEquals(this, obj, new String[0]);
    }

    @Generated
    public static TimeBuilder builder() {
        return new TimeBuilder();
    }

    @Generated
    Time() {
    }

    @Generated
    private Time(LocalDateTime timeStamp, Integer nanoSeconds) {
        this.timeStamp = timeStamp;
        this.nanoSeconds = nanoSeconds;
    }

    @Generated
    public LocalDateTime getTimeStamp() {
        return this.timeStamp;
    }

    @Generated
    public Integer getNanoSeconds() {
        return this.nanoSeconds;
    }

    @Generated
    public String toString() {
        LocalDateTime var10000 = this.getTimeStamp();
        return "Time(timeStamp=" + var10000 + ", nanoSeconds=" + this.getNanoSeconds() + ")";
    }

    @Generated
    public static class TimeBuilder {

        @Generated
        private LocalDateTime timeStamp;
        @Generated
        private Integer nanoSeconds;

        @Generated
        TimeBuilder() {
        }

        @Generated
        public TimeBuilder timeStamp(LocalDateTime timeStamp) {
            this.timeStamp = timeStamp;
            return this;
        }

        @Generated
        public TimeBuilder nanoSeconds(Integer nanoSeconds) {
            this.nanoSeconds = nanoSeconds;
            return this;
        }

        @Generated
        public Time build() {
            return new Time(this.timeStamp, this.nanoSeconds);
        }

        @Generated
        public String toString() {
            return "Time.TimeBuilder(timeStamp=" + this.timeStamp + ", nanoSeconds=" + this.nanoSeconds + ")";
        }
    }
}

