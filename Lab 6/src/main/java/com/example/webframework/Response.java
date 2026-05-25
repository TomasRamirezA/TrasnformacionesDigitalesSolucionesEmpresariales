package com.example.webframework;

public class Response {
    private String contentType;

    public Response() {
        this.contentType = "text/html";
    }

    public void type(String contentType) {
        this.contentType = contentType;
    }

    public String type() {
        return contentType;
    }
}
