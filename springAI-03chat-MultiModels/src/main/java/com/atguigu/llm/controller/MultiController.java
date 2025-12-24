package com.atguigu.llm.controller;

import cn.hutool.core.date.DateTime;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author admin
 */
@RestController
public class MultiController {
    @Resource(name = "deepseek")
    private OpenAiChatModel deepseek;

    @Resource(name = "qwen")
    private OpenAiChatModel qwen;

    @GetMapping("/chat")
    public String chat(@RequestParam(name = "question",defaultValue = "你是谁") String question)
    {
        String result = deepseek.call(question);
        System.out.println("deepseek result:" + result);
        return result;
    }

    @GetMapping("/chat2")
    public String chat2(@RequestParam(name = "question",defaultValue = "你是谁") String question)
    {
        String result = qwen.call(question);
        System.out.println("qwen result:" + result);
        return result;
    }
}
