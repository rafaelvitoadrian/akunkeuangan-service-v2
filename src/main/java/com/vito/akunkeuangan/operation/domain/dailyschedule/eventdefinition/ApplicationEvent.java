package com.vito.akunkeuangan.operation.domain.dailyschedule.eventdefinition;


import java.io.Serializable;
import java.time.LocalDate;
import lombok.Generated;

public final class ApplicationEvent implements Serializable {
    private final String name;
    private final LocalDate day;

    public boolean isSweepOutComplete() {
        return ApplicationEvent.Names.SWEEP_OUT_COMPLETE.name().equals(this.name);
    }

    public boolean isStartOfDay() {
        return ApplicationEvent.Names.START_OF_DAY.name().equals(this.name);
    }

    public static ApplicationEvent startOfDayFor(LocalDate day) {
        return builder().name(ApplicationEvent.Names.START_OF_DAY.name()).day(day).build();
    }

    public static ApplicationEvent sweepOutCompleteFor(LocalDate day) {
        return builder().name(ApplicationEvent.Names.SWEEP_OUT_COMPLETE.name()).day(day).build();
    }

    @Generated
    ApplicationEvent(String name, LocalDate day) {
        this.name = name;
        this.day = day;
    }

    @Generated
    public static ApplicationEventBuilder builder() {
        return new ApplicationEventBuilder();
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public LocalDate getDay() {
        return this.day;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof ApplicationEvent)) {
            return false;
        } else {
            ApplicationEvent other = (ApplicationEvent)o;
            Object this$name = this.getName();
            Object other$name = other.getName();
            if (this$name == null) {
                if (other$name != null) {
                    return false;
                }
            } else if (!this$name.equals(other$name)) {
                return false;
            }

            Object this$day = this.getDay();
            Object other$day = other.getDay();
            if (this$day == null) {
                if (other$day != null) {
                    return false;
                }
            } else if (!this$day.equals(other$day)) {
                return false;
            }

            return true;
        }
    }

    @Generated
    public int hashCode() {
        boolean PRIME = true;
        int result = 1;
        Object $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Object $day = this.getDay();
        result = result * 59 + ($day == null ? 43 : $day.hashCode());
        return result;
    }

    @Generated
    public String toString() {
        String var10000 = this.getName();
        return "ApplicationEvent(name=" + var10000 + ", day=" + this.getDay() + ")";
    }

    public static enum Names {
        START_OF_DAY,
        SWEEP_OUT_COMPLETE;

        private Names() {
        }
    }

    @Generated
    public static class ApplicationEventBuilder {
        @Generated
        private String name;
        @Generated
        private LocalDate day;

        @Generated
        ApplicationEventBuilder() {
        }

        @Generated
        public ApplicationEventBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public ApplicationEventBuilder day(LocalDate day) {
            this.day = day;
            return this;
        }

        @Generated
        public ApplicationEvent build() {
            return new ApplicationEvent(this.name, this.day);
        }

        @Generated
        public String toString() {
            return "ApplicationEvent.ApplicationEventBuilder(name=" + this.name + ", day=" + this.day + ")";
        }
    }
}


