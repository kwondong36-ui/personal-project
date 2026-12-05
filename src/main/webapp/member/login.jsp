<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">

<title>Kotoba Note | 로그인</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">

<script>
function goLogin(){

	if(member.t_id.value==""){
		alert("아이디를 입력하세요.");
		member.t_id.focus();
		return;
	}

	if(member.t_password.value==""){
		alert("비밀번호를 입력하세요.");
		member.t_password.focus();
		return;
	}

	member.submit();

}

	function moveNextOnEnter(event, nextName) {
		if (event.key == "Enter") {
			event.preventDefault();

			var form = document.forms["member"];
			var nextElement = form.elements[nextName];

			if (nextElement) {
				nextElement.focus();
			}
		}
	}

	function loginOnEnter(event) {
		if (event.key == "Enter") {
			event.preventDefault();
			goLogin();
		}
	}

</script>

</head>

<body>

<%@ include file="../common_header.jsp" %>

<section class="login-bg">

	<div class="login-card">

		<h1>🏮 로그인</h1>

		<p>Kotoba Note에 오신 것을 환영합니다!</p>

		<div class="line"></div>

		<form name="member" method="post" action="<%= request.getContextPath() %>/member">

			<input type="hidden" name="t_gubun" value="memberLogin">

			<input class="login-input"
			       type="text"
			       name="t_id"
			       placeholder="아이디를 입력하세요"
			       onkeydown="moveNextOnEnter(event, 't_password')">

			<input class="login-input"
			       type="password"
			       name="t_password"
			       placeholder="비밀번호를 입력하세요"
			       onkeydown="loginOnEnter(event)">

			<div class="login-option">

				<label>
					<input type="checkbox">
					로그인 상태 유지
				</label>

				<a href="<%= request.getContextPath() %>/member?t_gubun=findPassword">
				
					비밀번호 찾기 >
				</a>

			</div>

			<button class="main-btn"
			        type="button"
			        onclick="goLogin()">
				로그인 〉
			</button>

		</form>

		<div class="bottom-link">

			아직 회원이 아니신가요?

			<a href="<%= request.getContextPath() %>/member?t_gubun=join">
				회원가입 >
			</a>

		</div>

	</div>

</section>

</body>
</html>