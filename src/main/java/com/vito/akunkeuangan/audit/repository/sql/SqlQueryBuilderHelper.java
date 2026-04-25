package com.vito.akunkeuangan.audit.repository.sql;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.vito.akunkeuangan.audit.model.EventEntrySearch;
import com.vito.akunkeuangan.audit.model.EventSearch;
import lombok.Generated;

public class SqlQueryBuilderHelper {

    public static final String WHERE = "WHERE 1=1";
    public static final String AND = " AND ";
    private StringBuilder sql;
    private Map<String, Object> sqlParams = new HashMap();
    private EventEntrySearch eventEntrySearch;
    private EventSearch eventSearch;

    public SqlQueryBuilderHelper(EventSearch eventSearch) {
        this.eventSearch = eventSearch;
        this.eventEntrySearch = eventSearch.getByEntryValues();
    }

    public SqlQueryBuilderHelper(EventEntrySearch eventEntrySearch) {
        this.eventEntrySearch = eventEntrySearch;
        this.eventSearch = eventEntrySearch.getByEvent();
    }

    public boolean haveEventParams() {
        return this.eventSearch != null && this.eventSearch.haveSearchParams();
    }

    public boolean haveEntryParams() {
        return this.eventEntrySearch != null && this.eventEntrySearch.haveSearchParams();
    }

    public void appendWhere() {
        this.sql.append("WHERE 1=1");
    }

    public String and() {
        return " AND ";
    }

    public void sqlLIKE(String paramName, String paramValue) {
        this.sql.append(String.format(" LIKE LOWER(:%s)", paramName));
        this.sqlParams.put(paramName, "%" + paramValue + "%");
    }

    public <T> void sqlIN(String inParamName, Set<T> inParams) {
        int[] idx = new int[]{1};
        inParams.stream().forEachOrdered((e) -> {
            this.sql.append(":").append(inParamName).append(idx[0]).append(",");
            int var10005 = idx[0];
            int var10002 = idx[0];
            idx[0] = var10005 + 1;
            this.sqlParams.put(inParamName + var10002, e);
        });
        this.sql.replace(this.sql.length() - 1, this.sql.length(), "");
    }

    public void sqlEquals(String paramName, String paramValue) {
        this.sql.append(String.format(" = :%s", paramName));
        this.sqlParams.put(paramName, paramValue);
    }

    @Generated
    public String toString() {
        StringBuilder var10000 = this.getSql();
        return "SqlQueryBuilderHelper(sql=" + var10000 + ", sqlParams=" + this.getSqlParams() + ", eventEntrySearch=" + this.getEventEntrySearch() + ", eventSearch=" + this.getEventSearch() + ")";
    }

    @Generated
    public StringBuilder getSql() {
        return this.sql;
    }

    @Generated
    public Map<String, Object> getSqlParams() {
        return this.sqlParams;
    }

    @Generated
    public EventEntrySearch getEventEntrySearch() {
        return this.eventEntrySearch;
    }

    @Generated
    public EventSearch getEventSearch() {
        return this.eventSearch;
    }

    @Generated
    public void setSql(StringBuilder sql) {
        this.sql = sql;
    }
}
