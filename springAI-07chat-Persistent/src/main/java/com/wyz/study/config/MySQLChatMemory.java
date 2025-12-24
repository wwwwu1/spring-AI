package com.wyz.study.config;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wyz.study.entities.ChatMessageDO;
import com.wyz.study.mapper.ChatMessageDOMapper;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @auther zzyy
 * @create 2025-07-09 17:37
 */

@Component
public class MySQLChatMemory implements ChatMemory
{
    @Resource
    private ChatMessageDOMapper mapper;

    @Override
    public void add(String conversationId, Message message)
    {
        ChatMessageDO chatMessageDO = new ChatMessageDO();
        chatMessageDO.setConversationId(conversationId);
        chatMessageDO.setRole(message.getMessageType().name());
        chatMessageDO.setContext(message.getText());
        mapper.insert(chatMessageDO);
    }

    @Override
    public void add(String conversationId, List<Message> messages)
    {
        messages.forEach(message -> add(conversationId, message));
    }

    @Override
    public List<Message> get(String conversationId)
    {
        LambdaQueryWrapper<ChatMessageDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ChatMessageDO::getConversationId, conversationId);

        return mapper.selectList(lambdaQueryWrapper)
                .stream()
                .limit(20)
                .map(e -> new UserMessage(e.getContext()))
                .collect(Collectors.toList());
    }

    @Override
    public void clear(String conversationId)
    {
        LambdaQueryWrapper<ChatMessageDO> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(ChatMessageDO::getConversationId, conversationId);

        mapper.delete(lambdaQueryWrapper);
    }
}

