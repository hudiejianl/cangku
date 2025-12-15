package com.shujuku.cangku;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.shujuku.cangku.mapper")
public class CangkuApplication {

    public static void main(String[] args) {
        SpringApplication.run(CangkuApplication.class, args);
    }

}
