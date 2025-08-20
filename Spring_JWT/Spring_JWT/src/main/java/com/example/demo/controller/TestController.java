package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to JWT Protected API!";
    }
}

