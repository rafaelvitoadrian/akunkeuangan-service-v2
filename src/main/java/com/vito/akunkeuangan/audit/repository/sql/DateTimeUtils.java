package com.vito.akunkeuangan.audit.repository.sql;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import lombok.Generated;
import oracle.sql.TIMESTAMPTZ;
import oracle.sql.ZONEIDMAP;

public class DateTimeUtils {

    public static Timestamp toTimestamp(LocalDateTime date) {
        return date == null ? null : Timestamp.valueOf(date);
    }

    public static LocalDateTime toLocalDateTime(Timestamp timestamp) {
        return timestamp == null ? null : timestamp.toLocalDateTime();
    }

    public static LocalDateTime asLocalDateTime(TIMESTAMPTZ dbData) {
        return dbData == null ? null : asZonedDateTime(dbData).toLocalDateTime();
    }

    public static ZonedDateTime asZonedDateTime(TIMESTAMPTZ dbData) {
        if (dbData == null) {
            return null;
        } else {
            byte[] bytes = dbData.toBytes();
            OffsetDateTime utc = DateTimeUtils.OracleTimeBytesInterpreter.extractUtc(bytes);
            if (DateTimeUtils.OracleTimeBytesInterpreter.isFixedOffset(bytes)) {
                ZoneOffset offset = DateTimeUtils.OracleTimeBytesInterpreter.extractOffset(bytes);
                return utc.atZoneSameInstant(offset);
            } else {
                ZoneId zoneId = DateTimeUtils.OracleTimeBytesInterpreter.extractZoneId(bytes);
                return utc.atZoneSameInstant(zoneId);
            }
        }
    }

    @Generated
    private DateTimeUtils() {
    }

    static class OracleTimeBytesInterpreter {

        private static final byte REGIONIDBIT = -128;

        static OffsetDateTime extractUtc(byte[] bytes) {
            int year = (Byte.toUnsignedInt(bytes[0]) - 100) * 100 + (Byte.toUnsignedInt(bytes[1]) - 100);
            int month = bytes[2];
            int dayOfMonth = bytes[3];
            int hour = bytes[4] - 1;
            int minute = bytes[5] - 1;
            int second = bytes[6] - 1;
            int nanoOfSecond = Byte.toUnsignedInt(bytes[7]) << 24 | Byte.toUnsignedInt(bytes[8]) << 16 | Byte.toUnsignedInt(bytes[9]) << 8 | Byte.toUnsignedInt(bytes[10]);
            return OffsetDateTime.of(year, month, dayOfMonth, hour, minute, second, nanoOfSecond, ZoneOffset.UTC);
        }

        static boolean isFixedOffset(byte[] bytes) {
            return (bytes[11] & -128) == 0;
        }

        static ZoneOffset extractOffset(byte[] bytes) {
            return ZoneOffset.ofHoursMinutes(bytes[11] - 20, bytes[12] - 60);
        }

        static ZoneId extractZoneId(byte[] bytes) {
            int regionCode = (bytes[11] & 127) << 6;
            regionCode += (bytes[12] & 252) >> 2;
            return ZoneId.of(ZONEIDMAP.getRegion(regionCode));
        }

        @Generated
        private OracleTimeBytesInterpreter() {
        }
    }
}

