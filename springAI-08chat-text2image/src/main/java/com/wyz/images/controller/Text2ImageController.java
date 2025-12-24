package com.wyz.images.controller;

import com.alibaba.dashscope.aigc.imagesynthesis.ImageSynthesis;
import com.alibaba.dashscope.aigc.imagesynthesis.ImageSynthesisParam;
import com.alibaba.dashscope.aigc.imagesynthesis.ImageSynthesisResult;
import com.alibaba.dashscope.exception.NoApiKeyException;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author admin
 */
@RestController
public class Text2ImageController {

    // img model
    public static final String BAILIAN_IMAGE_MODEL = "wanx2.1-t2i-turbo";

    //测试地址：http://localhost:6008/blt2i/img?msg=%E5%B0%8F%E7%8C%AB
    @GetMapping("/blt2i/img")
    public String img(String msg) throws NoApiKeyException {
        // 图片生成器
        ImageSynthesis imageSynthesis = new ImageSynthesis();
        ImageSynthesisParam param = ImageSynthesisParam.builder()
                .apiKey(System.getenv("QianWen_Key"))
                .model(BAILIAN_IMAGE_MODEL)
                .prompt(msg)
                .n(1)
                .size("1024*1024")
                .build();
        ImageSynthesisResult imageSynthesisResult = imageSynthesis.call(param);
        String result = imageSynthesisResult.getOutput()
                .getResults()
                .get(0)
                .get("url");
        System.out.println("result = " + result);
        return result;


    }

}
