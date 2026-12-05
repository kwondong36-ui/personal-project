<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">

<head>

<meta charset="UTF-8">

<title>Kotoba Note | 커뮤니티</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

</head>


<body>


<!-- HEADER -->

<%@ include file="../common_header.jsp" %>


<!-- 페이지 이동 링크용 기본 주소 (카테고리, 검색어 유지) -->
<c:url var="baseUrl" value="/community">
	<c:param name="t_gubun" value="list" />
	<c:param name="t_category" value="${param.t_category}" />
	<c:param name="t_word" value="${param.t_word}" />
</c:url>


<!-- CONTENT -->

<section class="container">


<div class="board-box">


<h1>
💬 커뮤니티
</h1>


<!-- 카테고리 (누르면 해당 카테고리 목록, 검색어는 초기화) -->
<form method="get" action="${pageContext.request.contextPath}/community">

	<input type="hidden" name="t_gubun" value="list">

	<div class="category">

		<button type="submit" name="t_category" value="전체"
			class="${empty param.t_category or param.t_category == '전체' ? 'current' : ''}">
			전체
		</button>

		<button type="submit" name="t_category" value="질문"
			class="${param.t_category == '질문' ? 'current' : ''}">
			질문
		</button>

		<button type="submit" name="t_category" value="공부후기"
			class="${param.t_category == '공부후기' ? 'current' : ''}">
			공부후기
		</button>

		<button type="submit" name="t_category" value="자유"
			class="${param.t_category == '자유' ? 'current' : ''}">
			자유
		</button>

	</div>

</form>


<!-- 제목 검색 (선택한 카테고리 유지) -->
<form method="get" action="${pageContext.request.contextPath}/community">

	<input type="hidden" name="t_gubun" value="list">
	<input type="hidden" name="t_category" value="<c:out value='${param.t_category}'/>">

	<div class="board-search">

		<input
		 type="text"
		 name="t_word"
		 value="<c:out value='${param.t_word}'/>"
		 placeholder="제목을 입력하세요">

		<button type="submit">
			검색
		</button>

	</div>

</form>


<table class="board-table">


<tr>

<th>
번호
</th>

<th>
제목
</th>

<th>
작성자
</th>

<th>
날짜
</th>

<th>
조회
</th>

</tr>


<c:forEach var="n" items="${t_arr}">

<tr>

<td>
${n.num}
</td>

<td class="board-title">
<a href="${pageContext.request.contextPath}/community?t_gubun=view&t_no=${n.num}">
	<c:out value="${n.title}"/>
</a>
</td>

<td>
<c:out value="${n.reg_name}"/>
</td>

<td>
${n.reg_date}
</td>

<td>
${n.hit}
</td>

</tr>

</c:forEach>


<c:if test="${empty t_arr}">

<tr>

<td colspan="5" class="board-empty">
등록된 게시글이 없습니다.
</td>

</tr>

</c:if>


</table>


<!-- 글쓰기 버튼 (로그인한 경우에만 표시) -->
<c:if test="${not empty sessionName}">

	<div class="board-write">

		<a href="${pageContext.request.contextPath}/community?t_gubun=write"
		   class="write-btn">
			✏️ 글쓰기
		</a>

	</div>

</c:if>


<!-- 페이징 -->
<div class="paging">

	<!-- 이전 페이지 묶음 -->
	<c:if test="${t_startPage > 1}">
		<a href="${baseUrl}&t_clickPage=${t_startPage - 1}">◀</a>
	</c:if>

	<c:forEach var="i" begin="${t_startPage}" end="${t_endPage}">
		<a href="${baseUrl}&t_clickPage=${i}"
		   class="${i == t_clickPage ? 'active' : ''}">${i}</a>
	</c:forEach>

	<!-- 다음 페이지 묶음 -->
	<c:if test="${t_endPage < t_totalPage}">
		<a href="${baseUrl}&t_clickPage=${t_endPage + 1}">▶</a>
	</c:if>

</div>


</div>

</section>


<!-- FOOTER -->

<%@ include file="../common_footer.jsp" %>

</body>

</html>
