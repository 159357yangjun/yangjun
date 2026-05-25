package com.example.demo.config;

//引入OpenAPI对象
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
//引入注解
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration//配置类
public class Knife4jConfig {
    @Bean//Bean注解，将OpenAPI对象交给Spring容器管理
    public OpenAPI openAPI() {
        //链式调用补充信息
        return new OpenAPI()
                .info(new Info()
                        .title("智能工单流转系统 API")
                        .description("智能工单流转系统接口文档")
                        .version("1.0.0"));
    }
}
