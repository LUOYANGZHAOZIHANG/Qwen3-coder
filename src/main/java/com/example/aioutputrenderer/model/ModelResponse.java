package com.example.aioutputrenderer.model;

import java.util.List;

public class ModelResponse {
    private String id;
    private List<ContentBlock> contentBlocks;
    private String timestamp;
    private String modelInfo;

    public ModelResponse() {}

    public ModelResponse(String id, List<ContentBlock> contentBlocks, String timestamp, String modelInfo) {
        this.id = id;
        this.contentBlocks = contentBlocks;
        this.timestamp = timestamp;
        this.modelInfo = modelInfo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<ContentBlock> getContentBlocks() {
        return contentBlocks;
    }

    public void setContentBlocks(List<ContentBlock> contentBlocks) {
        this.contentBlocks = contentBlocks;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getModelInfo() {
        return modelInfo;
    }

    public void setModelInfo(String modelInfo) {
        this.modelInfo = modelInfo;
    }
}