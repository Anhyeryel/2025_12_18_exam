<%@include file="/view/common/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<div class= "list-menu">
	<div>
		<table class= "list-table">
			<tr>
				<th style="margin: 0 20px;">번호</th>
				<th style="margin: 0 20px;">제목</th>
				<th style="margin: 0 20px;">작성자</th>
				<th style="margin: 0 20px;">작성일</th>
			</tr>
			<c:forEach var="article" items="${articles}">
			<tr>
				<td style="margin: 0 20px;">${article.id }</td>
				<td style="margin: 0 20px;"><a href="/view/article/detail?id=${article.id}">${article.title}</a></td>
				<td style="margin: 0 20px;">${article.usrId}</td>
				<td style="margin: 0 20px;" >${article.regDate }</td>
			</tr>
			</c:forEach>
		</table>
		<c:if test="${not empty loginedMember}">
		<button>
	    	<a href="/view/article/write">글쓰기</a>
	    </button>
		</c:if>
		<button type="button" onclick="history.back()">
			 뒤로가기
		</button>
	</div>
</div>


<%@include file="/view/common/footer.jsp" %>