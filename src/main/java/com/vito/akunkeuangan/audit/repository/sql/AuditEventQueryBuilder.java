package com.vito.akunkeuangan.audit.repository.sql;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Set;

import com.vito.akunkeuangan.audit.model.EventSearch;
import lombok.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuditEventQueryBuilder {

    @Generated
    private static final Logger log = LoggerFactory.getLogger(AuditEventQueryBuilder.class);
    static final String EVENTID_ALIAS = "id";
    static final String EVENTNAME_ALIAS = "name";
    static final String EVENTTYPE_ALIAS = "type";
    static final String EVENTTIMESTAMP_ALIAS = "timeStamp";
    protected static final String FIND_AUDIT_EVENTS = "select distinct ae.eventid as id, ae.eventname as name, ae.eventtype as type, ae.parentid, ae.username, ae.participantmainid, ae.eventtimestamp as timeStamp, ae.nanosecondsontimestamp, ae.remotehost FROM auditevent ae ";
    protected static final String INNER_JOIN = "INNER JOIN auditevententry aeEntry ON ae.eventid = aeEntry.eventid ";
    private static final String FIND_AUDIT_EVENTS_WITH_ENTRY_PARAMS = "select distinct ae.eventid as id, ae.eventname as name, ae.eventtype as type, ae.parentid, ae.username, ae.participantmainid, ae.eventtimestamp as timeStamp, ae.nanosecondsontimestamp, ae.remotehost FROM auditevent ae INNER JOIN auditevententry aeEntry ON ae.eventid = aeEntry.eventid ";
    protected static final int LIMIT = 1000;
    private final SqlQueryBuilderHelper sqlQueryBuilderHelper;

    public AuditEventQueryBuilder(EventSearch eventSearch) {
        this.sqlQueryBuilderHelper = new SqlQueryBuilderHelper(eventSearch);
    }

    public String build(SqlDialect dialect) {
        this.appendBase();
        this.sqlQueryBuilderHelper.appendWhere();
        this.appendEventId();
        this.appendEventName();
        this.appendEventType();
        this.appendUser();
        this.appendParticipant();
        this.appendFrom();
        this.appendTo();
        this.appendSearchWithEventEntries();
        this.appendOrderBy();
        return dialect.addLimit(this.sqlQueryBuilderHelper.getSql().toString(), this.getLimit());
    }

    private int getLimit() {
        return this.sqlQueryBuilderHelper.getEventSearch().getLimit() < 1 ? 1000 : this.sqlQueryBuilderHelper.getEventSearch().getLimit();
    }

    private void appendBase() {
        this.sqlQueryBuilderHelper.setSql(new StringBuilder());
        this.sqlQueryBuilderHelper.setSql(this.sqlQueryBuilderHelper.haveEntryParams() ? this.sqlQueryBuilderHelper.getSql().append("select distinct ae.eventid as id, ae.eventname as name, ae.eventtype as type, ae.parentid, ae.username, ae.participantmainid, ae.eventtimestamp as timeStamp, ae.nanosecondsontimestamp, ae.remotehost FROM auditevent ae INNER JOIN auditevententry aeEntry ON ae.eventid = aeEntry.eventid ") : this.sqlQueryBuilderHelper.getSql().append("select distinct ae.eventid as id, ae.eventname as name, ae.eventtype as type, ae.parentid, ae.username, ae.participantmainid, ae.eventtimestamp as timeStamp, ae.nanosecondsontimestamp, ae.remotehost FROM auditevent ae "));
    }

    private void appendOrderBy() {
        this.sqlQueryBuilderHelper.getSql().append(" ORDER BY ae.eventtimestamp DESC, ae.nanosecondsontimestamp DESC ");
    }

    private void appendEventId() {
        String eventID = this.sqlQueryBuilderHelper.getEventSearch().getId();
        if (eventID != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("ae.eventid");
            this.sqlQueryBuilderHelper.sqlLIKE("id", eventID);
        }

    }

    private void appendEventName() {
        String eventName = this.sqlQueryBuilderHelper.getEventSearch().getName();
        if (eventName != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(ae.eventname)");
            this.sqlQueryBuilderHelper.sqlLIKE("eventName", eventName);
        }

    }

    private void appendEventType() {
        Set<String> eventTypes = this.sqlQueryBuilderHelper.getEventSearch().getEventType();
        if (eventTypes != null && !eventTypes.isEmpty()) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("ae.eventtype in (");
            this.sqlQueryBuilderHelper.sqlIN("eventtype", eventTypes);
            this.sqlQueryBuilderHelper.getSql().append(")");
        }

    }

    private void appendUser() {
        String user = this.sqlQueryBuilderHelper.getEventSearch().getUser();
        if (user != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(ae.username)");
            this.sqlQueryBuilderHelper.sqlLIKE("username", user.toLowerCase());
        }

    }

    private void appendParticipant() {
        String participant = this.sqlQueryBuilderHelper.getEventSearch().getParticipant();
        if (participant != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(ae.participantmainid)");
            this.sqlQueryBuilderHelper.sqlLIKE("participant", participant.toLowerCase());
        }

    }

    private void appendFrom() {
        LocalDateTime from = this.sqlQueryBuilderHelper.getEventSearch().getFrom();
        if (from != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("ae.eventtimestamp >= :from");
            this.sqlQueryBuilderHelper.getSqlParams().put("from", Timestamp.valueOf(from));
        }

    }

    private void appendTo() {
        LocalDateTime to = this.sqlQueryBuilderHelper.getEventSearch().getTo();
        if (to != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("ae.eventtimestamp <= :to");
            this.sqlQueryBuilderHelper.getSqlParams().put("to", Timestamp.valueOf(to));
        }

    }

    private void appendSearchWithEventEntries() {
        if (this.sqlQueryBuilderHelper.haveEntryParams()) {
            this.appendBusinessId();
            this.appendBusinessEntityName();
            this.appendEntryNames();
        }

    }

    private void appendBusinessId() {
        String businessId = this.sqlQueryBuilderHelper.haveEntryParams() ? this.sqlQueryBuilderHelper.getEventEntrySearch().getBusinessId() : null;
        if (businessId != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(aeEntry.businessidentifier)");
            this.sqlQueryBuilderHelper.sqlLIKE("businessId", businessId);
        }

    }

    private void appendBusinessEntityName() {
        String businessEntityName = this.sqlQueryBuilderHelper.haveEntryParams() ? this.sqlQueryBuilderHelper.getEventEntrySearch().getBusinessEntityName() : null;
        if (businessEntityName != null) {
            this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
            this.sqlQueryBuilderHelper.getSql().append("LOWER(aeEntry.entityname)");
            this.sqlQueryBuilderHelper.sqlLIKE("businessEntityName", businessEntityName);
        }

    }

    private void appendEntryNames() {
        Set<String> entryNamesSet = this.sqlQueryBuilderHelper.haveEntryParams() ? this.sqlQueryBuilderHelper.getEventEntrySearch().getEntryNames() : null;
        if (entryNamesSet != null && !entryNamesSet.isEmpty()) {
            if (entryNamesSet.size() == 1) {
                this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
                this.sqlQueryBuilderHelper.getSql().append("LOWER(aeEntry.entryname)");
                this.sqlQueryBuilderHelper.sqlLIKE("entryname", (String) entryNamesSet.stream().findFirst().orElse(""));
            } else {
                this.sqlQueryBuilderHelper.getSql().append(this.sqlQueryBuilderHelper.and());
                this.sqlQueryBuilderHelper.getSql().append("aeEntry.entryname in (");
                this.sqlQueryBuilderHelper.sqlIN("entryname", entryNamesSet);
                this.sqlQueryBuilderHelper.getSql().append(")");
            }

        }
    }

    public SqlQueryBuilderHelper getSqlQueryBuilderHelper() {
        return this.sqlQueryBuilderHelper;
    }
}

