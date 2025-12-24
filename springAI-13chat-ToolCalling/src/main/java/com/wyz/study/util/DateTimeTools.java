package com.wyz.study.util;

import org.springframework.ai.tool.annotation.Tool;

import java.time.LocalDateTime;

/**
 * @author admin
 */

public class DateTimeTools {
    /**
     * 1.定义 function call（tool call）
     * 2. returnDirect
     * true = tool直接返回不走大模型，直接给客户
     * false = 拿到tool返回的结果，给大模型，最后由大模型回复
     */
    //容器捞鱼的思想，带标记的tool会被执行，不带的则不会执行操作
    //returnDirect的方法，规定需不需要直接先返回给用户，为flase则为默认不是先返回用户，而是先交给大模型进行润色整理在返回给用户读取
    @Tool(description = "获取当前时间", returnDirect = false)
    public String getCurrentTime() {
        return LocalDateTime.now().toString();
    }
}
