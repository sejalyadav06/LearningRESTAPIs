package com.SpringBoot.LearningRESTAPIs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// Combines @Configuration, @EnableAutoConfiguration,
// and @ComponentScan annotations.
// Marks this class as the starting point of the Spring Boot application.
@SpringBootApplication
public class LearningRestapIsApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearningRestapIsApplication.class, args);
    }
}