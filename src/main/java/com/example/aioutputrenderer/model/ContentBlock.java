package com.example.aioutputrenderer.model;

public class ContentBlock {
    private String type; // text, table, code, image, video
    private Object content;
    
    public ContentBlock() {}
    
    public ContentBlock(String type, Object content) {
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