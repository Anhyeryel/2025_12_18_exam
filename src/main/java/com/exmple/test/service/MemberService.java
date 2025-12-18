package com.exmple.test.service;

import org.springframework.stereotype.Service;

import com.exmple.test.dao.MemberDao;
import com.exmple.test.dto.Member;

@Service
public class MemberService {

	private MemberDao memberDao;
	
	public MemberService(MemberDao memberDao) {
		this.memberDao=memberDao;
	}
	
	public void Join(String loginId, String loginPw, String name) {
		memberDao.join(loginId, loginPw, name);
	}
	
	public Member chkLoginId(String loginId) {
		return memberDao.chkLoginId(loginId);
	}
	public Member getMemberById(int id) {
	    return memberDao.getMemberById(id);
	}

	public void modify(int id, String loginPw, String name) {
	    memberDao.modify(id, loginPw, name);
	}
}
