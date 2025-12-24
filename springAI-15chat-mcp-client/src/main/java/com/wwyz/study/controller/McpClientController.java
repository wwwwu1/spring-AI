package com.wwyz.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author admin
 */
@RestController
//使用mcp后调用其他服务所写好的tool工具函数，减少了自己进行写工具的操作，但是配置文件却增多了
public class McpClientController {
    @Resource
    private ChatClient chatClient;
    @Resource
    private ChatModel chatModel;
    @GetMapping("/mcpclient/chat")
    public Flux<String> chat(@RequestParam(name = "msg",defaultValue = "北京") String msg)
    {

        return chatClient.prompt(msg).stream().content();
    }
    @RequestMapping("/mcpclient/chat2")
    public Flux<String> chat2(@RequestParam(name = "msg",defaultValue = "北京") String msg)
    {
        return chatModel.stream(msg);
    }
}

