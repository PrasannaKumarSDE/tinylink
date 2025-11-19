package com.example.tinylink.DTOs;



public class CreateLinkRequest {
    private String code; // optional
    private String url;  // required

    public CreateLinkRequest() {}
    public CreateLinkRequest(String code, String url) {
        this.code = code;
        this.url = url;
    }
    // getters & setters
	public String getCode() {
		return code;
	}
	@Override
	public String toString() {
		return "CreateLinkRequest [code=" + code + ", url=" + url + ", getCode()=" + getCode() + ", getUrl()="
				+ getUrl() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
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
}
