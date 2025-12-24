package com.wyz.study.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * @auther zzyy
 * @create 2025-07-09 17:33
 */

@RestController
public class AssistantController
{
    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    // 保存历史消息
    List<Message> messageList = new LinkedList<>();

    /**
     * @param question
     * @return
     *
     * http://localhost:6007/assistant/chat?question=3加5等于几
     *
     *
     */
    @GetMapping("/assistant/chat")
    public String chat(String question)
    {
        // 问题
        messageList.add(new UserMessage(question));



        // 答案
        AssistantMessage assistantMessage = qwenChatClient.prompt()
                //关键实现代码 ChatClient.messages(List<Message>)
                .messages(messageList)
                .call()
                .chatResponse()
                .getResult()
                .getOutput();

        messageList.add(assistantMessage);




        String result = assistantMessage.getText();



        System.out.println(result);

        return result;
    }
}
