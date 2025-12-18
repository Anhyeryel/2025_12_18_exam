<%@include file="/view/common/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<div>
	<div>
		<table>
			<tr>
				<th>번호</th>			
				<td>${article.id }</td>
			</tr>
			<tr>
				<th>제목</th>			
				<td>${article.title }</td>
			</tr>
			<tr>
				<th>작성자</th>			
				<td>${article.usrId }</td>
			</tr>
			<tr>
				<th>작성일</th>			
				<td>${article.regDate }</td>
			</tr>
			<tr>
				<th>내용</th>			
				<td>${article.content }</td>
			</tr>
		</table>
		<button type="button" onclick="history.back()" >뒤로가기</button>
	</div>
</div>

<%@include file="/view/common/footer.jsp" %>