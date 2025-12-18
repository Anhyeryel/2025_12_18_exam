<%@include file="/view/common/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<div class="login-menu">
	<form action="/view/member/doLogin" method="post">
	<table class= login-table style= "border:solid; padding: 20px; margin: 20px;">
		<tr>
			<th>아이디</th>
			<td><input type="text" name="loginId" placeholder="아이디 입력"/></td>
		</tr>
		<tr>
			<th>비밀번호</th>
			<td><input type="password" name="loginPw" placeholder="비밀번호 입력"/></td>
		</tr>
	</table>
	<button style= "margin: 0 200px;">로그인</button>
	</form>
	<button>
		<a href="/view/member/join">회원가입</a>
	</button>
	<button>
		<a href="/view/home/main">뒤로가기</a>
	</button>
</div>

<%@include file="/view/common/footer.jsp" %>