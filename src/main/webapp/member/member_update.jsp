<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">

<head>

<meta charset="UTF-8">

<title>Kotoba Note | 회원정보 수정</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">

<script>

function goUpdate(){

	var form = document.forms["member"];
	var pw = form.elements["t_password"];

	// 비밀번호 미입력 시 알림창 띄우고 중단
	if (pw.value.trim() == "") {
		alert("비밀번호를 입력해 주세요.");
		pw.focus();
		return;
	}

	form.method = "post";
	form.action = "member";
	form.submit();

}

</script>

</head>


<body>

<%@ include file="../common_header.jsp" %>

<form name="member" class="mypage-form">

<input type="hidden" name="t_gubun" value="memberUpdate">
<input type="hidden" name="t_id" value="${dto.id}">

<section class="mypage-bg">

<div class="mypage-card">

<h1>👤 회원정보 수정</h1>

<p>회원 정보를 수정할 수 있습니다.</p>

<hr>

<table class="mypage-table">

<tr>
	<th>아이디</th>
	<td>${dto.id}</td>
</tr>

<tr>
	<th>비밀번호</th>
	<td>
		<input type="password" name="t_password" autocomplete="new-password">
	</td>
</tr>

<tr>
	<th>이름</th>
	<td>
		<input type="text" name="t_name" value="${dto.name}">
	</td>
</tr>

<tr>
	<th>이메일</th>
	<td>
		<input type="text" name="t_email" value="${dto.email}">
	</td>
</tr>

<tr>
	<th>이용 목적</th>
	<td>
		<select name="t_purpose" class="mypage-select">
			<option value="" ${dto.purpose == null || dto.purpose == '' ? 'selected' : ''}>이용 목적을 선택하세요</option>
			<option value="JLPT 준비" ${dto.purpose == 'JLPT 준비' ? 'selected' : ''}>JLPT 준비</option>
			<option value="회화 연습" ${dto.purpose == '회화 연습' ? 'selected' : ''}>회화 연습</option>
			<option value="여행 일본어" ${dto.purpose == '여행 일본어' ? 'selected' : ''}>여행 일본어</option>
			<option value="일상 회화" ${dto.purpose == '일상 회화' ? 'selected' : ''}>일상 회화</option>
		</select>
	</td>
</tr>

<tr>
	<th>가입일</th>
	<td>${dto.reg_date}</td>
</tr>

</table>

<div class="mypage-btn">

	<button type="button" class="update-btn" onclick="goUpdate()">
		수정 완료
	</button>

	<button type="button" class="delete-btn" onclick="history.back()">
		취소
	</button>

</div>

</div>

</section>

</form>

<%@ include file="../common_footer.jsp" %>

</body>

</html>
