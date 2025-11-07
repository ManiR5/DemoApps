package com.example.demo.config;

import com.example.demo.service.TestService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DupConfig {

    @Bean
    public TestService testService2() {
        System.out.println("Creating TestService bean");
        return new TestService();
    }
}
