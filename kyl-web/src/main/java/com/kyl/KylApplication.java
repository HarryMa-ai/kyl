package com.kyl;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * @author WanJl
 * @version 1.0
 * @title KylApplication
 * @description
 * @create 2026/1/21
 */
@SpringBootApplication
@EnableCaching  // 开启缓存
public class KylApplication {
    public static void main(String[] args) {
        SpringApplication.run(KylApplication.class,args);
    }
}
