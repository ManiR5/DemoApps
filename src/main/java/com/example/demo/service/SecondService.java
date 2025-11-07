package com.example.demo.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class SecondService {

    TestService testService1;

    SecondService(TestService testService1) {
        this.testService1 = testService1;
        System.out.println("SecondService initialized");
    }

    @PostConstruct
    void init() {
        System.out.println("SecondService post-construct initialized");
    }

    public String getSecondMessage() {
        return "Hello, this is a message from SecondService!";
    }
}
