package com.vito.akunkeuangan.model.business.format;

import com.vito.akunkeuangan.model.business.BusinessProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.TimeZone;
@Component
public class LocalDateTimeFormatter implements BusinessProperties.ValueFormatter {
    public LocalDateTimeFormatter() {
    }

    public String asString(Object businessProperty) {
        if (!this.canFormat(businessProperty)) {
            return null;
        } else {
            ZonedDateTime zoned = ZonedDateTime.of((LocalDateTime)businessProperty, TimeZone.getDefault().toZoneId());
            return zoned.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        }
    }

    public boolean canFormat(Object businessProperty) {
        return businessProperty instanceof LocalDateTime;
    }
}