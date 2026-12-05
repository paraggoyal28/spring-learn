package com.example.spring.springsecurityproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class SpringSecurityProjectApplication {

    public static void main(String[] args) {

        SpringApplication.run(SpringSecurityProjectApplication.class, args);
    }

}
