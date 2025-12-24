package com.wyz.study.controller;

import com.wyz.study.config.MySQLChatMemory;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;



@RestController
public class MySQLChatMemoryController
{
    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;
    @Resource
    private MySQLChatMemory mySQLChatMemory;

    //http://localhost:6007/mysqlchatmemory/chat?question=1加7等于多少直接给答案&sessionID=3
    @GetMapping("/mysqlchatmemory/chat")
    public Flux<String> chat(String question, String sessionID)
    {
        // 上下文管理对象
        MessageChatMemoryAdvisor messageChatMemoryAdvisor = MessageChatMemoryAdvisor.builder(mySQLChatMemory)//初始化构建器，传入 ChatMemory 实例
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
