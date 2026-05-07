package com.example.demo.repository;
//继承接口
import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {

    // 【修复】去掉多余的 expireTime 参数 — 过期校验已在 Service 层处理
    User findUserByPhoneAndCaptcha(String phone, String captcha);

    // 【修复】同上
    User findUserByNameAndCaptcha(String name, String captcha);

    User findUserByName(String name);

    User findUserByPhone(String phone);
}