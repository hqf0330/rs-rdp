package com.rs.rdp.module.develop.framework.jarvis;

import com.rs.rdp.framework.common.pojo.CommonResult;
import com.rs.rdp.framework.common.pojo.PageResult;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceCreateReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourcePageReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceRespVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceUpdateReqVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

import static com.rs.rdp.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.rs.rdp.module.develop.enums.ErrorCodeConstants.JARVIS_REQUEST_FAILED;

/**
 * Jarvis 调度系统 HTTP 客户端
 * <p>
 * 封装对 jarvis-server 的 HTTP 调用
 */
@Slf4j
@RequiredArgsConstructor
public class JarvisClient {

    private final RestTemplate restTemplate;
    private final JarvisProperties properties;

    // ==================== 数据源相关 ====================

    /**
     * 创建数据源
     */
    public Long createDatasource(DatasourceCreateReqVO reqVO) {
        String url = properties.getUrl() + "/scheduler/datasource";
        CommonResult<Long> result = postForResult(url, reqVO, new ParameterizedTypeReference<>() {});
        return result.getData();
    }

    /**
     * 更新数据源
     */
    public void updateDatasource(DatasourceUpdateReqVO reqVO) {
        String url = properties.getUrl() + "/scheduler/datasource";
        putForResult(url, reqVO, new ParameterizedTypeReference<CommonResult<Boolean>>() {});
    }

    /**
     * 删除数据源
     */
    public void deleteDatasource(Long id) {
        String url = properties.getUrl() + "/scheduler/datasource/" + id;
        deleteForResult(url, new ParameterizedTypeReference<CommonResult<Boolean>>() {});
    }

    /**
     * 获取数据源详情
     */
    public DatasourceRespVO getDatasource(Long id) {
        String url = properties.getUrl() + "/scheduler/datasource/" + id;
        CommonResult<DatasourceRespVO> result = getForResult(url, new ParameterizedTypeReference<>() {});
        return result.getData();
    }

    /**
     * 获取数据源分页列表
     */
    public PageResult<DatasourceRespVO> getDatasourcePage(DatasourcePageReqVO reqVO) {
        String url = UriComponentsBuilder.fromHttpUrl(properties.getUrl() + "/scheduler/datasource/page")
                .queryParam("pageNo", reqVO.getPageNo())
                .queryParam("pageSize", reqVO.getPageSize())
                .queryParam("name", reqVO.getName())
                .queryParam("type", reqVO.getType())
                .queryParam("status", reqVO.getStatus())
                .build().toUriString();
        CommonResult<PageResult<DatasourceRespVO>> result = getForResult(url, new ParameterizedTypeReference<>() {});
        return result.getData();
    }

    /**
     * 获取启用的数据源列表（用于下拉选择）
     */
    public List<DatasourceRespVO> getEnabledDatasourceList() {
        String url = properties.getUrl() + "/scheduler/datasource/list-enabled";
        CommonResult<List<DatasourceRespVO>> result = getForResult(url, new ParameterizedTypeReference<>() {});
        return result.getData();
    }

    /**
     * 更新数据源状态
     */
    public void updateDatasourceStatus(Long id, Integer status) {
        String url = UriComponentsBuilder.fromHttpUrl(properties.getUrl() + "/scheduler/datasource/status")
                .queryParam("id", id)
                .queryParam("status", status)
                .build().toUriString();
        putForResult(url, null, new ParameterizedTypeReference<CommonResult<Boolean>>() {});
    }

    /**
     * 测试数据源连接
     */
    public Boolean testConnection(DatasourceCreateReqVO reqVO) {
        String url = properties.getUrl() + "/scheduler/datasource/test-connection";
        CommonResult<Boolean> result = postForResult(url, reqVO, new ParameterizedTypeReference<>() {});
        return result.getData();
    }

    // ==================== 通用 HTTP 方法 ====================

    private <T> CommonResult<T> getForResult(String url, ParameterizedTypeReference<CommonResult<T>> typeRef) {
        try {
            ResponseEntity<CommonResult<T>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, typeRef);
            return handleResponse(response);
        } catch (RestClientException e) {
            log.error("[getForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> CommonResult<T> postForResult(String url, Object body, ParameterizedTypeReference<CommonResult<T>> typeRef) {
        try {
            ResponseEntity<CommonResult<T>> response = restTemplate.exchange(
                    url, HttpMethod.POST, new HttpEntity<>(body), typeRef);
            return handleResponse(response);
        } catch (RestClientException e) {
            log.error("[postForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> CommonResult<T> putForResult(String url, Object body, ParameterizedTypeReference<CommonResult<T>> typeRef) {
        try {
            ResponseEntity<CommonResult<T>> response = restTemplate.exchange(
                    url, HttpMethod.PUT, new HttpEntity<>(body), typeRef);
            return handleResponse(response);
        } catch (RestClientException e) {
            log.error("[putForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> CommonResult<T> deleteForResult(String url, ParameterizedTypeReference<CommonResult<T>> typeRef) {
        try {
            ResponseEntity<CommonResult<T>> response = restTemplate.exchange(
                    url, HttpMethod.DELETE, null, typeRef);
            return handleResponse(response);
        } catch (RestClientException e) {
            log.error("[deleteForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> CommonResult<T> handleResponse(ResponseEntity<CommonResult<T>> response) {
        CommonResult<T> result = response.getBody();
        if (result == null) {
            throw exception(JARVIS_REQUEST_FAILED, "响应为空");
        }
        if (!result.isSuccess()) {
            log.error("[handleResponse][Jarvis 返回错误: code={}, msg={}]", result.getCode(), result.getMsg());
            throw exception(JARVIS_REQUEST_FAILED, result.getMsg());
        }
        return result;
    }

}
