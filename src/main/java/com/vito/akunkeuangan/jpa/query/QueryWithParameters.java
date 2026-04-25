package com.vito.akunkeuangan.jpa.query;

import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class QueryWithParameters {
    private StringBuilder query = new StringBuilder();
    private List<Parameter> parameters = new ArrayList();
    private String logicalOp = " WHERE ";
    private String parentTable = "";
    private Integer maxResults;

    public QueryWithParameters(String query) {
        this.query.append(query);
    }

    public QueryWithParameters(QueryWithParameters parentQueryWithParameters) {
        this.parentTable = parentQueryWithParameters.getParentTable();
        if (this.parentTable.length() > 0 && !this.parentTable.endsWith(".")) {
            this.parentTable = this.parentTable + ".";
        }

        this.logicalOp = parentQueryWithParameters.getLogicalOp();
        this.query = parentQueryWithParameters.getQuery();
        this.parameters = parentQueryWithParameters.getParameters();
    }

    public QueryWithParameters appendLogicalOp() {
        this.query.append(this.logicalOp);
        return this;
    }

    public QueryWithParameters appendParentTable() {
        this.query.append(this.parentTable);
        return this;
    }

    public QueryWithParameters append(CharSequence query) {
        this.query.append(query);
        return this;
    }

    public QueryWithParameters append(QueryWithParameters queryWithParameters) {
        this.query.append(queryWithParameters.getQuery());
        this.parameters.addAll(queryWithParameters.getParameters());
        return this;
    }

    public QueryWithParameters addParameter(Parameter parameter) {
        this.parameters.add(parameter);
        return this;
    }

    public <T> QueryWithParameters appendAndCondition(String condition, String paramName, T paramValue) {
        this.appendLogicalOp().appendParentTable().append((CharSequence)condition.trim()).append((CharSequence)paramName).addParameter(new Parameter(paramName, paramValue)).setLogicalOp(" AND ");
        return this;
    }

    @Generated
    public StringBuilder getQuery() {
        return this.query;
    }

    @Generated
    public List<Parameter> getParameters() {
        return this.parameters;
    }

    @Generated
    public String getLogicalOp() {
        return this.logicalOp;
    }

    @Generated
    public String getParentTable() {
        return this.parentTable;
    }

    @Generated
    public Integer getMaxResults() {
        return this.maxResults;
    }

    @Generated
    public void setQuery(StringBuilder query) {
        this.query = query;
    }

    @Generated
    public void setParameters(List<Parameter> parameters) {
        this.parameters = parameters;
    }

    @Generated
    public void setLogicalOp(String logicalOp) {
        this.logicalOp = logicalOp;
    }

    @Generated
    public void setParentTable(String parentTable) {
        this.parentTable = parentTable;
    }

    @Generated
    public void setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
    }
}
