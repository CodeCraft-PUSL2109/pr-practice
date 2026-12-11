package com.codecraft.demo_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Demo repository only: a minimal endpoint to show the app is running.
@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello!! this is from demo application";
    }
}