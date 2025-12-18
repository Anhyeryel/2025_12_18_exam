package com.exmple.test.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.exmple.test.dto.Member;

@Mapper
public interface MemberDao {

	@Insert("""
			INSERT INTO `member`
				SET loginId = ${loginId}
				,loginPw = ${loginPw}
				,`name` =  ${name}
			""")
	void join(String loginId, String loginPw, String name);

	@Select("""
			SELECT loginId, loginPw
			 	FROM `member`
			 	WHERE loginId= ${loginId}
			""")
	void login(String loginId, String loginPw);

	@Select("""
			SELECT *
				FROM `member`
				WHERE loginId = #{loginId}
				""")
	Member chkLoginId(String loginId);

	@Select("""
			SELECT *
			FROM `member`
			WHERE id = #{id}
			""")
	Member getMemberById(int id);

	@Update("""
			UPDATE `member`
			SET loginPw = #{loginPw},
			    name = #{name}
			WHERE id = #{id}
			""")
	void modify(int id, String loginPw, String name);
}
