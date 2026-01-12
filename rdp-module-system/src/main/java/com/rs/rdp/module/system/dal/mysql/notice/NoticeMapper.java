package com.rs.rdp.module.system.dal.mysql.notice;

import com.rs.rdp.framework.common.pojo.PageResult;
import com.rs.rdp.framework.mybatis.core.mapper.BaseMapperX;
import com.rs.rdp.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.rs.rdp.module.system.controller.admin.notice.vo.NoticePageReqVO;
import com.rs.rdp.module.system.dal.dataobject.notice.NoticeDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NoticeMapper extends BaseMapperX<NoticeDO> {

    default PageResult<NoticeDO> selectPage(NoticePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<NoticeDO>()
                .likeIfPresent(NoticeDO::getTitle, reqVO.getTitle())
                .eqIfPresent(NoticeDO::getStatus, reqVO.getStatus())
                .orderByDesc(NoticeDO::getId));
    }

}
