package com.rs.rdp.module.develop.service.datasource;

import com.rs.rdp.framework.common.pojo.PageResult;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceCreateReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourcePageReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceRespVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceUpdateReqVO;
import com.rs.rdp.module.develop.framework.jarvis.JarvisClient;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据源 Service 实现
 * <p>
 * 代理调用 jarvis-server 的数据源管理接口
 */
@Slf4j
@Service
public class DatasourceServiceImpl implements DatasourceService {

    @Resource
    private JarvisClient jarvisClient;

    @Override
    public Long createDatasource(DatasourceCreateReqVO reqVO) {
        log.info("[createDatasource][创建数据源: name={}]", reqVO.getName());
        return jarvisClient.createDatasource(reqVO);
    }

    @Override
    public void updateDatasource(DatasourceUpdateReqVO reqVO) {
        log.info("[updateDatasource][更新数据源: id={}]", reqVO.getId());
        jarvisClient.updateDatasource(reqVO);
    }

    @Override
    public void deleteDatasource(Long id) {
        log.info("[deleteDatasource][删除数据源: id={}]", id);
        jarvisClient.deleteDatasource(id);
    }

    @Override
    public DatasourceRespVO getDatasource(Long id) {
        return jarvisClient.getDatasource(id);
    }

    @Override
    public PageResult<DatasourceRespVO> getDatasourcePage(DatasourcePageReqVO reqVO) {
        return jarvisClient.getDatasourcePage(reqVO);
    }

    @Override
    public List<DatasourceRespVO> getEnabledDatasourceList() {
        return jarvisClient.getEnabledDatasourceList();
    }

    @Override
    public void updateDatasourceStatus(Long id, Integer status) {
        log.info("[updateDatasourceStatus][更新数据源状态: id={}, status={}]", id, status);
        jarvisClient.updateDatasourceStatus(id, status);
    }

    @Override
    public Boolean testConnection(DatasourceCreateReqVO reqVO) {
        log.info("[testConnection][测试数据源连接: type={}, jdbcUrl={}]", reqVO.getType(), reqVO.getJdbcUrl());
        return jarvisClient.testConnection(reqVO);
    }

    @Override
    public Boolean testConnectionById(Long id) {
        log.info("[testConnectionById][测试数据源连接: id={}]", id);
        return jarvisClient.testConnectionById(id);
    }

}
