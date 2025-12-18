package com.exmple.test.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.exmple.test.dao.ArticleDao;
import com.exmple.test.dto.Article;


@Service
public class ArticleService {

    private ArticleDao articleDao;

    public ArticleService(ArticleDao articleDao) {
        this.articleDao = articleDao;
    }

    public void write(int usrId, String title, String content) {
        articleDao.write(usrId, title, content);
    }
    
    public Article getArticleById(int id) {
        return articleDao.getArticleById(id);
    }

    public List<Article> getArticles() {
        return articleDao.getArticles();
    }

}
