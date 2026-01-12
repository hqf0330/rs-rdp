package com.rs.rdp.module.develop.framework.jarvis;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Jarvis 调度系统配置
 */
@Data
@ConfigurationProperties(prefix = "rdp.jarvis")
public class JarvisProperties {

    /**
     * Jarvis Server 地址
     * 例如：http://localhost:8081
     */
    private String url = "http://localhost:8081";

    /**
     * 连接超时时间（毫秒）
     */
    private Integer connectTimeout = 5000;

    /**
     * 读取超时时间（毫秒）
     */
    private Integer readTimeout = 30000;

    /**
     * 是否启用
     */
    private Boolean enabled = true;

}
