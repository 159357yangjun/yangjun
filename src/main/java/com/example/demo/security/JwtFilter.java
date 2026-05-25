package com.example.demo.security;
//方法实现
import com.example.demo.common.Constants;//常量
//请求，响应，过滤
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
//
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;


@Component//过滤器，保证请求
public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;//JWT工具类
//构造函数
    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override//拦截所有请求
    //只有子类和当前类可以用
    protected void doFilterInternal
            //请求，响应，过滤器链
            (HttpServletRequest request, HttpServletResponse response,
             FilterChain filterChain) throws ServletException, IOException {
        String token = resolveToken(request);//解析token
        if (StringUtils.hasText(token)) {//token不为空
            try {
                Long userId = jwtUtil.getUserId(token);//获取用户ID
                String username = jwtUtil.getUsername(token);//获取用户名
                String role = jwtUtil.getRole(token);//获取角色
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                        //创建认证令牌
                        userId, null, Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role))
                );
                SecurityContextHolder.getContext().setAuthentication(auth);//设置认证信息
                request.setAttribute("userId", userId);//设置用户ID
                request.setAttribute("username", username);//设置用户名
                request.setAttribute("role", role);//设置角色
            } catch (Exception ignored) {//忽略异常
            }
        }
        filterChain.doFilter(request, response);//继续处理请求
    }

    //获取token
    private String resolveToken(HttpServletRequest request) {
        String bearer = request.getHeader(Constants.TOKEN_HEADER);//获取请求头
        if (StringUtils.hasText(bearer) && bearer.startsWith(Constants.TOKEN_PREFIX)) {//token不为空且以前缀开头
            return bearer.substring(Constants.TOKEN_PREFIX.length());//返回token
        }
        return null;
    }
}
