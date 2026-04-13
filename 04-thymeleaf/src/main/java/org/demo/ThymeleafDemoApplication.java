package org.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.demo.mapper")
public class ThymeleafDemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(ThymeleafDemoApplication.class, args);

    }
}
