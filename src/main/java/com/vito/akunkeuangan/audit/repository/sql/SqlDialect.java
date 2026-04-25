package com.vito.akunkeuangan.audit.repository.sql;

public enum SqlDialect {
    POSTGRES,
    ORACLE;

    private SqlDialect() {
    }

    public static SqlDialect from(String dbVendor) {
        return dbVendor != null && dbVendor.toLowerCase().contains("oracle") ? ORACLE : POSTGRES;
    }

    public String addLimit(String sql, int limit) {
        return this == POSTGRES ? sql + String.format("limit %s", limit) : "select * from (" + sql + String.format(") where rownum <= %s", limit);
    }

    public String removeLimit(String sql) {
        return this == POSTGRES ? sql.substring(0, sql.indexOf("limit ")) : sql.substring(15, sql.indexOf(") where rownum <="));
    }
}
