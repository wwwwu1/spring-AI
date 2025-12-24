package com.wyz.study;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @auther zzyy
 * @create 2025-07-09 17:28
 */
@SpringBootApplication
@MapperScan("com.wyz.study.mapper") //import org.mybatis.spring.annotation.MapperScan;
public class SpringAi07chatPersistentApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAi07chatPersistentApplication.class, args);
    }

}
