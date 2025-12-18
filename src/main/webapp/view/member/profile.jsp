
<%@include file="/view/common/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
<div>
	<div>
		<form action="/view/member/doModify" method="post">
		<table>
			<tr>
				<th>아이디</th>
				<td> ${member.loginId }</td>
			</tr>
			<tr>
			    <th>비밀번호 수정</th>
			    <td><input type="password" name="loginPw" placeholder="새 비밀번호"  /></td>
			</tr>
			<tr>
				<th>닉네임</th>			    
				<td> <input type="text" name="name" value="${member.name}"  /></td>
			</tr>
		</table>
		<button>수정</button>
		</form>
		<button>
			<a href="/view/home/main">뒤로가기</a>
		</button>
	</div>
</div>

<%@include file="/view/common/footer.jsp" %>

