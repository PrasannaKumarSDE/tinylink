package com.example.tinylink.service;



import com.example.tinylink.DTOs.CreateLinkRequest;
import com.example.tinylink.exception.ResourceExistsException;
import com.example.tinylink.model.Link;
import com.example.tinylink.repository.LinkRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class LinkService {
    private final LinkRepository repo;
    private final Random random = new Random();

    public LinkService(LinkRepository repo) {
        this.repo = repo;
    }

    private static final String CODE_REGEX = "^[A-Za-z0-9]{6,8}$";
    private static final String ALPHANUM = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public List<Link> listAll() {
        return repo.findAll();
    }

    public Optional<Link> getByCode(String code) {
        return repo.findByCode(code);
    }

    @Transactional
    public Link create (CreateLinkRequest req) {
        String code = req.getCode();
        if (code != null && !code.isBlank()) {
            if (!code.matches(CODE_REGEX)) {
                throw new IllegalArgumentException("Code must match [A-Za-z0-9]{6,8}");
            }
            if (repo.existsByCode(code)) {
                throw new ResourceExistsException("Code already exists");
            }
        } else {
            // generate until unique
            code = generateUniqueCode();
        }

        if (!isValidUrl(req.getUrl())) {
            throw new IllegalArgumentException("Invalid URL");
        }

        Link link = new Link(code, req.getUrl().trim());
        return repo.save(link);
    }

    @Transactional
    public void deleteByCode(String code) {
        // throws if not found? We let controller handle not found behavior.
        repo.deleteByCode(code);
    }

    @Transactional
    public Link incrementClick(String code) {
        Link link = repo.findByCode(code).orElseThrow();
        link.setClicks(link.getClicks() + 1);
        link.setLastClicked(Instant.now());
        return repo.save(link);
    }

    private boolean isValidUrl(String urlStr) {
        if (urlStr == null) return false;
        try {
            URI uri = new URI(urlStr.trim());
            String scheme = uri.getScheme();
            return scheme != null && (scheme.equals("http") || scheme.equals("https"));
        } catch (URISyntaxException e) {
            return false;
        }
    }

    private String generateUniqueCode() {
        String code;
        int attempts = 0;
        do {
            code = randomCode(6);
            attempts++;
            if (attempts > 10_000) throw new RuntimeException("Unable to generate unique code");
        } while (repo.existsByCode(code));
        return code;
    }

    private String randomCode(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = random.nextInt(ALPHANUM.length());
            sb.append(ALPHANUM.charAt(idx));
        }
        return sb.toString();
    }
}
