package com.vito.akunkeuangan.util;

public class JDBCOperations {
    private JDBCOperations() {
    }

    public static String getNextSequenceValueSQL(String sequenceName) {
        StringBuilder sql = new StringBuilder();

                sql.append("SELECT ").append(sequenceName).append(".nextval AS seq FROM DUAL");
        return sql.toString();
    }

    public static String resetSequenceSQL() {
                return "{CALL reset_sequence(?)}";

    }

    public static String getNextSequenceValuesSQL(String sequenceName, int items) {
        StringBuilder sql = new StringBuilder();
                sql.append("SELECT ").append(sequenceName).append(".nextval AS seq FROM DUAL connect by level < " + (items + 1));


        return sql.toString();
    }
}
