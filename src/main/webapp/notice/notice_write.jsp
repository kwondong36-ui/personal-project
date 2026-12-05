<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>

<html lang="ko">

<head>

<meta charset="UTF-8">

<title>Kotoba Note | 공지사항 작성</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

</head>


<body>


<!-- HEADER -->

<header class="header">


<div class="logo">


<a href="${pageContext.request.contextPath}/index.jsp">

<img src="${pageContext.request.contextPath}/image/logo.png" 
     alt="Kotoba Note">


</a>


<div class="logo-text">

Kotoba Note

<small>일본어와 함께하는 오늘</small>

</div>


</div>



<nav class="menu">


<a href="${pageContext.request.contextPath}/index.jsp">
🏠 홈
</a>


<a href="${pageContext.request.contextPath}/word/word_list.jsp">
📖 단어
</a>


<a href="${pageContext.request.contextPath}/kanji/kanji_list.jsp">
⛩️ 한자
</a>


<a href="${pageContext.request.contextPath}/community/community_list.jsp">
💬 커뮤니티
</a>


<a href="${pageContext.request.contextPath}/Notice?t_gubun=list">
📢 공지사항
</a>


</nav>




<div class="header-right">


<div class="search">

<input type="text" placeholder="단어를 검색해보세요!">

<button>
🔍
</button>


</div>


<a href="${pageContext.request.contextPath}/member/login.jsp">
로그인
</a>


<a href="${pageContext.request.contextPath}/member/join.jsp" 
   class="join-btn">
회원가입
</a>


</div>


</header>






<!-- CONTENT -->


<section class="login-bg">


<div class="write-card">


<h1>
📢 공지사항 작성
</h1>


<p>
공지사항을 작성해주세요.
</p>


<div class="line"></div>




<form action="${pageContext.request.contextPath}/Notice" method="post">


<input type="hidden" name="t_gubun" value="save">



<table class="write-table">


<tr>


<th>
제목
</th>


<td>


<input class="write-input"
       type="text"
       name="t_title"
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
          placeholder="내용을 입력하세요"></textarea>


</td>


</tr>



</table>





<div class="board-btn-area">


<button class="main-btn" type="submit">

등록

</button>



<button class="sub-btn" type="button"
        onclick="location.href='${pageContext.request.contextPath}/Notice?t_gubun=list'">

목록

</button>



</div>



</form>



</div>


</section>



</body>

</html>