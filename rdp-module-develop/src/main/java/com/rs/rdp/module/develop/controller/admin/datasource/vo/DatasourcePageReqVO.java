package com.rs.rdp.module.develop.controller.admin.datasource.vo;

import com.rs.rdp.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - 数据源分页请求 VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class DatasourcePageReqVO extends PageParam {

    @Schema(description = "数据源名称（模糊搜索）", example = "业务")
    private String name;

    @Schema(description = "数据源类型", example = "MySQL")
    private String type;

    @Schema(description = "状态", example = "1")
    private Integer status;

}
