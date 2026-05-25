package com.example.demo.vo;

import com.example.demo.entity.User;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "登录响应结果")
public class LoginVO {

    @Schema(description = "JWT令牌")
    private String token;

    @Schema(description = "用户信息")
    private User user;

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
