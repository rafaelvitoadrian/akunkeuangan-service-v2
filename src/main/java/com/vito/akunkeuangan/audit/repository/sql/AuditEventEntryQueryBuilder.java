package com.vito.akunkeuangan.audit.repository.sql;

import com.vito.akunkeuangan.audit.model.EventEntrySearch;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

public class AuditEventEntryQueryBuilder {

    static final String IDENT_AUDITEVENTENTRY_ALIAS = "entryId";
    static final String ENTRYNAME_ALIAS = "evententryname";
    static final String ENTRYTIMESTAMP_ALIAS = "timeStamp";
    private static final String COMMON_SELECT = "entry.ident_auditevententry as entryId, entry.eventid, entry.entryname evententryname, entry.entrytimestamp as timeStamp, entry.nanosecondsontimestamp, entry.businessidentifier, entry.entrydata as \"data\", entry.compressedentrydata as \"compresseddata\", entry.entityname, entry.masterid, entry.revisionid, entry.entityid ";
    private static final String SELECT_ORACLE = "select entry.ident_auditevententry as entryId, entry.eventid, entry.entryname evententryname, entry.entrytimestamp as timeStamp, entry.nanosecondsontimestamp, entry.businessidentifier, entry.entrydata as \"data\", entry.compressedentrydata as \"compresseddata\", entry.entityname, entry.masterid, entry.revisionid, entry.entityid ";
    private static final String SELECT_OTHER = "select distinct entry.ident_auditevententry as entryId, entry.eventid, entry.entryname evententryname, entry.entrytimestamp as timeStamp, entry.nanosecondsontimestamp, entry.businessidentifier, entry.entrydata as \"data\", entry.compressedentrydata as \"compresseddata\", entry.entityname, entry.masterid, entry.revisionid, entry.entityid ";
    private static final String FROM = "FROM auditevententry entry ";
    private static final String JOIN_AUDIT_EVENT = "INNER JOIN auditevent ae ON entry.eventid = ae.eventid ";
    protected static final int LIMIT = 1000;
    protected static final String SELECT_FROM_ORACLE = "select entry.ident_auditevententry as entryId, entry.eventid, entry.entryname evententryname, entry.entrytimestamp as timeStamp, entry.nanosecondsontimestamp, entry.businessidentifier, entry.entrydata as \"data\", entry.compressedentrydata as \"compresseddata\", entry.entityname, entry.masterid, entry.revisionid, entry.entityid FROM auditevententry entry INNER JOIN auditevent ae ON entry.eventid = ae.eventid ";
    protected static final String SELECT_FROM_OTHER = "select distinct entry.ident_auditevententry as entryId, entry.eventid, entry.entryname evententryname, entry.entrytimestamp as timeStamp, entry.nanosecondsontimestamp, entry.businessidentifier, entry.entrydata as \"data\", entry.compressedentrydata as \"compresseddata\", entry.entityname, entry.masterid, entry.revisionid, entry.entityid FROM auditevententry entry INNER JOIN auditevent ae ON entry.eventid = ae.eventid ";
    private final SqlQueryBuilderHelper sqlQueryBuilderHelper;

    protected AuditEventEntryQueryBuilder(EventEntrySearch eventEntrySearch) {
        this.sqlQueryBuilderHelper = new SqlQueryBuilderHelper(eventEntrySearch);
    }

    public String build(SqlDialect dialect) {
        this.sqlBase(dialect);
        this.sqlQueryBuilderHelper.appendWhere();
        this.appendEntryIDs();
        this.appendEventId();
        this.appendFrom();
        this.appendTo();
        this.appendUser();
        this.appendParticipant();
        this.appendBusinessId();
        this.appendBusinessEntityName();
        this.appendBusinessEntityId();
        this.appendData();
        this.appendEntryNames();
        this.sqlQueryBuilderHelper.getSql().append(" ORDER BY entry.entrytimestamp DESC, entry.nanosecondsontimestamp DESC ");
        return dialect.addLimit(this.sqlQueryBuilderHelper.getSql().toString(), this.getLimit());
    }

    private int getLimit() {
        return this.sqlQueryBuilderHelper.getEventEntrySearch().getLimit() < 1 ? 1000 : this.sqlQueryBuilderHelper.getEventEntrySearch().getLimit();
    }

    private void sqlBase(SqlDialect dialect) {
        if (dialect == SqlDialect.ORACLE) {
            this.sqlQueryBuilderHelper.setSql(new StringBuilder("select entry.ident_auditevententry as entryId, entry.eventid, entry.entryname evententryname, entry.entrytimestamp as timeStamp, entry.nanosecondsontimestamp, entry.businessidentifier, entry.entrydata as \"data\", entry.compressedentrydata as \"compresseddata\", entry.entityname, entry.masterid, entry.revisionid, entry.entityid FROM auditevententry entry INNER JOIN auditevent ae ON entry.eventid = ae.eventid "));
        } else {
            this.sqlQueryBuilderHelper.setSql(new StringBuilder("select distinct entry.ident_auditevententry as entryId, entry.eventid, entry.entryname evententryname, entry.entrytimestamp as timeStamp, entry.nanosecondsontimestamp, entry.businessidentifier, entry.entrydata as \"data\", entry.compressedentrydata as \"compresseddata\", entry.entityname, entry.masterid, entry.revisionid, entry.entityid FROM auditevententry entry INNER JOIN auditevent ae ON entry.eventid = ae.eventid "));
        }

    }

    private void appendEventId() {
        String eventId = this.sqlQueryBuilderHelper.getEventEntrySearch().getEventID();
        if (eventId != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("entry.eventid");
            this.sqlQueryBuilderHelper.sqlEquals("eventid", eventId);
        }

    }

    private void appendFrom() {
        LocalDateTime from = this.sqlQueryBuilderHelper.getEventEntrySearch().getFrom();
        if (from != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("entry.entrytimestamp >= :from");
            this.sqlQueryBuilderHelper.getSqlParams().put("from", Timestamp.valueOf(from));
        }

    }

    private void appendTo() {
        LocalDateTime to = this.sqlQueryBuilderHelper.getEventEntrySearch().getTo();
        if (to != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("entry.entrytimestamp <= :to");
            this.sqlQueryBuilderHelper.getSqlParams().put("to", Timestamp.valueOf(to));
        }

    }

    private void appendUser() {
        String user = this.sqlQueryBuilderHelper.haveEventParams() ? this.sqlQueryBuilderHelper.getEventSearch().getUser() : null;
        if (user != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(ae.username)");
            this.sqlQueryBuilderHelper.sqlLIKE("username", user.toLowerCase());
        }

    }

    private void appendParticipant() {
        String participant = this.sqlQueryBuilderHelper.haveEventParams() ? this.sqlQueryBuilderHelper.getEventSearch().getParticipant() : null;
        if (participant != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(ae.participantmainid)");
            this.sqlQueryBuilderHelper.sqlLIKE("participant", participant.toLowerCase());
        }

    }

    private void appendBusinessId() {
        String businessId = this.sqlQueryBuilderHelper.getEventEntrySearch().getBusinessId();
        if (businessId != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(entry.businessidentifier)");
            this.sqlQueryBuilderHelper.sqlLIKE("businessId", businessId.toLowerCase());
        }

    }

    private void appendBusinessEntityName() {
        String businessEntityName = this.sqlQueryBuilderHelper.getEventEntrySearch().getBusinessEntityName();
        if (businessEntityName != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(entry.entityname)");
            this.sqlQueryBuilderHelper.sqlLIKE("entityname", businessEntityName.toLowerCase());
        }

    }

    private void appendBusinessEntityId() {
        Long businessEntityId = this.sqlQueryBuilderHelper.getEventEntrySearch().getBusinessEntityId();
        if (businessEntityId != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("entry.entityid = :entityid");
            this.sqlQueryBuilderHelper.getSqlParams().put("entityid", businessEntityId);
        }

    }

    private void appendData() {
        String entryData = this.sqlQueryBuilderHelper.getEventEntrySearch().getEntryData();
        if (entryData != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(entry.entrydata)");
            this.sqlQueryBuilderHelper.sqlLIKE("entrydata", entryData.toLowerCase());
        }

    }

    private void appendEntryIDs() {
        Set<Long> entryIds = this.sqlQueryBuilderHelper.getEventEntrySearch().getEntryIDs();
        if (entryIds != null && !entryIds.isEmpty()) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("entry.ident_auditevententry in (");
            this.sqlQueryBuilderHelper.sqlIN("entryid", entryIds);
            this.sqlQueryBuilderHelper.getSql().append(")");
        }

    }

    private void appendEntryNames() {
        Set<String> entryNamesSet = this.sqlQueryBuilderHelper.getEventEntrySearch().getEntryNames();
        if (entryNamesSet != null && !entryNamesSet.isEmpty()) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("entry.entryname in (");
            this.sqlQueryBuilderHelper.sqlIN("entryname", entryNamesSet);
            this.sqlQueryBuilderHelper.getSql().append(")");
        }

    }

    public Map<String, Object> getSqlParams() {
        return this.sqlQueryBuilderHelper.getSqlParams();
    }
}

