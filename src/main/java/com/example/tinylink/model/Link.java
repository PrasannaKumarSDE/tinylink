package com.example.tinylink.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "links", uniqueConstraints = @UniqueConstraint(columnNames = "code"))
public class Link {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 8, nullable = false, unique = true)
    private String code;

    @Column(name = "target_url", columnDefinition = "TEXT", nullable = false)
    private String targetUrl;

    @Column(nullable = false)
    private Long clicks = 0L;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "last_clicked")
    private Instant lastClicked;

    // getters and setters
    public Link() {}
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getTargetUrl() {
		return targetUrl;
	}
	public void setTargetUrl(String targetUrl) {
		this.targetUrl = targetUrl;
	}
	public Long getClicks() {
		return clicks;
	}
	public void setClicks(Long clicks) {
		this.clicks = clicks;
	}
	public Instant getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
	public Instant getLastClicked() {
		return lastClicked;
	}
	public void setLastClicked(Instant lastClicked) {
		this.lastClicked = lastClicked;
	}
	public Link(String code, String targetUrl) {
        this.code = code;
        this.targetUrl = targetUrl;
    }
    // getters and setters below (omitted here for brevity)
    // generate or paste full getters/setters in codebase
    // ...
}
