package com.rs.rdp.module.develop.controller.admin.datasource;

import com.rs.rdp.framework.common.pojo.CommonResult;
import com.rs.rdp.framework.common.pojo.PageResult;
import com.rs.rdp.framework.common.util.object.BeanUtils;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceCreateReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourcePageReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceRespVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceSimpleRespVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceUpdateReqVO;
import com.rs.rdp.module.develop.service.datasource.DatasourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.rs.rdp.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 数据源管理")
@RestController
@RequestMapping("/develop/datasource")
@Validated
public class DatasourceController {

    @Resource
    private DatasourceService datasourceService;

    @PostMapping("/create")
    @Operation(summary = "创建数据源")
    @PreAuthorize("@ss.hasPermission('develop:datasource:create')")
    public CommonResult<Long> createDatasource(@Valid @RequestBody DatasourceCreateReqVO reqVO) {
        Long datasourceId = datasourceService.createDatasource(reqVO);
        return success(datasourceId);
    }

    @PutMapping("/update")
    @Operation(summary = "更新数据源")
    @PreAuthorize("@ss.hasPermission('develop:datasource:update')")
    public CommonResult<Boolean> updateDatasource(@Valid @RequestBody DatasourceUpdateReqVO reqVO) {
        datasourceService.updateDatasource(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除数据源")
    @Parameter(name = "id", description = "数据源ID", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('develop:datasource:delete')")
    public CommonResult<Boolean> deleteDatasource(@RequestParam("id") Long id) {
        datasourceService.deleteDatasource(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获取数据源详情")
    @Parameter(name = "id", description = "数据源ID", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('develop:datasource:query')")
    public CommonResult<DatasourceRespVO> getDatasource(@RequestParam("id") Long id) {
        return success(datasourceService.getDatasource(id));
    }

    @GetMapping("/page")
    @Operation(summary = "获取数据源分页列表")
    @PreAuthorize("@ss.hasPermission('develop:datasource:query')")
    public CommonResult<PageResult<DatasourceRespVO>> getDatasourcePage(@Valid DatasourcePageReqVO reqVO) {
        return success(datasourceService.getDatasourcePage(reqVO));
    }

    @GetMapping("/list-enabled")
    @Operation(summary = "获取启用的数据源列表（下拉选择用）")
    public CommonResult<List<DatasourceSimpleRespVO>> getEnabledDatasourceList() {
        List<DatasourceRespVO> list = datasourceService.getEnabledDatasourceList();
        return success(BeanUtils.toBean(list, DatasourceSimpleRespVO.class));
    }

    @PutMapping("/update-status")
    @Operation(summary = "更新数据源状态")
    @PreAuthorize("@ss.hasPermission('develop:datasource:update')")
    public CommonResult<Boolean> updateDatasourceStatus(@RequestParam("id") Long id,
                                                        @RequestParam("status") Integer status) {
        datasourceService.updateDatasourceStatus(id, status);
        return success(true);
    }

    @PostMapping("/test-connection")
    @Operation(summary = "测试数据源连接（新建时）")
    @PreAuthorize("@ss.hasPermission('develop:datasource:query')")
    public CommonResult<Boolean> testConnection(@Valid @RequestBody DatasourceCreateReqVO reqVO) {
        return success(datasourceService.testConnection(reqVO));
    }

    @GetMapping("/test-connection")
    @Operation(summary = "测试数据源连接（已保存的）")
    @Parameter(name = "id", description = "数据源ID", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('develop:datasource:query')")
    public CommonResult<Boolean> testConnectionById(@RequestParam("id") Long id) {
        return success(datasourceService.testConnectionById(id));
    }

}
