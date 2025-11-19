package com.example.tinylink.controller;

import com.example.tinylink.service.LinkService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Controller
public class RedirectController {
    private final LinkService service;

    public RedirectController(LinkService service) { this.service = service; }

    @GetMapping("/{code:[A-Za-z0-9]{6,8}}")
    public ResponseEntity<?> redirect(@PathVariable String code) {
        // find link
        return service.getByCode(code).map(link -> {
            // Update clicks and lastClicked
            service.incrementClick(code);
            // 302 redirect
            return ResponseEntity.status(302).location(URI.create(link.getTargetUrl())).build();
        }).orElseGet(() -> ResponseEntity.status(404).body("Not Found"));
    }
}
