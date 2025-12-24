package com.wyz.study.controller;

import com.wyz.study.util.DateTimeTools;
import com.wyz.study.util.ExpressTools;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Map;

/**
 * @author admin
 */
@RestController
public class ExpressController {
    @Resource
    private ChatClient chatClient;
    @GetMapping("/expresstool/chat")
    public Flux<String> chat(String msg){
        return chatClient
                .prompt(msg)
                .tools(new ExpressTools(),new DateTimeTools())
                .stream()
                .content();
    }
}
