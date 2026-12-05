<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>회원 관리 | Kotoba Note</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/admin.css">
</head>

<body>

<%@ include file="../common_header.jsp" %>

<section class="container">
	<div class="admin-box">

		<h1>👤 회원 관리</h1>
		<p class="admin-sub">가입한 회원 정보를 확인합니다. 탈퇴 회원은 DB에서 삭제되지 않고, 화면에서만 숨김 처리됩니다.</p>

		<!-- 요약 -->
		<div class="admin-summary">
			<div class="summary-item">
				<span class="summary-label">전체 회원</span>
				<span class="summary-num">${totalCount}</span>
			</div>
			<div class="summary-item">
				<span class="summary-label">정상 회원</span>
				<span class="summary-num ok">${activeCount}</span>
			</div>
			<div class="summary-item">
				<span class="summary-label">탈퇴 회원</span>
				<span class="summary-num exit">${exitCount}</span>
			</div>
		</div>

		<!-- 검색 / 필터 -->
		<form action="<%= request.getContextPath() %>/admin" method="get" class="admin-search">
			<input type="hidden" name="t_gubun" value="memberList">

			<select name="t_status">
				<option value="active" ${t_status == 'active' ? 'selected' : ''}>정상 회원만</option>
				<option value="exit"   ${t_status == 'exit'   ? 'selected' : ''}>탈퇴 회원만</option>
				<option value="all"    ${t_status == 'all'    ? 'selected' : ''}>전체 보기</option>
			</select>

			<input type="text" name="t_keyword" value="${t_keyword}" placeholder="아이디 / 이름 / 이메일 검색">
			<button type="submit">검색</button>
		</form>

		<!-- 회원 목록 -->
		<div class="admin-table-wrap">
			<table class="admin-table">
				<thead>
					<tr>
						<th>번호</th>
						<th>아이디</th>
						<th>이름</th>
						<th>이메일</th>
						<th>학습 목적</th>
						<th>가입일</th>
						<th>상태</th>
					</tr>
				</thead>
				<tbody>
					<c:set var="rowNo" value="0" />

					<c:forEach var="m" items="${memberList}">

						<%-- exit_date 가 있으면 '삭제된 회원'으로 보고 JSP에서 걸러냄 (DB 삭제 X) --%>
						<c:set var="isExit" value="${not empty m.exit_date}" />

						<c:if test="${t_status == 'all'
						              or (t_status == 'active' and not isExit)
						              or (t_status == 'exit'   and isExit)}">

							<c:set var="rowNo" value="${rowNo + 1}" />

							<tr class="${isExit ? 'row-exit' : ''}">
								<td>${rowNo}</td>
								<td>${m.id}</td>
								<td>${m.name}</td>
								<td>${m.email}</td>
								<td>${m.purpose}</td>
								<td>${fn:substring(m.reg_date, 0, 10)}</td>
								<td>
									<c:choose>
										<c:when test="${isExit}">
											<span class="badge badge-exit">탈퇴 (${fn:substring(m.exit_date, 0, 10)})</span>
										</c:when>
										<c:otherwise>
											<span class="badge badge-ok">정상</span>
										</c:otherwise>
									</c:choose>
								</td>
							</tr>

						</c:if>
					</c:forEach>

					<c:if test="${rowNo == 0}">
						<tr>
							<td colspan="7" class="admin-empty">조건에 맞는 회원이 없습니다.</td>
						</tr>
					</c:if>
				</tbody>
			</table>
		</div>

	</div>
</section>

<%@ include file="../common_footer.jsp" %>

</body>
</html>
tml>