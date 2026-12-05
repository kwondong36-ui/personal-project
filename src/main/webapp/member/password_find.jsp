<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">

<head>

<meta charset="UTF-8">

<title>Kotoba Note | 비밀번호 찾기</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">

</head>

<script>

function goFind(){

    if(member.t_id.value==""){
        alert("아이디를 입력하세요.");
        member.t_id.focus();
        return;
    }

    if(member.t_name.value==""){
        alert("이름을 입력하세요.");
        member.t_name.focus();
        return;
    }

    if(member.t_email.value==""){
        alert("이메일을 입력하세요.");
        member.t_email.focus();
        return;
    }

    member.submit();

}

</script>

<body>

<%@ include file="../common_header.jsp" %>

<section class="password-find-bg">

    <div class="password-find-card">

        <h1>🔑 비밀번호 찾기</h1>

        <p>가입할 때 입력한 정보를 입력하세요.</p>

        <div class="password-find-line"></div>

        <form class="password-find-form" name="member" method="post" action="<%= request.getContextPath() %>/member">

            <input type="hidden" name="t_gubun" value="findPassword">

            <div class="password-find-field">
                <label for="findId">아이디</label>
                <input id="findId"
                       type="text"
                       name="t_id"
                       placeholder="아이디를 입력하세요">
            </div>

            <div class="password-find-field">
                <label for="findName">이름</label>
                <input id="findName"
                       type="text"
                       name="t_name"
                       placeholder="이름을 입력하세요">
            </div>

            <div class="password-find-field">
                <label for="findEmail">이메일</label>
                <input id="findEmail"
                       type="email"
                       name="t_email"
                       placeholder="이메일을 입력하세요">
            </div>

            <button type="button" onclick="goFind()">
                확인하기
            </button>

        </form>

        <div class="password-find-bottom">

            <a href="<%= request.getContextPath() %>/member?t_gubun=login">로그인으로 돌아가기 &gt;</a>

        </div>

    </div>

</section>

</body>

</html>