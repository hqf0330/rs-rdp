package com.rs.rdp.module.develop.service.datasource;

import com.rs.rdp.framework.common.pojo.PageResult;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceCreateReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourcePageReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceRespVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceUpdateReqVO;

import java.util.List;

/**
 * 数据源 Service 接口
 * <p>
 * 代理调用 jarvis-server 的数据源管理接口
 */
public interface DatasourceService {

    /**
     * 创建数据源
     *
     * @param reqVO 创建请求
     * @return 数据源ID
     */
    Long createDatasource(DatasourceCreateReqVO reqVO);

    /**
     * 更新数据源
     *
     * @param reqVO 更新请求
     */
    void updateDatasource(DatasourceUpdateReqVO reqVO);

    /**
     * 删除数据源
     *
     * @param id 数据源ID
     */
    void deleteDatasource(Long id);

    /**
     * 获取数据源详情
     *
     * @param id 数据源ID
     * @return 数据源详情
     */
    DatasourceRespVO getDatasource(Long id);

    /**
     * 获取数据源分页列表
     *
     * @param reqVO 分页请求
     * @return 分页结果
     */
    PageResult<DatasourceRespVO> getDatasourcePage(DatasourcePageReqVO reqVO);

    /**
     * 获取启用的数据源列表
     *
     * @return 数据源列表
     */
    List<DatasourceRespVO> getEnabledDatasourceList();

    /**
     * 更新数据源状态
     *
     * @param id     数据源ID
     * @param status 状态
     */
    void updateDatasourceStatus(Long id, Integer status);

    /**
     * 测试数据源连接（新建时）
     *
     * @param reqVO 数据源配置
     * @return 是否连接成功
     */
    Boolean testConnection(DatasourceCreateReqVO reqVO);

    /**
     * 测试数据源连接（已保存的，根据ID）
     *
     * @param id 数据源ID
     * @return 是否连接成功
     */
    Boolean testConnectionById(Long id);

}
