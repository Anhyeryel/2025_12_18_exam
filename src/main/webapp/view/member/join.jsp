<%@include file="/view/common/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <div class="join-menu">
    	<div>
    		<form action="/view/member/doJoin" method="post">
    		<table class= "join-table" style="border: solid;">
    			<tr>
    				<th>아이디</th>
    				<td><input type="text" name="loginId" placeholder="아이디를 입력해주세요."/></td>
    			</tr>
    			<tr>
    				<th>비밀번호</th>
    				<td><input type="password" name="loginPw" placeholder="비밀번호를 입력해주세요."/></td>
    			</tr>
    			<tr>
    				<th>비밀번호 확인</th>
    				<td><input type="password" name="loginPwChk"placeholder="비밀번호 재확인" /></td>
    			</tr>
    			<tr>
    				<th>이름</th>
    				<td><input type="text" name="name"placeholder="이름을 입력해주세요." /></td>
    			</tr>
    		</table>
    		<button style="margin: 10px 0 ;" >회원가입</button>
    		</form>
    		<button type="button" onclick="history.back()" >뒤로가기</button>
    	</div>
    </div>

<%@include file="/view/common/footer.jsp" %>