package com.wyz.promot.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


@RestController
public class PromptController
{
    @Resource(name = "deepseek")
    private OpenAiChatModel deepseekOpenAiChatModel;
    @Resource(name = "qwen")
    private OpenAiChatModel qwenOpenAiChatModel;


    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;
    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    // http://localhost:6005/prompt/chat?question=火锅介绍下    此案例回答：无可奉告
    // http://localhost:6005/prompt/chat?question=商标法
    @GetMapping("/prompt/chat")
    public Flux<String> chat(String question)
    {
        return deepseekChatClient.prompt()
                .system("你是一个法律助手，只回答法律问题，其它问题回复，非法律问题无可奉告")  // AI 能力边界
                .user(question)
                .stream()
                .content();
    }

    /**
     * http://localhost:6005/prompt/chat2?question=葫芦娃
     * @param question
     * @return Flux<ChatResponse>  包含一大堆元数据
     */
    @GetMapping("/prompt/chat2")
    public Flux<ChatResponse> chat2(String question)
    {
        // 用户消息
        UserMessage userMessage = new UserMessage(question);
        // 系统消息
        SystemMessage systemMessage = new SystemMessage("你是一个讲故事的助手,每个故事控制在300字以内");

        Prompt prompt = new Prompt(userMessage, systemMessage);

        return deepseekOpenAiChatModel.stream(prompt);

    }

    /**
     * http://localhost:6005/prompt/chat3?question=葫芦娃
     * @param question
     * @return
     */
    @GetMapping("/prompt/chat3")
    public Flux<String> chat3(String question)
    {
        // 用户消息
        UserMessage userMessage = new UserMessage(question);
        // 系统消息
        SystemMessage systemMessage = new SystemMessage("你是一个讲故事的助手,每个故事控制在800字以内，用html格式输出");

        Prompt prompt = new Prompt(userMessage, systemMessage);

        return deepseekOpenAiChatModel.stream(prompt)
                .map(response -> response.getResults().get(0).getOutput().getText());
    }
}

