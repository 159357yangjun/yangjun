package com.example.demo.config;

import com.example.demo.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration//配置类
@EnableWebSecurity//启用Web安全
public class SecurityConfig {
    private final JwtFilter jwtFilter;//JWT登录令牌过滤器（token）
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean//Bean注解，将PasswordEncoder对象交给Spring容器管理
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();//加密
    }

    @Bean//创建安全规则
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                //关闭CSRF
            .csrf(csrf -> csrf.disable())
                //设置认证方式（session：Cookil）
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                    //不登录就能访问
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/doc.html", "/doc.html/**").permitAll()
                .requestMatchers("/webjars/**").permitAll()
                .requestMatchers("/v3/api-docs/**").permitAll()
                .requestMatchers("/v3/api-docs").permitAll()
                .requestMatchers("/swagger-resources/**").permitAll()
                .requestMatchers("/swagger-resources").permitAll()
                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/swagger-ui.html").permitAll()
                .requestMatchers("/favicon.ico").permitAll()
                    //限制：仅管理员可以访问
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .requestMatchers("/api/auditor/**").hasAnyRole("ADMIN", "AUDITOR")
                .anyRequest().authenticated()//其他请求都需要登录
            )
                //JWT过滤器
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();//交给spring容器管理
    }
}
