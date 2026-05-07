package com.example;

import org.springframework.boot.SpringApplication;///启动器
import org.springframework.boot.autoconfigure.SpringBootApplication;///导入注解
/// 自动扫描当前包 + 子包（controller、service、repository… 全都能找到）
/// 自动配置 SpringMVC、Tomcat、数据库
/// 自动把项目变成 Web 服务
@SpringBootApplication
public class SpringbootApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringbootApplication.class, args);
    }
}