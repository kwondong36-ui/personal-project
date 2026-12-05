<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>Kotoba Note | 공지사항</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>

<body>

<%@ include file="../common_header.jsp"%>

<section class="container">
<div class="board-box">

    <h1>📢 공지사항</h1>

    <!-- 검색 영역 -->
    <div class="board-search">

        <form action="${pageContext.request.contextPath}/Notice" method="get" style="display:inline;">
            <input type="hidden" name="t_gubun" value="list">
            <input type="text" name="t_searchText" value="${t_searchText}" placeholder="제목을 입력하세요">
            <button type="submit">검색</button>
        </form>

        <!-- 관리자만 글쓰기 표시 -->
        <c:if test="${sessionLevel == 'top'}">
            <button type="button"
                onclick="location.href='${pageContext.request.contextPath}/Notice?t_gubun=writeForm'">
                글쓰기
            </button>
        </c:if>

    </div>

    <!-- 목록 -->
    <table class="board-table">
        <tr>
            <th>번호</th>
            <th>제목</th>
            <th>작성자</th>
            <th>날짜</th>
            <th>조회</th>
        </tr>

        <c:choose>
            <c:when test="${empty t_arr}">
                <tr>
                    <td colspan="5">검색 결과가 없습니다.</td>
                </tr>
            </c:when>
            <c:otherwise>
                <c:forEach var="dto" items="${t_arr}">
                    <tr>
                        <td>${dto.no}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/Notice?t_gubun=view&t_no=${dto.no}&t_clickPage=${t_clickPage}&t_searchText=${t_searchText}">
                                <c:out value="${dto.title}"/>
                            </a>
                        </td>
                        <td>${dto.reg_name}</td>
                        <td>${dto.reg_date}</td>
                        <td>${dto.hit}</td>
                    </tr>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </table>

    <!-- 페이징 (검색어 유지) -->
    <div class="paging">

        <c:if test="${t_startPage > 1}">
            <a href="${pageContext.request.contextPath}/Notice?t_gubun=list&t_clickPage=${t_startPage - 1}&t_searchText=${t_searchText}">◀</a>
        </c:if>

        <c:forEach var="p" begin="${t_startPage}" end="${t_endPage}">
            <c:choose>
                <c:when test="${p == t_clickPage}">
                    <b>${p}</b>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/Notice?t_gubun=list&t_clickPage=${p}&t_searchText=${t_searchText}">${p}</a>
                </c:otherwise>
            </c:choose>
        </c:forEach>

        <c:if test="${t_endPage < t_totalPage}">
            <a href="${pageContext.request.contextPath}/Notice?t_gubun=list&t_clickPage=${t_endPage + 1}&t_searchText=${t_searchText}">▶</a>
        </c:if>

    </div>

</div>
</section>

<%@ include file="../common_footer.jsp"%>

</body>
</html>