package com.example.demo.controller;

import com.example.demo.service.SecondService;
import com.example.demo.service.TestService;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    SecondService secondService;
    TestService testService1;

    Controller( SecondService secondService, TestService testService1) {
        this.testService1 = testService1;
        this.secondService = secondService;
        String str = testService1.getTestMessage();
        System.out.println("Controller initialized with message: " + str);
    }

    @PostConstruct
    public void init() {
        String str = testService1.getTestMessage();
        System.out.println("Controller post-construct initialized with message: " + str);
    }

    @GetMapping("/test")
    public ResponseEntity<String> getTestMessage() {
        return new ResponseEntity<>(testService1.getTestMessage(), HttpStatusCode.valueOf(200));
    }
}
