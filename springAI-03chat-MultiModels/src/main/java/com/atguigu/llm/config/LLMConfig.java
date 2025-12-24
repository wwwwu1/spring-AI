package com.atguigu.llm.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author admin
 */
@Configuration
public class LLMConfig {
    @Value("${spring.ai.openai.api-key}")
    private String apiKey;

    @Value("${spring.ai.openai.base-url}")
    private String baseUrl;
    // 模型名称常量定义
    private final String DEEPSEEK_MODEL = "deepseek-v3";
    private final String QWEN_MODEL = "qwen-plus";

    @Bean(name = "deepseek")
    public OpenAiChatModel deepseek() {
        return OpenAiChatModel.builder().openAiApi(
                        OpenAiApi.builder()
                                .apiKey(apiKey)
                                .baseUrl(baseUrl)
                                .build()
                )
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .model(DEEPSEEK_MODEL)
                                .build()
                ).build();
    }

    @Bean(name = "qwen")
    public OpenAiChatModel qwen() {
        return OpenAiChatModel.builder().openAiApi(
                        OpenAiApi.builder()
                                .apiKey(apiKey)
                                .baseUrl(baseUrl)
                                .build()
                )
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .model(QWEN_MODEL)
                                .build()
                ).build();
    }


}
