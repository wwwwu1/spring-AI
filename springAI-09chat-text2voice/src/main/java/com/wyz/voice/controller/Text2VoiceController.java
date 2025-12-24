package com.wyz.voice.controller;

import com.alibaba.dashscope.audio.ttsv2.SpeechSynthesisParam;
import com.alibaba.dashscope.audio.ttsv2.SpeechSynthesizer;
import com.alibaba.dashscope.exception.NoApiKeyException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.UUID;

/**
 * @auther admin
 * @create
 * 知识出处，
 * https://help.aliyun.com/zh/model-studio/cosyvoice-java-sdk#95303fd00f0ge
 */
@RestController
@Slf4j
public class Text2VoiceController
{
    // voice model
    public static final String BAILIAN_VOICE_MODEL = "cosyvoice-v2";
    // cosyvoice-v2音色列表
    // 音色列表配置
    public static final String BAILIAN_VOICE_TIMBER = "longyingcui";//龙应催


    /**
     * http://localhost:6009/blt2v/voice
     * @param msg
     * @return
     * @throws NoApiKeyException
     */
    @GetMapping("/blt2v/voice")
    public String voice(@RequestParam(name = "msg",defaultValue = "温馨提醒，支付宝到账100元请注意查收") String msg) throws NoApiKeyException
    {
        // 语音参数设置
        SpeechSynthesisParam param = SpeechSynthesisParam.builder()
                .apiKey(System.getenv("QianWen_Key"))
                .model(BAILIAN_VOICE_MODEL)
                .voice(BAILIAN_VOICE_TIMBER)
                .build();
        // 语音生成对象
        SpeechSynthesizer speechSynthesizer = new SpeechSynthesizer(param, null);
        // 字节流语音
        ByteBuffer byteBuffer = speechSynthesizer.call(msg);
        String filePath = "d:\\" + UUID.randomUUID() + ".mp3";

        try (FileOutputStream stream = new FileOutputStream(new File(filePath)))
        {
            stream.write(byteBuffer.array());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return filePath;
    }
}
