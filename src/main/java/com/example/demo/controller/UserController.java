package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        User user1 = userService.postUserByNameAndPasswordAndCaptchaAndExpire_time(user.getName(), user.getPassword(), user.getCaptcha(),user.getExpire_time());
        return user1;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        User user1 = userService.postUserByNameAndPasswordAndCaptchaAndPhoneAndExpire_time(user.getName(), user.getPassword(), user.getCaptcha(), user.getPhone(), user.getExpire_time());
        return user1;
    }
    @PostMapping("/captcha")
    public User captcha(@RequestBody User user) {
        User user1 = userService.postUserByNameAndPhoneAndCaptcha(user.getName(), user.getPhone(), user.getCaptcha());
        return user1;
    }
}