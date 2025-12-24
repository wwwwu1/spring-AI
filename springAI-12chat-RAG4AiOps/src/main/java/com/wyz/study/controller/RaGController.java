package com.wyz.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author admin
 */
@RestController
public class RaGController {

    @Resource(name = "qwenChatClient")
    private ChatClient chatClient;
    @Resource
    private VectorStore vectorStore;
    @GetMapping("/rag4aiops")
    public Flux<String> rag(String msg){
        String systemInfo = """
                你是一个运维工程师,按照给出的编码给出对应故障解释,否则回复找不到信息。
                """;
return chatClient.prompt()
        .system(systemInfo)
        .user(msg)
        .advisors(new QuestionAnswerAdvisor(vectorStore))// 向量数据库查询
        .stream()
        .content();
    }
}
