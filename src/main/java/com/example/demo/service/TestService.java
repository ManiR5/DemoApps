package com.example.demo.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

//@Service
public class TestService {

    public TestService() {
        System.out.println("TestService initialized");
    }

    @PostConstruct
    void init() {
        System.out.println("TestService post-construct initialized");
    }

    public String getTestMessage() {
        return "Hello, this is a test message from TestService!";
    }
}
