package com.exmple.test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.exmple.test.dto.Member;
import com.exmple.test.service.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
public class MemberController {

	private MemberService memberservice;

	public MemberController(MemberService memberservie) {
		this.memberservice = memberservie;
	}

	@GetMapping("/view/member/join")
	public String join() {
		return "member/join";
	}

	@PostMapping("/view/member/doJoin")
	@ResponseBody
	public String doJoin(String loginId, String loginPw, String loginPwChk, String name) {
		if (loginId == null || loginId.trim().isEmpty()) {
			return "<script>alert('아이디를 입력해 주세요.');history.back();</script>";
		}
		if (memberservice.chkLoginId(loginId) != null) {
			return "<script>alert('사용할수 없는 아이디입니다.');history.back();</script>";
		}
		if (loginPw == null || loginPw.trim().isEmpty()) {
			return "<script>alert('비밀번호를 입력해 주세요.');history.back();</script>";
		}
		if (!loginPw.equals(loginPwChk)) {
			return "<script>alert('비밀번호가 일치하지 않습니다.');history.back();</script>";
		}
		if (name == null || name.trim().isEmpty()) {
			return "<script>alert('이름을 입력해 주세요.');history.back();</script>";
		}
		memberservice.Join(loginId, loginPwChk, name);
		return "<script>alert('회원가입 되었습니다.');location.href='/view/home/main';</script>";
	}

	@GetMapping("/view/member/login")
	public String login() {

		return "member/login";
	}

	@PostMapping("/view/member/doLogin")
	@ResponseBody
	public String doLogin(String loginId, String loginPw, HttpSession session) {
		if (loginId == null || loginId.trim().isEmpty()) {
			return "<script>alert('아이디를 입력해 주세요.');history.back();</script>";
		}
		if (loginPw == null || loginPw.trim().isEmpty()) {
			return "<script>alert('비밀번호를 입력해 주세요.');history.back();</script>";
		}
		Member member = this.memberservice.chkLoginId(loginId);

		if (member == null || !loginPw.equals(member.getLoginId())) {
			return "<script>alert('아이디 또는 비밀번호가 일치하지 않습니다.');history.back();</script>";
		}

		session.setAttribute("loginedMember", member);
		session.setAttribute("loginedMemberId", member.getId());

		return "<script>alert('로그인 되었습니다.');location.href='/view/home/main';</script>";
	}

	@GetMapping("/view/member/logout")
	@ResponseBody
	public String logout(HttpSession session) {
		session.invalidate();
		return "<script>alert('로그아웃 되었습니다.');location.href='/view/home/main';</script>";
	}

	@GetMapping("/view/member/profile")
	public String modify(HttpSession session, Model model) {
		Integer memberId = (Integer) session.getAttribute("loginedMemberId");
		if (memberId == null) {
			return "redirect:/view/member/login";
		}
		Member member = memberservice.getMemberById(memberId);
		model.addAttribute("member", member);
		return "member/profile";
	}

	@PostMapping("/view/member/doModify")
	@ResponseBody
	public String doModify(String loginPw, String name, HttpSession session) {
		Integer memberId = (Integer) session.getAttribute("loginedMemberId");
		if (memberId == null) {
			return "<script>alert('로그인이 필요합니다.');location.href='/view/member/login';</script>";
		}
		memberservice.modify(memberId, loginPw, name);
		return "<script>alert('수정되었습니다.');location.href='/view/home/main';</script>";
	}

}
