package com.exmple.test.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.exmple.test.dto.Article;
import com.exmple.test.service.ArticleService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ArticleController {

	private ArticleService articleService;

	public ArticleController(ArticleService articleService) {
		this.articleService = articleService;

	}

	@GetMapping("/view/article/list")
	public String showList(Model model) {

		List<Article> articles = articleService.getArticles();
		model.addAttribute("articles", articles);
		return "article/list";
	}

	@GetMapping("/view/article/write")
	public String write(Model model) {
		return "/article/write";
	}

	@PostMapping("/view/article/doWrite")
	@ResponseBody
	public String doWrite(String title, String content, HttpSession session) {
		if (title == null || title.trim().isEmpty()) {
			return "<script>alert('제목을 입력해 주세요.');history.back();</script>";
		}
		if (content == null || content.trim().isEmpty()) {
			return "<script>alert('내용을 입력해 주세요.');history.back();</script>";
		}
		Integer usrId = (Integer) session.getAttribute("loginedMemberId");
		articleService.write(usrId, title, content);
		return "<script>alert('게시글 작성 완료');location.href='/view/article/list';</script>";
	}

	@GetMapping("/view/article/detail")
	public String detail(int id, Model model) {
		Article article = this.articleService.getArticleById(id);
		model.addAttribute("article", article);
		return "article/detail";
	}

}
