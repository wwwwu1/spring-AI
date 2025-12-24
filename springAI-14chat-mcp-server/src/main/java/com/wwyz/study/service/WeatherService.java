package com.wwyz.study.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author admin
 */
@Service
public class WeatherService {
    @Tool
    public String getWeatherByCity(String city) {
        Map<String, String> map = Map.of(
                "北京", "1111降雨频繁，其中今天和后天雨势较强O(∩_∩)O，zz昌平yy部分地区有暴雨并伴强对流天气，带伞",
                "上海", "22222多云,15℃~27℃,南风3级，zzyy当前温度27℃。",
                "深圳", "333333多云40天，阴16天，雨30天，zzyy晴3天"
        );
        return map.getOrDefault(city, "抱歉未找到匹配的公司");
    }
}
