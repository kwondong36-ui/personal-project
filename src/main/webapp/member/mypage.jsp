<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">

<head>
<meta charset="UTF-8">
<title>Kotoba Note | 마이페이지</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">

<script>
function goUpdate(){
	member.method = "post";
	member.action = "member";
	member.submit();
}

function goExit(){
	if(confirm("정말 탈퇴하시겠습니까?")){
		memberExit.method = "post";
		memberExit.action = "member";
		memberExit.submit();
	}
}
</script>
</head>

<body>

<%@ include file="../common_header.jsp" %>

<section class="mypage-bg">
	<div class="mypage-card">

		<h1>👤 마이페이지</h1>
		<p>회원 정보를 확인할 수 있습니다.</p>
		<hr>

		<table class="mypage-table">
			<tr>
				<th>아이디</th>
				<td>${dto.id}</td>
			</tr>
			<tr>
				<th>이름</th>
				<td>${dto.name}</td>
			</tr>
			<tr>
				<th>이메일</th>
				<td>${dto.email}</td>
			</tr>
			<tr>
				<th>이용 목적</th>
				<td>${dto.purpose}</td>
			</tr>
			<tr>
				<th>가입일</th>
				<td>${dto.reg_date}</td>
			</tr>
		</table>

		<div class="mypage-btn">
			<form name="member" method="post"
			      action="../member">
				<input type="hidden" name="t_gubun" value="myPageUpdate">
				<input type="hidden" name="t_id" value="${dto.id}">

				<button type="button" class="update-btn" onclick="goUpdate()">
					회원정보 수정
				</button>
			</form>

			<form name="memberExit" method="post"
			      action="../member">
				<input type="hidden" name="t_gubun" value="memberExit">
				<input type="hidden" name="t_id" value="${dto.id}">

				<button type="button" class="delete-btn" onclick="goExit()">
					회원 탈퇴
				</button>
			</form>
		</div>

	</div>
</section>

</body>
</html>