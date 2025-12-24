package com.wyz.streamout.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import javax.naming.Name;

/**
 * @author admin
 */
@RestController
public class StreamController {
    //V1 通过ChatModel实现stream实现流式输出
    @Resource(name = "deepseek")
    private OpenAiChatModel deepseek;
    @Resource(name = "qwen")
    private OpenAiChatModel qwen;

    @GetMapping("stram/flux2")
    public Flux<String> chatFlux2(@RequestParam(name = "question", defaultValue = "你是谁") String question) {
        return deepseek.stream(question);
    }

    @GetMapping("stram/flux3")
    public Flux<String> chatFlux3(@RequestParam(name = "question", defaultValue = "你是谁") String question) {
        return qwen.stream(question);
    }
    //V2 通过ChatClient实现stream实现流式输出
    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;
    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;
    @GetMapping("stram/flux4")
    public Flux<String> chatFlux4(@RequestParam(name = "question", defaultValue = "你是谁") String question) {
        return deepseekChatClient.prompt(question).stream().content();
    }
    @GetMapping("stram/flux5")
    public Flux<String> chatFlux5(@RequestParam(name = "question", defaultValue = "你是谁") String question) {
        return qwenChatClient.prompt(question).stream().content();
    }
}
