package com.vito.akunkeuangan.audit.repository.sql;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.vito.akunkeuangan.audit.model.EventEntry;
import com.vito.akunkeuangan.audit.util.CompressionUtil;
import org.springframework.jdbc.core.RowMapper;

public class EventEntryMapper implements RowMapper<EventEntry> {

    public EventEntryMapper() {
    }

    public EventEntry mapRow(ResultSet rs, int i) throws SQLException {
        byte[] blob = rs.getBytes("compresseddata");
        return EventEntry.builder().entryId(rs.getLong("entryId")).businessIdentifier(rs.getString("businessidentifier")).data((String) CompressionUtil.getUncompressedString(blob).orElse(rs.getString("data"))).compressedData(blob).entityId(rs.getLong("entityid")).entityName(rs.getString("entityname")).eventId(rs.getString("eventid")).masterId(rs.getLong("masterid")).name(rs.getString("evententryname")).nanoSecondsOnTimestamp(rs.getInt("nanosecondsontimestamp")).revisionId(rs.getLong("revisionid")).timeStamp(SqlLocalDateTimeConverter.convert(rs.getTimestamp("timeStamp"))).build();
    }
}
