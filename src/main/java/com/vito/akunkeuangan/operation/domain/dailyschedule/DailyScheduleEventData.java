package com.vito.akunkeuangan.operation.domain.dailyschedule;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.Generated;

public class DailyScheduleEventData {
    public static final int DEFAULT_TIMEOUT = 300;
    private long scheduledEventId;
    private long calendarId;
    private String beanName;
    private String name;
    private String applicationEvent;
    private String uniqueName;
    private Integer timeoutInSeconds;
    private boolean isNonTransactional;
    private LocalDateTime scheduledTime;
    private LocalDate day;
    private LocalDate latestScheduledDay;
    private Set<EventParameter> parameters;

    public Integer getTimeoutWithDefault() {
        return this.timeoutInSeconds == null ? 300 : this.timeoutInSeconds;
    }

    public Set<EventParameter> getParameters() {
        return (Set)Optional.ofNullable(this.parameters).orElse(Collections.emptySet());
    }

    public Optional<EventParameter> getParameter(String paramName) {
        return this.getParameters().stream().filter((param) -> {
            return param.getName().equals(paramName);
        }).findFirst();
    }

    public <N> Set<N> getTransformedParameterValues(String name, Function<String, N> valueTransformationFunction) {
        return (Set)this.getParameters().stream().filter((param) -> {
            return param.getName().equals(name);
        }).map(EventParameter::getValue).map(valueTransformationFunction).collect(Collectors.toSet());
    }

    public LocalDateTime getDeadline() {
        return LocalDateTime.now().plusSeconds((long)this.timeoutInSeconds);
    }

    public Optional<LocalDate> getLatestScheduledDay() {
        return Optional.ofNullable(this.latestScheduledDay);
    }

    @Generated
    DailyScheduleEventData(long scheduledEventId, long calendarId, String beanName, String name, String applicationEvent, String uniqueName, Integer timeoutInSeconds, boolean isNonTransactional, LocalDateTime scheduledTime, LocalDate day, LocalDate latestScheduledDay, Set<EventParameter> parameters) {
        this.scheduledEventId = scheduledEventId;
        this.calendarId = calendarId;
        this.beanName = beanName;
        this.name = name;
        this.applicationEvent = applicationEvent;
        this.uniqueName = uniqueName;
        this.timeoutInSeconds = timeoutInSeconds;
        this.isNonTransactional = isNonTransactional;
        this.scheduledTime = scheduledTime;
        this.day = day;
        this.latestScheduledDay = latestScheduledDay;
        this.parameters = parameters;
    }

    @Generated
    public static DailyScheduleEventDataBuilder builder() {
        return new DailyScheduleEventDataBuilder();
    }

    @Generated
    public long getScheduledEventId() {
        return this.scheduledEventId;
    }

    @Generated
    public long getCalendarId() {
        return this.calendarId;
    }

    @Generated
    public String getBeanName() {
        return this.beanName;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    @Generated
    public String getApplicationEvent() {
        return this.applicationEvent;
    }

    @Generated
    public String getUniqueName() {
        return this.uniqueName;
    }

    @Generated
    public Integer getTimeoutInSeconds() {
        return this.timeoutInSeconds;
    }

    @Generated
    public boolean isNonTransactional() {
        return this.isNonTransactional;
    }

    @Generated
    public LocalDateTime getScheduledTime() {
        return this.scheduledTime;
    }

    @Generated
    public LocalDate getDay() {
        return this.day;
    }

    @Generated
    public static class DailyScheduleEventDataBuilder {
        @Generated
        private long scheduledEventId;
        @Generated
        private long calendarId;
        @Generated
        private String beanName;
        @Generated
        private String name;
        @Generated
        private String applicationEvent;
        @Generated
        private String uniqueName;
        @Generated
        private Integer timeoutInSeconds;
        @Generated
        private boolean isNonTransactional;
        @Generated
        private LocalDateTime scheduledTime;
        @Generated
        private LocalDate day;
        @Generated
        private LocalDate latestScheduledDay;
        @Generated
        private Set<EventParameter> parameters;

        @Generated
        DailyScheduleEventDataBuilder() {
        }

        @Generated
        public DailyScheduleEventDataBuilder scheduledEventId(long scheduledEventId) {
            this.scheduledEventId = scheduledEventId;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder calendarId(long calendarId) {
            this.calendarId = calendarId;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder beanName(String beanName) {
            this.beanName = beanName;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder name(String name) {
            this.name = name;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder applicationEvent(String applicationEvent) {
            this.applicationEvent = applicationEvent;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder uniqueName(String uniqueName) {
            this.uniqueName = uniqueName;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder timeoutInSeconds(Integer timeoutInSeconds) {
            this.timeoutInSeconds = timeoutInSeconds;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder isNonTransactional(boolean isNonTransactional) {
            this.isNonTransactional = isNonTransactional;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder scheduledTime(LocalDateTime scheduledTime) {
            this.scheduledTime = scheduledTime;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder day(LocalDate day) {
            this.day = day;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder latestScheduledDay(LocalDate latestScheduledDay) {
            this.latestScheduledDay = latestScheduledDay;
            return this;
        }

        @Generated
        public DailyScheduleEventDataBuilder parameters(Set<EventParameter> parameters) {
            this.parameters = parameters;
            return this;
        }

        @Generated
        public DailyScheduleEventData build() {
            return new DailyScheduleEventData(this.scheduledEventId, this.calendarId, this.beanName, this.name, this.applicationEvent, this.uniqueName, this.timeoutInSeconds, this.isNonTransactional, this.scheduledTime, this.day, this.latestScheduledDay, this.parameters);
        }

        @Generated
        public String toString() {
            return "DailyScheduleEventData.DailyScheduleEventDataBuilder(scheduledEventId=" + this.scheduledEventId + ", calendarId=" + this.calendarId + ", beanName=" + this.beanName + ", name=" + this.name + ", applicationEvent=" + this.applicationEvent + ", uniqueName=" + this.uniqueName + ", timeoutInSeconds=" + this.timeoutInSeconds + ", isNonTransactional=" + this.isNonTransactional + ", scheduledTime=" + this.scheduledTime + ", day=" + this.day + ", latestScheduledDay=" + this.latestScheduledDay + ", parameters=" + this.parameters + ")";
        }
    }

    public static final class EventParameter {
        private final String name;
        private final String value;
//        private final CashAccountPO cashAccount;
//        private final SecuritiesAccountPO securitiesAccount;
//        private final ReconciliationTypePO reconciliationType;
//        private final CurrencyPO currency;

        @Generated
        EventParameter(String name, String value) {
            this.name = name;
            this.value = value;
//            this.cashAccount = cashAccount;
//            this.securitiesAccount = securitiesAccount;
//            this.reconciliationType = reconciliationType;
//            this.currency = currency;
        }

        @Generated
        public static EventParameterBuilder builder() {
            return new EventParameterBuilder();
        }

        @Generated
        public String getName() {
            return this.name;
        }

        @Generated
        public String getValue() {
            return this.value;
        }

//        @Generated
//        public CashAccountPO getCashAccount() {
//            return this.cashAccount;
//        }
//
//        @Generated
//        public SecuritiesAccountPO getSecuritiesAccount() {
//            return this.securitiesAccount;
//        }
//
//        @Generated
//        public ReconciliationTypePO getReconciliationType() {
//            return this.reconciliationType;
//        }
//
//        @Generated
//        public CurrencyPO getCurrency() {
//            return this.currency;
//        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof EventParameter)) {
                return false;
            } else {
                EventParameter other = (EventParameter)o;
                Object this$name = this.getName();
                Object other$name = other.getName();
                if (this$name == null) {
                    if (other$name != null) {
                        return false;
                    }
                } else if (!this$name.equals(other$name)) {
                    return false;
                }

                label73: {
                    Object this$value = this.getValue();
                    Object other$value = other.getValue();
                    if (this$value == null) {
                        if (other$value == null) {
                            break label73;
                        }
                    } else if (this$value.equals(other$value)) {
                        break label73;
                    }

                    return false;
                }

//                Object this$cashAccount = this.getCashAccount();
//                Object other$cashAccount = other.getCashAccount();
//                if (this$cashAccount == null) {
//                    if (other$cashAccount != null) {
//                        return false;
//                    }
//                } else if (!this$cashAccount.equals(other$cashAccount)) {
//                    return false;
//                }
//
//                label59: {
//                    Object this$securitiesAccount = this.getSecuritiesAccount();
//                    Object other$securitiesAccount = other.getSecuritiesAccount();
//                    if (this$securitiesAccount == null) {
//                        if (other$securitiesAccount == null) {
//                            break label59;
//                        }
//                    } else if (this$securitiesAccount.equals(other$securitiesAccount)) {
//                        break label59;
//                    }
//
//                    return false;
//                }
//
//                Object this$reconciliationType = this.getReconciliationType();
//                Object other$reconciliationType = other.getReconciliationType();
//                if (this$reconciliationType == null) {
//                    if (other$reconciliationType != null) {
//                        return false;
//                    }
//                } else if (!this$reconciliationType.equals(other$reconciliationType)) {
//                    return false;
//                }
//
//                Object this$currency = this.getCurrency();
//                Object other$currency = other.getCurrency();
//                if (this$currency == null) {
//                    if (other$currency != null) {
//                        return false;
//                    }
//                } else if (!this$currency.equals(other$currency)) {
//                    return false;
//                }

                return true;
            }
        }

        @Generated
        public int hashCode() {
            boolean PRIME = true;
            int result = 1;
            Object $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            Object $value = this.getValue();
            result = result * 59 + ($value == null ? 43 : $value.hashCode());
//            Object $cashAccount = this.getCashAccount();
//            result = result * 59 + ($cashAccount == null ? 43 : $cashAccount.hashCode());
//            Object $securitiesAccount = this.getSecuritiesAccount();
//            result = result * 59 + ($securitiesAccount == null ? 43 : $securitiesAccount.hashCode());
//            Object $reconciliationType = this.getReconciliationType();
//            result = result * 59 + ($reconciliationType == null ? 43 : $reconciliationType.hashCode());
//            Object $currency = this.getCurrency();
//            result = result * 59 + ($currency == null ? 43 : $currency.hashCode());
            return result;
        }

//        @Generated
//        public String toString() {
//            String var10000 = this.getName();
//            return "DailyScheduleEventData.EventParameter(name=" + var10000 + ", value=" + this.getValue() + ", cashAccount=" + this.getCashAccount() + ", securitiesAccount=" + this.getSecuritiesAccount() + ", reconciliationType=" + this.getReconciliationType() + ", currency=" + this.getCurrency() + ")";
//        }

        @Generated
        public static class EventParameterBuilder {
            @Generated
            private String name;
            @Generated
            private String value;
//            @Generated
//            private CashAccountPO cashAccount;
//            @Generated
//            private SecuritiesAccountPO securitiesAccount;
//            @Generated
//            private ReconciliationTypePO reconciliationType;
//            @Generated
//            private CurrencyPO currency;

            @Generated
            EventParameterBuilder() {
            }

            @Generated
            public EventParameterBuilder name(String name) {
                this.name = name;
                return this;
            }

            @Generated
            public EventParameterBuilder value(String value) {
                this.value = value;
                return this;
            }

//            @Generated
//            public EventParameterBuilder cashAccount(CashAccountPO cashAccount) {
//                this.cashAccount = cashAccount;
//                return this;
//            }
//
//            @Generated
//            public EventParameterBuilder securitiesAccount(SecuritiesAccountPO securitiesAccount) {
//                this.securitiesAccount = securitiesAccount;
//                return this;
//            }
//
//            @Generated
//            public EventParameterBuilder reconciliationType(ReconciliationTypePO reconciliationType) {
//                this.reconciliationType = reconciliationType;
//                return this;
//            }
//
//            @Generated
//            public EventParameterBuilder currency(CurrencyPO currency) {
//                this.currency = currency;
//                return this;
//            }

            @Generated
            public EventParameter build() {
                return new EventParameter(this.name, this.value);
            }

        }
    }
}


