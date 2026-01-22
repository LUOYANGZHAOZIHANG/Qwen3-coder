package com.example.controller;

import com.example.entity.ContentItem;
import com.example.entity.ResponseMessage;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // 开发阶段允许跨域
public class InteractionController {

    @PostMapping("/query")
    public ResponseMessage handleQuery(@RequestBody(required = false) String query) {
        // 模拟根据查询生成内容
        List<ContentItem> contentItems = generateSampleContent(query);
        
        return new ResponseMessage(true, "Query processed successfully", contentItems);
    }

    private List<ContentItem> generateSampleContent(String query) {
        // 这里可以根据实际查询生成不同内容
        // 为了演示，返回一些示例数据
        return Arrays.asList(
            new ContentItem("text", "这是根据您的查询 '" + (query != null ? query : "默认查询") + "' 生成的文字内容。"),
            new ContentItem("code", "{\n  \"language\": \"javascript\",\n  \"content\": \"console.log('Hello World');\\nfunction greet(name) {\\n  return `Hello, ${name}!`;\\n}\\nconsole.log(greet('Qwen'));\"\n}"),
            new ContentItem("table", "{\n  \"headers\": [\"姓名\", \"年龄\", \"职业\"],\n  \"rows\": [\n    [\"张三\", 28, \"工程师\"],\n    [\"李四\", 32, \"设计师\"],\n    [\"王五\", 25, \"产品经理\"]\n  ]\n}"),
            new ContentItem("image", "https://via.placeholder.com/600x400.png?text=示例图片"),
            new ContentItem("video", "https://www.w3schools.com/html/mov_bbb.mp4")
        );
    }

    @GetMapping("/demo")
    public ResponseMessage getDemoData() {
        // 返回演示数据，用于前端独立展示
        List<ContentItem> demoContent = Arrays.asList(
            new ContentItem("text", "欢迎使用通用前端交互页面！这是一个演示页面，展示了如何动态渲染不同类型的内容。"),
            new ContentItem("code", "{\n  \"language\": \"python\",\n  \"content\": \"def fibonacci(n):\\n    if n <= 1:\\n        return n\\n    else:\\n        return fibonacci(n-1) + fibonacci(n-2)\\n\\nprint([fibonacci(i) for i in range(10)])\"\n}"),
            new ContentItem("table", "{\n  \"headers\": [\"产品\", \"价格\", \"库存\"],\n  \"rows\": [\n    [\"笔记本电脑\", \"¥5999\", \"25\"],\n    [\"智能手机\", \"¥3999\", \"50\"],\n    [\"平板电脑\", \"¥2999\", \"30\"]\n  ]\n}"),
            new ContentItem("image", "https://via.placeholder.com/800x400.png?text=产品展示图"),
            new ContentItem("video", "https://www.w3schools.com/html/movie.mp4")
        );

        return new ResponseMessage(true, "演示数据加载成功", demoContent);
    }
}