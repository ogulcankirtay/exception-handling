package com.oglcnkrty.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableJpaRepositories(basePackages = {"com.oglcnkrty"})
@EntityScan(basePackages = {"com.oglcnkrty"})
@ComponentScan(basePackages = {"com.oglcnkrty"})
@SpringBootApplication
@EnableScheduling
public class ExceptionHandllingApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExceptionHandllingApplication.class, args);
    }

}
