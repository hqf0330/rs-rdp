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
    public RestTemplate jarvisRestTemplate(JarvisProperties properties) {
        return new RestTemplateBuilder()
                .connectTimeout(Duration.ofMillis(properties.getConnectTimeout()))
                .readTimeout(Duration.ofMillis(properties.getReadTimeout()))
                .build();
    }

    @Bean
    public JarvisClient jarvisClient(RestTemplate jarvisRestTemplate, JarvisProperties properties) {
        return new JarvisClient(jarvisRestTemplate, properties);
    }

}
