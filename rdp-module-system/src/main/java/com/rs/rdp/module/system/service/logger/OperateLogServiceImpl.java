package com.rs.rdp.module.system.service.logger;

import com.rs.rdp.framework.common.pojo.PageResult;
import com.rs.rdp.framework.common.util.object.BeanUtils;
import com.rs.rdp.framework.common.biz.system.logger.dto.OperateLogCreateReqDTO;
import com.rs.rdp.module.system.api.logger.dto.OperateLogPageReqDTO;
import com.rs.rdp.module.system.controller.admin.logger.vo.operatelog.OperateLogPageReqVO;
import com.rs.rdp.module.system.dal.dataobject.logger.OperateLogDO;
import com.rs.rdp.module.system.dal.mysql.logger.OperateLogMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * 操作日志 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class OperateLogServiceImpl implements OperateLogService {

    @Resource
    private OperateLogMapper operateLogMapper;

    @Override
    public void createOperateLog(OperateLogCreateReqDTO createReqDTO) {
        OperateLogDO log = BeanUtils.toBean(createReqDTO, OperateLogDO.class);
        operateLogMapper.insert(log);
    }

    @Override
    public OperateLogDO getOperateLog(Long id) {
        return operateLogMapper.selectById(id);
    }

    @Override
    public PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqVO pageReqVO) {
        return operateLogMapper.selectPage(pageReqVO);
    }

    @Override
    public PageResult<OperateLogDO> getOperateLogPage(OperateLogPageReqDTO pageReqDTO) {
        return operateLogMapper.selectPage(pageReqDTO);
    }

}
