package com.text.doem2;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.text.doem2.mapper")
public class Doem2Application {

    public static void main(String[] args) {
        SpringApplication.run(Doem2Application.class, args);
    }

}
