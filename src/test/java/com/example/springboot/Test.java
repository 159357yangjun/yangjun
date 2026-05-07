package com.example.springboot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// 只加 @SpringBootTest，不要加 @SpringBootApplication！
@SpringBootTest
class MyPracticeTest {

    @Test
    void test1() {
        System.out.println("这是练习代码1");
    }

    @Test
    void test2() {
        System.out.println("这是练习代码2");
    }
}