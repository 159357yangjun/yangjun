package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

//全局跨域解决方案
@Configuration
public class CorsConfig {

    /**
     * 注册跨域过滤器Bean
     * @return 配置好的CorsFilter
     */
    @Bean
    public CorsFilter corsFilter() {
        // 1. 创建跨域配置对象
        CorsConfiguration config = new CorsConfiguration();

        // 允许所有来源的请求（生产环境建议替换为具体前端域名，如 http://localhost:8080）
        config.addAllowedOriginPattern("*");

        // 允许前端请求携带认证信息（如Cookie、Session、Token）
        config.setAllowCredentials(true);

        // 允许所有HTTP请求方法（GET、POST、PUT、DELETE等）
        config.addAllowedMethod("*");

        // 允许所有请求头信息
        config.addAllowedHeader("*");

        // 允许前端获取响应头中的所有信息
        config.addExposedHeader("*");

        // 2. 创建跨域配置源，注册到所有接口路径（/** 表示匹配所有请求）
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        // 3. 返回跨域过滤器，SpringBoot会自动生效
        return new CorsFilter(source);
    }
}