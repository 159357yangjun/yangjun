package com.example.demo.security;
//封装请求属性封装类型，用于获取HttpServletRequest对象
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component//交给spring容器管理
public class JwtUtil {//JWT工具类
    @Value("${jwt.secret}")
    private String secret;//密钥

    @Value("${jwt.expiration}")
    private long expiration;//过期时间

    //生成token
    public String generateToken(Long userId, String username, String role) {
        return JWT.create()//创建JWT对象
                .withClaim("userId", userId)//添加用户ID
                .withClaim("username", username)//添加用户名
                .withClaim("role", role)//添加角色
                .withIssuedAt(new Date())//添加发行时间
                .withExpiresAt(new Date(System.currentTimeMillis() + expiration))//添加过期时间
                .sign(Algorithm.HMAC256(secret));//签名
    }

    //验证token
    public DecodedJWT verifyToken(String token) {
        JWTVerifier verifier = JWT.require(Algorithm.HMAC256(secret)).build();//创建JWT验证器
        return verifier.verify(token);//验证token
    }

    //获取用户ID
    public Long getUserId(String token) {
        return verifyToken(token).getClaim("userId").asLong();//获取用户ID
    }

    public String getUsername(String token) {
        return verifyToken(token).getClaim("username").asString();//获取用户名
    }

    //获取角色
    public String getRole(String token) {
        return verifyToken(token).getClaim("role").asString();
    }
}
