package com.blog.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blog.backend.entity.Article;
import com.blog.backend.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin // 允许跨域
public class ArticleController {

    @Autowired
    private ArticleMapper articleMapper;

    // 🔥 1. 获取列表（支持分页和带关键词搜索）
    @GetMapping("/article/list")
    public Page<Article> getArticleList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "5") Integer pageSize,
            @RequestParam(defaultValue = "") String keyword
    ) {
        Page<Article> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Article> wrapper = new QueryWrapper<>();
        if (!keyword.isEmpty()) {
            wrapper.like("title", keyword);
        }
        wrapper.orderByDesc("id");
        return articleMapper.selectPage(page, wrapper);
    }

    // 🔥 2. 新增文章（你刚才很可能不小心把这段删了！）
    @PostMapping("/article/add")
    public String addArticle(@RequestBody Article article) {
        articleMapper.insert(article);
        return "发布成功";
    }

    // 🔥 3. 删除文章（还有这段也要保留哦！）
    @DeleteMapping("/article/delete/{id}")
    public String deleteArticle(@PathVariable Integer id) {
        articleMapper.deleteById(id);
        return "删除成功";
    }
}