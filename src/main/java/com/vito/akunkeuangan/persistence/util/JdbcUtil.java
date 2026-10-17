package com.vito.akunkeuangan.persistence.util;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.function.Function;

import com.vito.akunkeuangan.common.ExceptionUtils;
import com.vito.akunkeuangan.common.util.execption.AkunException;
import com.vito.akunkeuangan.server.util.i18n.ErrorMessages;
import lombok.Generated;
import org.jetbrains.annotations.Contract;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JdbcUtil {
    @Generated
    private static final Logger log = LoggerFactory.getLogger(JdbcUtil.class);
    private static final long QUERY_DEADLINE_PERIOD_IN_SECONDS = 0L;
    private static final int QUERY_TIMEOUT = getQueryTimeout();
    private static final int LONG_QUERY_TIMEOUT;
    public static final Function<String, String> ALIAS_RESOLVER;

    static int getQueryTimeout() {
        String value = System.getProperty("jdbc.preparedstatement.query.timeout", "0");

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException var2) {
            log.error("Unparsable JDBC query timeout {}", value);
            return 0;
        }
    }

    public static PreparedStatement createPreparedStatement(Connection connection, String sql) throws SQLException {
        checkDatabaseConnection(connection);
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        return getStatementWithQueryTimeout(preparedStatement);
    }

    public static PreparedStatement createPreparedStatement(Connection connection, String sql, String[] columnNames) throws SQLException {
        checkDatabaseConnection(connection);
        PreparedStatement preparedStatement = connection.prepareStatement(sql, columnNames);
        return getStatementWithQueryTimeout(preparedStatement);
    }

    private static PreparedStatement getStatementWithQueryTimeout(PreparedStatement preparedStatement) throws SQLException {
        preparedStatement.setQueryTimeout(QUERY_TIMEOUT);
        return preparedStatement;
    }

    @Contract("null -> fail")
    private static void checkDatabaseConnection(Connection connection) {
        ExceptionUtils.whenTrue(connection == null, () -> {
            return new IllegalStateException(ErrorMessages.msg("database.connection.is.null"));
        });
    }

    public static PreparedStatement createPreparedStatementWithExplicitTimeout(Connection connection, String sql, int jdbcQueryTimeoutInSeconds) throws SQLException {
        checkDatabaseConnection(connection);
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setQueryTimeout(jdbcQueryTimeoutInSeconds);
        return preparedStatement;
    }

    public static PreparedStatement createPreparedStatementWithExplicitTimeout(Connection connection, String sql, String[] columnNames, int jdbcQueryTimeoutInSeconds) throws SQLException {
        checkDatabaseConnection(connection);
        PreparedStatement preparedStatement = connection.prepareStatement(sql, columnNames);
        preparedStatement.setQueryTimeout(jdbcQueryTimeoutInSeconds);
        return preparedStatement;
    }

    public static PreparedStatement createPreparedStatementWithLongTimeout(Connection connection, String sql) throws SQLException {
        return createPreparedStatementWithExplicitTimeout(connection, sql, LONG_QUERY_TIMEOUT);
    }

    public static PreparedStatement createPreparedStatementWithDeadline(Connection connection, String sql, LocalDateTime deadline) throws SQLException {
        checkDatabaseConnection(connection);
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        long remainingTimeInSeconds = ChronoUnit.SECONDS.between(LocalDateTime.now(), deadline);
        if (remainingTimeInSeconds > 0L) {
            preparedStatement.setQueryTimeout((int)remainingTimeInSeconds);
            return preparedStatement;
        } else {
            throw new AkunException("Could not generate a prepared statement, reached deadline for execution!");
        }
    }

    public static int toInt(boolean in) {
        return in ? 1 : 0;
    }

    public static boolean toBoolean(int in) {
        return in == 1;
    }

    public static void setNullableBigInt(PreparedStatement statement, int parameterIndex, Long value) throws SQLException {
        setNullableLong(statement, parameterIndex, -5, value);
    }

    public static void setNullableNumeric(PreparedStatement statement, int parameterIndex, Long value) throws SQLException {
        setNullableLong(statement, parameterIndex, 2, value);
    }

    public static void setNullableDecimal(PreparedStatement statement, int parameterIndex, BigDecimal value) throws SQLException {
        if (value == null) {
            statement.setNull(parameterIndex, 3);
        } else {
            statement.setBigDecimal(parameterIndex, value);
        }

    }

    public static void setNullableInteger(PreparedStatement statement, int parameterIndex, Long value) throws SQLException {
        setNullableLong(statement, parameterIndex, 4, value);
    }

    public static void setNullableLong(PreparedStatement statement, int parameterIndex, int sqlType, Long value) throws SQLException {
        if (value == null) {
            statement.setNull(parameterIndex, sqlType);
        } else {
            statement.setLong(parameterIndex, value);
        }

    }

    public static void setNullableVarChar(PreparedStatement statement, int index, String parameter) throws SQLException {
        if (parameter != null) {
            statement.setString(index, parameter);
        } else {
            statement.setNull(index, 12);
        }

    }

    public static void setNullableTimestamp(PreparedStatement ps, int parameterIndex, LocalDateTime date) throws SQLException {
        if (date != null) {
            ps.setTimestamp(parameterIndex, toTimestamp(date));
        } else {
            ps.setNull(parameterIndex, 93);
        }

    }

    public static Long getNullableLong(ResultSet rs, String column) throws SQLException {
        long result = rs.getLong(column);
        return result == 0L && rs.wasNull() ? null : result;
    }

    public static Long getNullableLong(ResultSet rs, int index) throws SQLException {
        long result = rs.getLong(index);
        return result == 0L && rs.wasNull() ? null : result;
    }

    public static BigDecimal getNullableDecimal(ResultSet rs, String column) throws SQLException {
        BigDecimal result = rs.getBigDecimal(column);
        if (result == null || rs.wasNull()) {
            result = null;
        }

        return result;
    }

    public static BigDecimal getNullableDecimal(ResultSet rs, int index) throws SQLException {
        BigDecimal result = rs.getBigDecimal(index);
        if (result == null || rs.wasNull()) {
            result = null;
        }

        return result;
    }

    public static Boolean getNullableBoolean(ResultSet rs, String column) throws SQLException {
        Boolean result = rs.getBoolean(column);
        if (result == null || rs.wasNull()) {
            result = null;
        }

        return result;
    }

    public static Boolean getNullableBoolean(ResultSet rs, int index) throws SQLException {
        Boolean result = rs.getBoolean(index);
        if (result == null || rs.wasNull()) {
            result = null;
        }

        return result;
    }

    public static Date toSqlDate(LocalDate localDate) {
        return localDate == null ? null : Date.valueOf(localDate);
    }

    public static Timestamp toTimestamp(LocalDateTime date) {
        return date == null ? null : Timestamp.valueOf(date);
    }

    public static LocalDate getNullableLocalDate(ResultSet rs, String columnName) throws SQLException {
        Date date = rs.getDate(columnName);
        return date == null ? null : date.toLocalDate();
    }

    public static LocalDate getNullableLocalDate(ResultSet rs, int index) throws SQLException {
        Date date = rs.getDate(index);
        return date == null ? null : date.toLocalDate();
    }

    public static LocalDateTime getNullableLocalDateTime(ResultSet rs, String columnName) throws SQLException {
        Timestamp date = rs.getTimestamp(columnName);
        return date == null ? null : date.toLocalDateTime();
    }

    public static LocalDateTime getNullableLocalDateTime(ResultSet rs, int index) throws SQLException {
        Timestamp date = rs.getTimestamp(index);
        return date == null ? null : date.toLocalDateTime();
    }

    public static LocalDateTime toLocalDateTime(Timestamp timestamp) {
        return timestamp == null ? null : timestamp.toLocalDateTime();
    }

    public static LocalDate toLocalDate(Date sqlDate) {
        return sqlDate == null ? null : sqlDate.toLocalDate();
    }

    public static LocalTime toLocalTime(Time sqlTime) {
        return sqlTime == null ? null : sqlTime.toLocalTime();
    }

    public static int getDefaultQueryTimeout() {
        return QUERY_TIMEOUT;
    }

    public static LocalDateTime getDefaultQueryDeadline() {
        return LocalDateTime.now().plusSeconds((long)QUERY_TIMEOUT);
    }

    @Generated
    private JdbcUtil() {
    }

    static {
        LONG_QUERY_TIMEOUT = QUERY_TIMEOUT * 2;
        ALIAS_RESOLVER = (in) -> {
            return in.contains(" as ") ? in.substring(in.indexOf(" as ") + 4, in.length()) : in;
        };
    }
}

