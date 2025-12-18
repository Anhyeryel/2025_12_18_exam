<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.7.1/jquery.min.js" integrity="sha512-v2CJ7UaYy4JwqLDIrZUI/4hqeoQieOmAZNXBeQyjo21dadnwR+8ZaIJVT8EE2iyI61OV8e6M8PP2/4hpQINQ/g==" crossorigin="anonymous" referrerpolicy="no-referrer"></script>
<link rel="stylesheet" href="/resource/css/common.css"/>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div class= "top-bar" style="display: flex; border: solid; padding: 20px; justify-content: right;">
		<div class = "top-menu">
			<button>
				<a href="/view/article/list">게시판</a>
			</button>
        	<c:if test="${empty loginedMember}">
			<button>
				<a href="/view/member/login">로그인</a>
			</button>
        	</c:if>
			<c:if test="${not empty loginedMember}">
			<button>
				<a href="/view/member/logout">로그아웃</a>			
			</button>
			<button>
				<a href="/view/member/profile">회원정보</a>			
			</button>
			</c:if>
		</div>
	</div>