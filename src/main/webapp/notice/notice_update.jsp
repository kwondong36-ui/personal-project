<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>

<html lang="ko">

<head>

<meta charset="UTF-8">

<title>Kotoba Note | 공지사항 수정</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

<script>

function goUpdate(){

    if(noticeForm.t_title.value.trim() == ""){

        alert("제목을 입력하세요.");

        noticeForm.t_title.focus();

        return;

    }


    if(noticeForm.t_content.value.trim() == ""){

        alert("내용을 입력하세요.");

        noticeForm.t_content.focus();

        return;

    }


    noticeForm.submit();

}

</script>

</head>


<body>


<%@ include file="../common_header.jsp"%>


<!-- CONTENT -->


<section class="login-bg">


<div class="write-card">


<h1>
📢 공지사항 수정
</h1>


<p>
공지사항을 수정해주세요.
</p>


<div class="line"></div>




<form name="noticeForm" action="${pageContext.request.contextPath}/Notice" method="post">


<input type="hidden" name="t_gubun" value="update">

<input type="hidden" name="t_no" value="${dto.no}">



<table class="write-table">


<tr>


<th>
제목
</th>


<td>


<input class="write-input"
       type="text"
       name="t_title"
       value="<c:out value='${dto.title}'/>"
       placeholder="제목을 입력하세요">


</td>


</tr>





<tr>


<th>
내용
</th>


<td>


<textarea class="write-textarea"
          name="t_content"
          placeholder="내용을 입력하세요"><c:out value="${dto.content}"/></textarea>


</td>


</tr>



</table>





<div class="board-btn-area">


<button class="main-btn" type="button" onclick="goUpdate()">

수정

</button>



<button class="sub-btn" type="button"
        onclick="location.href='${pageContext.request.contextPath}/Notice?t_gubun=view&t_no=${dto.no}'">

취소

</button>



</div>



</form>



</div>


</section>


<%@ include file="../common_footer.jsp"%>


</body>

</html>