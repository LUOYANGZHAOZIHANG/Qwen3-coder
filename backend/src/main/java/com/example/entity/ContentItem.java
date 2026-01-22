package com.example.entity;

public class ContentItem {
    private String type; // text, code, table, image, video
    private Object content; // 根据type存储不同类型的内容
    
    public ContentItem() {}
    
    public ContentItem(String type, Object content) {
        this.type = type;
        this.content = content;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Object getContent() {
        return content;
    }

    public void setContent(Object content) {
        this.content = content;
    }
}