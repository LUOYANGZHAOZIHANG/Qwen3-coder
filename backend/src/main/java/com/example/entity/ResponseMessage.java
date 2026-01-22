package com.example.entity;

import java.util.List;

public class ResponseMessage {
    private boolean success;
    private String message;
    private List<ContentItem> data;

    public ResponseMessage() {}

    public ResponseMessage(boolean success, String message, List<ContentItem> data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<ContentItem> getData() {
        return data;
    }

    public void setData(List<ContentItem> data) {
        this.data = data;
    }
}