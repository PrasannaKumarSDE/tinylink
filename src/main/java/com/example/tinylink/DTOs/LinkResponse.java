package com.example.tinylink.DTOs;


import java.time.Instant;

public class LinkResponse {
    private String code;
    private String url;
    private long clicks;
    private Instant createdAt;
    private Instant lastClicked;

    public LinkResponse() {}
    // getters & setters

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public long getClicks() {
		return clicks;
	}

	public void setClicks(long clicks) {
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
}
