package com.sale.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(exclude = { org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class })
@ComponentScan(basePackages = "com.sale.backend") // Thêm dòng này để quét toàn bộ package
public class Backend {
    public static void main(String[] args) {
        SpringApplication.run(Backend.class, args);
    }
}