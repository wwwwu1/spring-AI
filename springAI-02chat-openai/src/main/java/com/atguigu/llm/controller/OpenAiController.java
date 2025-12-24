package com.atguigu.llm.controller;

import cn.hutool.core.date.DateTime;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author admin
 */
@RestController
public class OpenAiController {
    //第1版
    @Resource
    private OpenAiChatModel openAiChatModel;
    //第2版 chatClient不能被ioc容器进行注入和管理声明周期
    private ChatClient chatClient;

    @Resource
    private ChatModel chatModel;

    public OpenAiController(ChatModel chatModel){
        this.chatClient = ChatClient.builder(chatModel).build();
}
    @GetMapping("/chat")
    public String chat(@RequestParam(name = "question", defaultValue = "你好，你是谁") String question) {
        String result = openAiChatModel.call(question);
        System.out.println(result);
        return DateTime.now().toString() + "<br> \t" + result;
    }

    @GetMapping("/chat2")
    public String chat2(@RequestParam(name = "question", defaultValue = "你好，请说一下程序员职业") String question) {
        ChatResponse chatResponse = chatClient.prompt(question).call().chatResponse();
        String result = chatResponse.getResult().getOutput().getText();
        System.out.println(result);
        return DateTime.now().toString() + "<br> \t" + result;
    }

    @GetMapping("/chat3")
    public Flux<String> chat3(@RequestParam(name = "question", defaultValue = "你好，请说一下厨师职业") String question) {
       return chatModel.stream(question);
    }
}
