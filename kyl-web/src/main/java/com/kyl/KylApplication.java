package com.kyl;


import org.mybatis.spring.annotation.MapperScan;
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
@MapperScan("com.kyl.mapper")
public class KylApplication {
    public static void main(String[] args) {
        SpringApplication.run(KylApplication.class,args);
    }
}
