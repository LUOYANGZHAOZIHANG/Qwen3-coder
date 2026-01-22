package com.example.aioutputrenderer.controller;

import com.example.aioutputrenderer.model.ContentBlock;
import com.example.aioutputrenderer.model.ModelResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ModelOutputController {

    @PostMapping("/render")
    public ResponseEntity<ModelResponse> renderModelOutput(@RequestBody Map<String, Object> requestData) {
        // Extract data from request
        String modelId = (String) requestData.get("modelId");
        List<Map<String, Object>> blocks = (List<Map<String, Object>>) requestData.get("blocks");

        // Create content blocks
        List<ContentBlock> contentBlocks = new ArrayList<>();
        for (Map<String, Object> block : blocks) {
            String type = (String) block.get("type");
            Object content = block.get("content");
            contentBlocks.add(new ContentBlock(type, content));
        }

        // Create response object
        ModelResponse response = new ModelResponse();
        response.setId(modelId + "_" + System.currentTimeMillis());
        response.setContentBlocks(contentBlocks);
        response.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        response.setModelInfo("Model: " + modelId);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/demo")
    public ResponseEntity<ModelResponse> getDemoResponse() {
        List<ContentBlock> contentBlocks = new ArrayList<>();
        
        // Text block
        contentBlocks.add(new ContentBlock("text", "这是一个演示文本内容。这是通用AI模型输出渲染器，可以处理多种类型的内容。"));
        
        // Code block
        contentBlocks.add(new ContentBlock("code", Map.of(
            "language", "java",
            "content", "public class HelloWorld {\n    public static void main(String[] args) {\n        System.out.println(\"Hello, World!\");\n    }\n}"
        )));
        
        // Table block
        contentBlocks.add(new ContentBlock("table", Map.of(
            "headers", List.of("姓名", "年龄", "职业"),
            "rows", List.of(
                List.of("张三", "25", "工程师"),
                List.of("李四", "30", "设计师"),
                List.of("王五", "28", "产品经理")
            )
        )));
        
        // Image block
        contentBlocks.add(new ContentBlock("image", Map.of(
            "url", "https://via.placeholder.com/600x400.png?text=示例图片",
            "alt", "示例图片"
        )));
        
        // Video block
        contentBlocks.add(new ContentBlock("video", Map.of(
            "url", "https://www.w3schools.com/html/mov_bbb.mp4",
            "controls", true
        )));

        ModelResponse response = new ModelResponse();
        response.setId("demo_" + System.currentTimeMillis());
        response.setContentBlocks(contentBlocks);
        response.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        response.setModelInfo("Demo Model");

        return ResponseEntity.ok(response);
    }
}