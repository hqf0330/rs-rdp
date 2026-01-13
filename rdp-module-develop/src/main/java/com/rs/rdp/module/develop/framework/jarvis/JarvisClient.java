package com.rs.rdp.module.develop.framework.jarvis;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.rs.rdp.framework.common.pojo.CommonResult;
import com.rs.rdp.framework.common.pojo.PageResult;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceCreateReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourcePageReqVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceRespVO;
import com.rs.rdp.module.develop.controller.admin.datasource.vo.DatasourceUpdateReqVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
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
public class JarvisClient {

    private final RestTemplate restTemplate;
    private final JarvisProperties properties;
    private final ObjectMapper objectMapper;

    private static final String API_PREFIX = "/admin-api";

    public JarvisClient(RestTemplate restTemplate, JarvisProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
        this.objectMapper = new ObjectMapper();
        // 配置 ObjectMapper 支持 Java 8 时间类型
        this.objectMapper.registerModule(new JavaTimeModule());
        // 允许时间戳转 LocalDateTime
        this.objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, true);
        this.objectMapper.configure(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS, false);
        // 忽略未知字段
        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    // ==================== 数据源相关 ====================

    /**
     * 创建数据源
     */
    public Long createDatasource(DatasourceCreateReqVO reqVO) {
        String url = properties.getUrl() + API_PREFIX + "/scheduler/datasource";
        CommonResult<Long> result = postForResult(url, reqVO, new TypeReference<>() {});
        return result.getData();
    }

    /**
     * 更新数据源
     */
    public void updateDatasource(DatasourceUpdateReqVO reqVO) {
        String url = properties.getUrl() + API_PREFIX + "/scheduler/datasource";
        putForResult(url, reqVO, new TypeReference<CommonResult<Boolean>>() {});
    }

    /**
     * 删除数据源
     */
    public void deleteDatasource(Long id) {
        String url = properties.getUrl() + API_PREFIX + "/scheduler/datasource/" + id;
        deleteForResult(url, new TypeReference<CommonResult<Boolean>>() {});
    }

    /**
     * 获取数据源详情
     */
    public DatasourceRespVO getDatasource(Long id) {
        String url = properties.getUrl() + API_PREFIX + "/scheduler/datasource/" + id;
        CommonResult<DatasourceRespVO> result = getForResult(url, new TypeReference<>() {});
        return result.getData();
    }

    /**
     * 获取数据源分页列表
     */
    public PageResult<DatasourceRespVO> getDatasourcePage(DatasourcePageReqVO reqVO) {
        String url = UriComponentsBuilder.fromHttpUrl(properties.getUrl() + API_PREFIX + "/scheduler/datasource/page")
                .queryParam("pageNo", reqVO.getPageNo())
                .queryParam("pageSize", reqVO.getPageSize())
                .queryParam("name", reqVO.getName())
                .queryParam("type", reqVO.getType())
                .queryParam("status", reqVO.getStatus())
                .build().toUriString();
        CommonResult<PageResult<DatasourceRespVO>> result = getForResult(url,
                new TypeReference<CommonResult<PageResult<DatasourceRespVO>>>() {});
        return result.getData();
    }

    /**
     * 获取启用的数据源列表（用于下拉选择）
     */
    public List<DatasourceRespVO> getEnabledDatasourceList() {
        String url = properties.getUrl() + API_PREFIX + "/scheduler/datasource/list-enabled";
        CommonResult<List<DatasourceRespVO>> result = getForResult(url,
                new TypeReference<CommonResult<List<DatasourceRespVO>>>() {});
        return result.getData();
    }

    /**
     * 更新数据源状态
     */
    public void updateDatasourceStatus(Long id, Integer status) {
        String url = UriComponentsBuilder.fromHttpUrl(properties.getUrl() + API_PREFIX + "/scheduler/datasource/status")
                .queryParam("id", id)
                .queryParam("status", status)
                .build().toUriString();
        putForResult(url, null, new TypeReference<CommonResult<Boolean>>() {});
    }

    /**
     * 测试数据源连接（新建时）
     */
    public Boolean testConnection(DatasourceCreateReqVO reqVO) {
        String url = properties.getUrl() + API_PREFIX + "/scheduler/datasource/test-connection";
        CommonResult<Boolean> result = postForResult(url, reqVO, new TypeReference<>() {});
        return result.getData();
    }

    /**
     * 测试数据源连接（已保存的，根据ID）
     */
    public Boolean testConnectionById(Long id) {
        String url = properties.getUrl() + API_PREFIX + "/scheduler/datasource/test-connection?id=" + id;
        CommonResult<Boolean> result = getForResult(url, new TypeReference<>() {});
        return result.getData();
    }

    // ==================== 通用 HTTP 方法 ====================

    private <T> T getForResult(String url, TypeReference<T> typeRef) {
        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, String.class);
            return parseResponse(response.getBody(), typeRef);
        } catch (RestClientException e) {
            log.error("[getForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> T postForResult(String url, Object body, TypeReference<T> typeRef) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Object> entity = new HttpEntity<>(body, headers);
            ResponseEntity<String> response = restTemplate.exchange(
                    url, HttpMethod.POST, entity, String.class);
            return parseResponse(response.getBody(), typeRef);
        } catch (RestClientException e) {
            log.error("[postForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> T putForResult(String url, Object body, TypeReference<T> typeRef) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Object> entity = new HttpEntity<>(body, headers);
            ResponseEntity<String> response = restTemplate.exchange(
                    url, HttpMethod.PUT, entity, String.class);
            return parseResponse(response.getBody(), typeRef);
        } catch (RestClientException e) {
            log.error("[putForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> T deleteForResult(String url, TypeReference<T> typeRef) {
        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    url, HttpMethod.DELETE, null, String.class);
            return parseResponse(response.getBody(), typeRef);
        } catch (RestClientException e) {
            log.error("[deleteForResult][url({}) 调用失败]", url, e);
            throw exception(JARVIS_REQUEST_FAILED, e.getMessage());
        }
    }

    private <T> T parseResponse(String json, TypeReference<T> typeRef) {
        try {
            T result = objectMapper.readValue(json, typeRef);
            // 检查 CommonResult 的 code
            if (result instanceof CommonResult<?> commonResult) {
                if (!commonResult.isSuccess()) {
                    log.error("[parseResponse][Jarvis 返回错误: code={}, msg={}]",
                            commonResult.getCode(), commonResult.getMsg());
                    throw exception(JARVIS_REQUEST_FAILED, commonResult.getMsg());
                }
            }
            return result;
        } catch (Exception e) {
            log.error("[parseResponse][解析响应失败: {}]", json, e);
            throw exception(JARVIS_REQUEST_FAILED, "解析响应失败: " + e.getMessage());
        }
    }

}
