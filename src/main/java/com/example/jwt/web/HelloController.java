package com.example.jwt.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/hello/public")
    public Map<String, Object> pub() {
        return Map.of("message", "Hello (public)");
    }

    @GetMapping("/api/hello/secure")
    public Map<String, Object> secure() {
        return Map.of("message", "Hello (secure) — you have a valid JWT");
    }
}
