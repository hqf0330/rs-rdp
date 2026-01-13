package com.rs.rdp.module.develop.framework.jarvis;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * Jarvis 客户端自动配置
 */
@Configuration
@EnableConfigurationProperties(JarvisProperties.class)
@ConditionalOnProperty(prefix = "rdp.jarvis", name = "enabled", havingValue = "true", matchIfMissing = true)
public class JarvisAutoConfiguration {

    @Bean
    public JarvisClient jarvisClient(JarvisProperties properties) {
        // 直接创建 RestTemplate，不注册为 bean，避免和其他 RestTemplate 冲突
        RestTemplate restTemplate = new RestTemplateBuilder()
                .connectTimeout(Duration.ofMillis(properties.getConnectTimeout()))
                .readTimeout(Duration.ofMillis(properties.getReadTimeout()))
                .build();
        return new JarvisClient(restTemplate, properties);
    }

}
