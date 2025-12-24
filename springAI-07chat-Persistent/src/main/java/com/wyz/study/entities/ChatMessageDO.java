package com.wyz.study.entities;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * @auther zzyy
 * @create 2025-07-09 17:34
 */
@TableName(value ="chat_message")
@Data
public class ChatMessageDO implements Serializable
{
    /**
     *
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     *
     */
    private String conversationId;

    /**
     *
     */
    private String role;

    /**
     *
     */
    private String context;

    /**
     *
     */
    private Date createdAt;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}