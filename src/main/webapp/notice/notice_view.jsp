<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="ko">

<head>

<meta charset="UTF-8">

<title>Kotoba Note | 공지사항 상세</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">

<script>

function goDelete(){

    if(confirm("정말 삭제하시겠습니까?")){

        location.href = "${pageContext.request.contextPath}/Notice?t_gubun=delete&t_no=${dto.no}";

    }

}

</script>

</head>


<body>


<%@ include file="../common_header.jsp"%>


<!-- CONTENT -->

<section class="container">


<div class="board-view">


<h1>
📢 공지사항
</h1>



<div class="view-title">

    ${dto.title}

</div>



<div class="view-info">

    작성자 : ${dto.reg_id}

    <span>|</span>

    작성일 : ${dto.reg_date}

    <span>|</span>

    조회수 : ${dto.hit}

</div>




<div class="view-line"></div>




<!-- 줄바꿈 유지: 내용은 white-space 스타일로 처리 -->
<div class="view-content" style="white-space: pre-wrap;"><c:out value="${dto.content}"/></div>




<div class="view-btn">


<button type="button"
        onclick="location.href='${pageContext.request.contextPath}/Notice?t_gubun=list&t_clickPage=${empty param.t_clickPage ? 1 : param.t_clickPage}'">
    목록
</button>


<!-- 관리자만 수정/삭제 표시 -->
<c:if test="${sessionLevel == 'top'}">

<button type="button"
        onclick="location.href='${pageContext.request.contextPath}/Notice?t_gubun=updateForm&t_no=${dto.no}'">
    수정
</button>

<button type="button"
        onclick="goDelete()">
    삭제
</button>

</c:if>


</div>



</div>


</section>



<%@ include file="../common_footer.jsp"%>



</body>

</html>
