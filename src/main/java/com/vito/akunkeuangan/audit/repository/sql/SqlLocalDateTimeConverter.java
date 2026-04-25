package com.vito.akunkeuangan.audit.repository.sql;

import com.vito.akunkeuangan.audit.execption.AuditException;

import java.sql.Timestamp;
import java.time.LocalDateTime;

public class SqlLocalDateTimeConverter {

    private static final String DATA_TYPE_CONVERSION_ERROR_MSG = "Failed data-type conversion from database to java-object: ";

    private SqlLocalDateTimeConverter() {
    }

    public static LocalDateTime convert(Timestamp timestamp) {
        if (timestamp == null) {
            return null;
        } else {
            try {
                return DateTimeUtils.toLocalDateTime(timestamp);
            } catch (Exception var2) {
                throw new AuditException("Failed data-type conversion from database to java-object:  Data:" + timestamp, var2);
            }
        }
    }

    public static Timestamp toDatabaseParam(LocalDateTime ldt) {
        return ldt == null ? null : DateTimeUtils.toTimestamp(ldt);
    }
}

