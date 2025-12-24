package com.wyz.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

/**
 * @auther zzyy
 * @create 2025-07-09 17:33
 */

@RestController
public class ChatMemoryController
{
    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;

    /**
     * @Description: 等价ChatMemory chatMemory = MessageWindowChatMemory.builder().maxMessages(10).build();
     * @Auther: zzyybs@126.com
     */
    @Resource
    ChatMemory chatMemory;


    //http://localhost:6007/chatmemory/chat?question=1加7等于多少直接给答案&sessionID=2
    @GetMapping("/chatmemory/chat")
    public Flux<String> chat(String question, String sessionID)
    {
        MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(chatMemory)//初始化构建器，传入 ChatMemory 实例
                .conversationId(sessionID)//设置会话 ID（可选）
                .scheduler(Schedulers.boundedElastic())//设置调度器（用于异步写入内存/持久化）
                .build();



        return deepseekChatClient.prompt()
                .user(question)
                .advisors(messageChatMemoryAdvisor)  // 关键代码：大模型注入记忆功能
                .stream()
                .content();
    }
}
