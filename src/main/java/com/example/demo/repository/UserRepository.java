package com.example.demo.repository;

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findUserByPhoneAndCaptcha(String phone, String captcha, long expireTime);

    User findUserByNameAndCaptcha(String name, String captcha, long expireTime);

    User findUserByName(String name);

    User findUserByPhone(String phone);
}