package com.blog.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data // Lombok 注解，自动生成 get/set 方法
public class Article {
    @TableId(type = IdType.AUTO) // 告诉框架 id 是自增主键
    private Integer id;
    private String title;
    private String content;
    private String author;
}