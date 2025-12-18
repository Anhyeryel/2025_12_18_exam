<%@include file="/view/common/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<div>
	<div> 글쓰기
		<form action="/view/article/doWrite" method="post">
		<table style="border: solid;">
			<tr>
				<th>제목</th>
				<td><input type="text" name="title"placeholder="입력해 주세요"/></td>
			</tr>
			<tr>
				<th>내용</th>
				<td> <textarea name="content" placeholder="입력해 주세요"></textarea> </td>
			</tr>
		</table>
		<button>작성</button>
		</form>
		<button type="button" onclick="history.back()" >뒤로가기</button>
	</div>
</div>

<%@include file="/view/common/footer.jsp" %>