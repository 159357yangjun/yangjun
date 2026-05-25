package com.example.demo.annotation;

import java.lang.annotation.*;//注解包

@Target(ElementType.METHOD)       // 注解只能作用在 方法 上
@Retention(RetentionPolicy.RUNTIME) // 运行时保留注解，程序可以通过反射读取
@Documented                       // 生成JavaDoc文档时会显示该注解
public @interface RequireRole {

    String[] value();//定义注解需要的参数
}