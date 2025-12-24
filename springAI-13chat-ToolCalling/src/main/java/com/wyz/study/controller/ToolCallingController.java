package com.wyz.study.controller;

import com.wyz.study.util.DateTimeTools;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.model.tool.ToolCallingChatOptions;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author admin
 */
@RestController
public class ToolCallingController {
    @Resource
    private ChatModel chatModel;

    @Resource
    private ChatClient chatClient;

    //第1中方法，使用chatmodel进行工具的注入操作
    @GetMapping("/toolcall/chat")
    public String chat(@RequestParam(name = "msg", defaultValue = "你是谁，现在几点了") String msg) {
        //将工具注入到工具集合当中
        ToolCallback[] tools = ToolCallbacks.from(new DateTimeTools());
        // 2.将工具集设置到 Chat 属性
        ToolCallingChatOptions options = ToolCallingChatOptions.builder()
                .toolCallbacks(tools)
                .build();
        // 3.构建提示词
        Prompt prompt = new Prompt(msg, options);

        return chatModel.call(prompt).getResult().getOutput().getText();
    }

    @GetMapping("/toolcall/chat2")
    public Flux<String> chat2(@RequestParam(name = "msg", defaultValue = "你是谁，现在几点了") String msg) {
        return chatClient
                .prompt(msg)
                .tools(new DateTimeTools())
                .stream()
                .content();
    }
}
