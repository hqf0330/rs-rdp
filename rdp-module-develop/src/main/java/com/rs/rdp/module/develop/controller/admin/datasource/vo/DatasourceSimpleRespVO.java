package com.rs.rdp.module.develop.controller.admin.datasource.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 数据源简单响应 VO（用于下拉选择）")
@Data
public class DatasourceSimpleRespVO {

    @Schema(description = "数据源ID", example = "1")
    private Long id;

    @Schema(description = "数据源名称", example = "业务数据库")
    private String name;

    @Schema(description = "数据源类型", example = "MySQL")
    private String type;

}
