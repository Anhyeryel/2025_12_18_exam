package com.exmple.test.dao;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.exmple.test.dto.Article;

@Mapper
public interface ArticleDao {

	@Insert("""
			    INSERT INTO article
			        SET usrId = #{usrId},
			            title = #{title},
			            content = #{content},
			            regDate = NOW()
			""")
	void write(int usrId, String title, String content);

	@Select("""
			    SELECT *
			        FROM article
			        WHERE id = #{id}
			""")
	Article getArticleById(int id);

	@Select("""
			    SELECT *
			        FROM article
			        ORDER BY id DESC
			""")
	List<Article> getArticles();

	@Select("""
			    SELECT usrId
			        FROM article
			        WHERE id = #{id}
			""")
	Integer getUsrIdById(int id);
}