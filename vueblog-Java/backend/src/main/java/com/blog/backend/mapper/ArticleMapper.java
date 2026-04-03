package com.blog.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.blog.backend.entity.Article;
import org.apache.ibatis.annotations.Mapper; // 👈 这一行就是解决报红的关键

@Mapper
public interface ArticleMapper extends BaseMapper<Article> {
}