package com.example.tinylink.controller;


import com.example.tinylink.DTOs.CreateLinkRequest;
import com.example.tinylink.DTOs.LinkResponse;
import com.example.tinylink.model.Link;
import com.example.tinylink.service.LinkService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/links")
public class LinkController {
    private final LinkService service;

    public LinkController(LinkService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<?> createLink(@RequestBody CreateLinkRequest req) {
        Link link = service.create(req);
        LinkResponse resp = toResp(link);
        return ResponseEntity.created(URI.create("/api/links/" + link.getCode())).body(resp);
    }

    @GetMapping
    public List<LinkResponse> allLinks() {
        return service.listAll().stream().map(this::toResp).collect(Collectors.toList());
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> getOne(@PathVariable String code) {
        var opt = service.getByCode(code);

        if (opt.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "not found"));
        }

        return ResponseEntity.ok(toResp(opt.get()));
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> delete(@PathVariable String code) {
        if (service.getByCode(code).isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "not found"));
        }
        service.deleteByCode(code);
        return ResponseEntity.noContent().build();
    }

    private LinkResponse toResp(Link link) {
        LinkResponse r = new LinkResponse();
        r.setCode(link.getCode());
        r.setUrl(link.getTargetUrl());
        r.setClicks(link.getClicks());
        r.setCreatedAt(link.getCreatedAt());
        r.setLastClicked(link.getLastClicked());
        return r;
    }
}
