package com.example.demo.security;

import com.example.demo.common.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
//redis限制访问
import java.util.concurrent.TimeUnit;

@Aspect//AOP切面，用于拦截方法实现限流
@Component//交给Spring容器管理
public class RateLimitAspect {
    private static final int MAX_REQUESTS = 10;//最大请求次数：1秒内最多10次
    private static final int WINDOW_SECONDS = 1;//时间窗口大小：1秒
    private final StringRedisTemplate redisTemplate;//Redis操作工具，用于统计请求次数

    //构造方法，注入StringRedisTemplate
    public RateLimitAspect(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 环绕通知，拦截所有标注@RestController的类中的所有方法
    @Around("@within(org.springframework.web.bind.annotation.RestController)")

    // 限流核心方法
    public Object rateLimit(ProceedingJoinPoint pjp) throws Throwable {
        //获取当前请求的上下文信息
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        //非web请求直接放行
        if (attrs == null) {
            return pjp.proceed();
        }
        //获取HttpServletRequest对象
        HttpServletRequest request = attrs.getRequest();
        //获取客户端IP地址
        String ip = request.getRemoteAddr();
        //获取当前请求的接口路径
        String uri = request.getRequestURI();
        //拼接Redis的key，用于唯一标识同一个IP+接口
        String key = "rate:" + ip + ":" + uri;
        //从Redis获取当前key的计数
        String countStr = redisTemplate.opsForValue().get(key);
        //转换计数，为空则默认为0
        int count = countStr != null ? Integer.parseInt(countStr) : 0;
        //判断是否超过最大请求限制
        if (count >= MAX_REQUESTS) {
            //超过限制抛出业务异常
            throw new BusinessException(429, "请求过于频繁，请稍后再试");
        }
        //请求次数+1
        redisTemplate.opsForValue().increment(key);
        //设置key的过期时间
        redisTemplate.expire(key, WINDOW_SECONDS, TimeUnit.SECONDS);
        //放行，执行目标方法
        return pjp.proceed();
    }
}