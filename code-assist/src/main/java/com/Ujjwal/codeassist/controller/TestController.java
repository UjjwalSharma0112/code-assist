package com.Ujjwal.codeassist.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Code Assist";
    }

    @GetMapping("/secret")
    public String secret() {
        return "You are authenticated!";
    }
}