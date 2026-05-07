package com.example.demo.service;
//写主要业务判断逻辑
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();


    public User postUserByNameAndPhoneAndCaptcha(String name, String phone, String captcha) {
        boolean isPhone = phone.matches("^1[3-9]\\d{9}$");
        //生成验证码
        Random random = new Random();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        captcha = sb.toString();
        //时间
        long time = System.currentTimeMillis() + 5 * 60 * 1000L;

        User existingUser;
        if (isPhone) {
            existingUser = userRepository.findUserByPhone(phone);
        } else {
            existingUser = userRepository.findUserByName(name);
        }

        if (existingUser == null) {
            existingUser = new User();
        }

        existingUser.setName(name);
        existingUser.setPhone(phone);

        existingUser.setCaptcha(captcha);
        existingUser.setExpire_time(time);
        return userRepository.save(existingUser);
    }

    // ===================== 登录 =====================
    public User postUserByNameAndPasswordAndCaptchaAndExpire_time(String name, String password, String captcha, long expireTime) {
        User user;
        boolean isPhone = name.matches("^1[3-9]\\d{9}$");

        if (isPhone) {
            user = userRepository.findUserByPhoneAndCaptcha(name, captcha);  // 【修复】去掉多余参数
        } else {
            user = userRepository.findUserByNameAndCaptcha(name, captcha);  // 【修复】去掉多余参数
        }

        if (user == null) {
            return null;
        }

        long currentTime = System.currentTimeMillis();
        if (currentTime > user.getExpire_time()) {
            return null;
        }

        boolean passwordCorrect = encoder.matches(password, user.getPassword());

        if (passwordCorrect) {
            user.setCaptcha(null);
            user.setExpire_time(0);
            userRepository.save(user);
        }
        String encryptPwd = encoder.encode(password);//加密密码
        user.setName(name);
        user.setPassword(encryptPwd);
        user.setCaptcha(null);
        user.setExpire_time(0);

        return passwordCorrect ? user : null;
    }

//注册
    public User postUserByNameAndPasswordAndCaptchaAndPhoneAndExpire_time(String name, String password, String captcha, String phone) {
        // 【修复】只拦截已设置密码的已注册用户，允许验证码创建的未完成用户继续注册
        User existing = userRepository.findUserByName(name);
        if (existing != null && existing.getPassword() != null) {
            return null;
        }
//判断格式
        boolean isPhoneValid = phone.matches("^1[3-9]\\d{9}$");
        boolean isPasswordValid = password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,}$");

        if (!isPhoneValid || !isPasswordValid) {
            return null;
        }
//对象创建
        User user = userRepository.findUserByPhoneAndCaptcha(phone, captcha);  // 【修复】去掉多余参数

        if (user == null) {
            return null;
        }

        long currentTime = System.currentTimeMillis();
        if (currentTime > user.getExpire_time()) {
            return null;
        }

        String encryptPwd = encoder.encode(password);//加密密码
        user.setName(name);
        user.setPassword(encryptPwd);
        user.setCaptcha(null);
        user.setExpire_time(0);

        return userRepository.save(user);
    }
}