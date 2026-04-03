package com.blog.backend.controller;

import com.blog.backend.entity.Article;
import com.blog.backend.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin // 允许跨域
public class ArticleController {

    @Autowired
    private ArticleMapper articleMapper;

    // 1. 查：获取列表 (你已经完成的)
    @GetMapping("/article/list")
    public List<Article> getArticleList() {
        return articleMapper.selectList(null);
    }

    // 🔥 2. 增：新增文章 (进阶新增)
    // @RequestBody 表示接收前端传过来的 JSON 数据，并自动转成 Article 对象
    @PostMapping("/article/add")
    public String addArticle(@RequestBody Article article) {
        articleMapper.insert(article); // MyBatis-Plus 自带的插入方法
        return "保存成功！";
    }

    // 🔥 3. 删：删除文章 (进阶新增)
    // @PathVariable 表示从请求路径里提取文章 ID
    @DeleteMapping("/article/delete/{id}")
    public String deleteArticle(@PathVariable Integer id) {
        articleMapper.deleteById(id); // MyBatis-Plus 自带的根据ID删除方法
        return "删除成功！";
    }
}