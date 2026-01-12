package com.rs.rdp.module.develop.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 数据源类型枚举
 */
@Getter
@AllArgsConstructor
public enum DatasourceTypeEnum {

    MYSQL("MySQL", "com.mysql.cj.jdbc.Driver"),
    POSTGRESQL("PostgreSQL", "org.postgresql.Driver"),
    ORACLE("Oracle", "oracle.jdbc.OracleDriver"),
    SQLSERVER("SQLServer", "com.microsoft.sqlserver.jdbc.SQLServerDriver"),
    CLICKHOUSE("ClickHouse", "com.clickhouse.jdbc.ClickHouseDriver"),
    DORIS("Doris", "com.mysql.cj.jdbc.Driver"),
    STARROCKS("StarRocks", "com.mysql.cj.jdbc.Driver"),
    HIVE("Hive", "org.apache.hive.jdbc.HiveDriver"),
    SPARK("Spark", "org.apache.hive.jdbc.HiveDriver"),
    PRESTO("Presto", "com.facebook.presto.jdbc.PrestoDriver"),
    TRINO("Trino", "io.trino.jdbc.TrinoDriver"),
    ELASTICSEARCH("ElasticSearch", ""),
    MONGODB("MongoDB", ""),
    REDIS("Redis", ""),
    KAFKA("Kafka", ""),
    ;

    /**
     * 类型名称
     */
    private final String name;

    /**
     * 默认驱动类
     */
    private final String defaultDriver;

    public static DatasourceTypeEnum getByName(String name) {
        for (DatasourceTypeEnum type : values()) {
            if (type.getName().equalsIgnoreCase(name)) {
                return type;
            }
        }
        return null;
    }

}
