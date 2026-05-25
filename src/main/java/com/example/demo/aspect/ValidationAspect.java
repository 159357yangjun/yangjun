package com.example.demo.aspect;

import com.example.demo.annotation.PreventDuplicate;
import com.example.demo.annotation.RequireLogin;
import com.example.demo.annotation.RequireRole;//引入注解
import com.example.demo.common.Constants;
//引入异常类
import com.example.demo.common.exception.BusinessException;

import jakarta.servlet.http.HttpServletRequest;//Http请求

import org.aspectj.lang.ProceedingJoinPoint;//AOB注解
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.springframework.data.redis.core.StringRedisTemplate;//操作redis
import org.springframework.stereotype.Component;//把类交给spring管理
import org.springframework.web.context.request.RequestContextHolder;//获取Http请求
import org.springframework.web.context.request.ServletRequestAttributes;//转化为HttpServletRequest

import java.util.concurrent.TimeUnit;//时间

@Aspect//切面，相当于一个拦截器
@Component//添加到spring容器中，自动化配置
public class ValidationAspect {
    //声明一个私有的redis工具
    private final StringRedisTemplate redisTemplate;
//构造函数
    public ValidationAspect(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Around("@annotation(requireLogin)")//拦截所有带RequireLogin注解的方法
    //拦截方法，检查登录逻辑
    //拦截方法PJP(要拦截的目标)  注解参数
    public Object checkLogin(ProceedingJoinPoint pjp, RequireLogin requireLogin) throws Throwable {
        HttpServletRequest request = getRequest();//获取请求对象
        Object userId = request.getAttribute("userId");//获取用户id
        if (userId == null) {//用户未登录
            throw new BusinessException(401, "请先登录");
        }
        return pjp.proceed();//继续执行方法
    }

    //角色判断
    @Around("@annotation(requireRole)")//拦截所有带RequireRole注解的方法
    public Object checkRole(ProceedingJoinPoint pjp, RequireRole requireRole) throws Throwable {
        HttpServletRequest request = getRequest();
        String role = (String) request.getAttribute("role");
        if (role == null) {
            throw new BusinessException(401, "请先登录");
        }
        for (String required : requireRole.value()) {//循环遍历
            if (required.equals(role)) {
                return pjp.proceed();
            }
        }
        throw new BusinessException(403, "权限不足，需要角色: " + String.join("/", requireRole.value()));
    }

    //根据请求地址获取唯一值，防止重复提交
    @Around("@annotation(preventDuplicate)")//拦截所有带PreventDuplicate注解的方法
    public Object preventDuplicate(ProceedingJoinPoint pjp, PreventDuplicate preventDuplicate) throws Throwable {
        HttpServletRequest request = getRequest();
        String userId = String.valueOf(request.getAttribute("userId"));
        String uri = request.getRequestURI();
        String key = "duplicate:" + userId + ":" + uri;
        Boolean absent = redisTemplate.opsForValue().setIfAbsent(key, "1", preventDuplicate.interval(), TimeUnit.MILLISECONDS);
        if (Boolean.FALSE.equals(absent)) {
            throw new BusinessException(429, "操作过于频繁，请稍后再试");
        }
        return pjp.proceed();
    }

    private HttpServletRequest getRequest() {
        //请求属性封装类型，用于获取HttpServletRequest对象
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs == null) {
            throw new BusinessException("无法获取请求上下文");
        }
        return attrs.getRequest();
    }
}
