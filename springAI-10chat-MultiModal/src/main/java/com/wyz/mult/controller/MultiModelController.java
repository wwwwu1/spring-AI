package com.wyz.mult.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

/**
 * @auther
 * @create 2025-07-05 10:44
 */
@RestController
public class MultiModelController
{
    @Resource
    private OllamaChatModel chatModel;

    /**
     * http://localhost:6010/multimodel/chat
     * @param msg
     * @return
     */
    @GetMapping("/multimodel/chat")
    public String chat(@RequestParam(name = "msg",defaultValue = "介绍下图片水果并中文回复") String msg)
    {
        //1 文件资源（图片）
        ClassPathResource imgResource = new ClassPathResource("fruit.jpg");
        //2 构建多模态的用户消息
        UserMessage userMessage = UserMessage.builder()
                .text(msg)
                .media(new Media(MimeTypeUtils.IMAGE_JPEG, imgResource))
                .build();

        //3 构建多模态的提示词
        Prompt prompt = new Prompt(userMessage,OllamaOptions.builder().model(OllamaModel.LLAVA).build());
        //4 调用大模型
        ChatResponse response = chatModel.call(prompt);
        String result = response.getResult().getOutput().getText();
        //5 后台打印输出
        System.out.println(result);
        //6 返回前台
        return result;
    }

    // http://localhost:6010/multimodel/chat2
    @GetMapping("/multimodel/chat2")
    public Map<String,String> chat2(@RequestParam(name = "msg",defaultValue = "介绍下图片水果并中文回复") String msg)
    {
        //1 文件资源（图片）
        ClassPathResource imgResource = new ClassPathResource("fruit.jpg");
        //2 构建多模态的用户消息
        UserMessage userMessage = UserMessage.builder()
                .text(msg)
                .media(new Media(MimeTypeUtils.IMAGE_JPEG, imgResource))
                .build();

        //3 构建多模态的提示词
        Prompt prompt = new Prompt(userMessage,OllamaOptions.builder().model(OllamaModel.LLAVA).build());
        //4 调用大模型
        ChatResponse response = chatModel.call(prompt);
        String result = response.getResult().getOutput().getText();
        //5 后台打印输出
        System.out.println(result);
        //6 返回前台
        return Map.of("result",result);
    }

    @GetMapping("/multimodel/chat3")
    public String chat3(@RequestParam(name = "msg") String msg, @RequestParam(name = "file") MultipartFile file)
            throws IOException
    {
        // 将 MultipartFile -> Resource
        InputStreamResource imgResource = new InputStreamResource(file.getInputStream());
        // 构建多模态的用户消息
        UserMessage userMessage = UserMessage.builder()
                .text(msg)
                .media(new Media(MimeTypeUtils.IMAGE_JPEG, imgResource))
                .build();

        //3 构建多模态的提示词
        Prompt prompt = new Prompt(userMessage,OllamaOptions.builder().model(OllamaModel.LLAVA).build());
        //4 调用大模型
        ChatResponse response = chatModel.call(prompt);
        String result = response.getResult().getOutput().getText();
        //5 后台打印输出
        System.out.println(result);
        //6 返回前台
        return result;
    }
}
