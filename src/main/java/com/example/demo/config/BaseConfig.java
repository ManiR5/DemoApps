package com.example.demo.config;

import com.example.demo.service.TestService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
//@Component
public class BaseConfig {

    @Bean
    public TestService testService2() {
        System.out.println("Creating TestService bean");
        return new TestService();
    }

    @Bean
    public TestService testService1() {
        System.out.println("Creating TestService1 bean");
        return new TestService();
    }

    //@Bean
//    public String myRunner() {
//        testService();
//        testService();
//        return "Success";
//    }


}
