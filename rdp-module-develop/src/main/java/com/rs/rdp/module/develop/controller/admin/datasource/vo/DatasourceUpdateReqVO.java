package com.rs.rdp.module.develop.controller.admin.datasource.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 数据源更新请求 VO")
@Data
public class DatasourceUpdateReqVO {

    @Schema(description = "数据源ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "数据源ID不能为空")
    private Long id;

    @Schema(description = "数据源名称", example = "业务数据库")
    private String name;

    @Schema(description = "数据源类型", example = "MySQL")
    private String type;

    @Schema(description = "JDBC URL", example = "jdbc:mysql://localhost:3306/db")
    private String jdbcUrl;

    @Schema(description = "用户名", example = "root")
    private String username;

    @Schema(description = "密码", example = "******")
    private String password;

    @Schema(description = "驱动类名", example = "com.mysql.cj.jdbc.Driver")
    private String driverClass;

    @Schema(description = "连接池大小", example = "10")
    private Integer poolSize;

    @Schema(description = "扩展配置(JSON)", example = "{\"connectionTimeout\":30000}")
    private String config;

    @Schema(description = "备注", example = "业务系统MySQL数据库")
    private String remark;

}
