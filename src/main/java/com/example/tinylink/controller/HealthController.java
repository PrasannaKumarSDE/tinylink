package com.example.tinylink.controller;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class HealthController {
    @Value("${app.version:1.0}")
    private String version;

    @GetMapping("/healthz")
    public Map<String, Object> health() {
        return Map.of("ok", true, "version", version);
    }
}
