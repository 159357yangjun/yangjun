package com.example.demo.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)// 注解只能作用在方法上
@Retention(RetentionPolicy.RUNTIME)// 运行时保留注解，程序可以通过反射读取
@Documented// 生成JavaDoc文档时会显示该注解
public @interface RequireLogin {//登录验证注解
    //定义一个叫RequireLogin的注解，表示登录验证场景
}
