package com.vito.akunkeuangan.audit.repository.sql;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.vito.akunkeuangan.audit.model.AuditEvent;
import org.springframework.jdbc.core.RowMapper;

/**
 *
 * @author Vito
 */
class AuditEventMapper implements RowMapper<AuditEvent> {

    AuditEventMapper() {
    }

    public AuditEvent mapRow(ResultSet rs, int row) throws SQLException {
        return AuditEvent.builder().id(rs.getString("id")).name(rs.getString("name")).nanoSecondsOnTimestamp(rs.getInt("nanosecondsontimestamp")).parentId(rs.getString("parentid")).participantMainId(rs.getString("participantmainid")).remoteHost(rs.getString("remotehost")).timeStamp(SqlLocalDateTimeConverter.convert(rs.getTimestamp("timeStamp"))).type(rs.getString("type")).userName(rs.getString("username")).build();
    }
}
