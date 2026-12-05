<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html lang="ko">

<head>
<meta charset="UTF-8">
<title>Kotoba Note</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>

<body>

<%@ include file="common_header.jsp" %>

<div class="manner-banner">
	<div class="manner-text">일본어와 함께하는 오늘</div>
	<img src="<%= request.getContextPath() %>/image/Main banner.png"
	     alt="Kotoba Note 메인 배너">
</div>

<section class="banner">
	<div class="banner-text">
		<h1>일본어 공부의 새로운 시작</h1>
		<p>단어와 한자를 쉽고 재미있게 공부하세요.</p>
	</div>
</section>

<section class="container">
	<div class="today-message">
		<div class="message-title">🌸 오늘의 일본어 한마디</div>
		<div class="message-japanese">継続は力なり</div>
		<div class="message-korean">꾸준함은 힘이 된다.</div>
		<div class="message-sub">오늘도 10분만 일본어를 공부해 보세요.</div>
	</div>
</section>

<section class="container">
	<div class="cards">

		<div class="card">
			<h2>📖 오늘의 단어</h2>

			<div class="word">
				${todayWord.word}
			</div>

			<div class="reading">
				${todayWord.reading}
			</div>

			<div class="meaning">
				${todayWord.meaning}
			</div>

			<div class="example">
				${todayWord.example}
			</div>
		</div>

		<div class="card">
			<h2>⛩️ 오늘의 한자</h2>

			<div class="word">
				${todayKanji.kanji}
			</div>

			<div class="reading">
				${todayKanji.onyomi}
			</div>

			<div class="example">
				${todayKanji.example}
			</div>

			<div class="meaning">
				${todayKanji.meaning}
			</div>
		</div>

		<!-- JLPT 학습 카드: 클릭하면 선택된 등급의 단어 리스트로 이동 -->
		<div class="card" style="cursor:pointer;" onclick="goWordList()">
			<h2>🎯 JLPT 학습</h2>

			<div class="word" id="jlpt-level">
				N3
			</div>

			<div class="meaning" id="jlpt-text">
				현재 목표 등급
			</div>

			<div class="example">
				단어와 한자를 꾸준히
				<br>
				학습해보세요.
			</div>
		</div>

	</div>
</section>

<section class="container">
	<div class="level-box">
		<div class="level-title">🎯 JLPT 등급별 학습</div>
		<div class="level-list">

			<a href="#" class="level-btn" onclick="return changeLevel('N5', this)">
				<span class="level-name">N5</span>
				<span class="level-desc">입문</span>
			</a>

			<a href="#" class="level-btn" onclick="return changeLevel('N4', this)">
				<span class="level-name">N4</span>
				<span class="level-desc">초급</span>
			</a>

			<a href="#" class="level-btn current" onclick="return changeLevel('N3', this)">
				<span class="level-name">N3</span>
				<span class="level-desc">현재 목표</span>
			</a>

			<a href="#" class="level-btn" onclick="return changeLevel('N2', this)">
				<span class="level-name">N2</span>
				<span class="level-desc">중상급</span>
			</a>

			<a href="#" class="level-btn" onclick="return changeLevel('N1', this)">
				<span class="level-name">N1</span>
				<span class="level-desc">상급</span>
			</a>

		</div>
	</div>
</section>

<section class="container">
	<div class="main-bottom">

		<div class="main-box">
			<div class="main-title">
				📢 공지사항
				<a href="<%= request.getContextPath() %>/Notice?t_gubun=list">더보기 +</a>
			</div>
			<ul class="main-list">
				<c:forEach var="n" items="${noticeList}">
					<li>
						<a href="<%= request.getContextPath() %>/Notice?t_gubun=view&t_no=${n.no}">${n.title}</a>
						<span class="main-date">${fn:substring(n.reg_date, 5, 10)}</span>
					</li>
				</c:forEach>
				<c:if test="${empty noticeList}">
					<li>등록된 공지가 없습니다.</li>
				</c:if>
			</ul>
		</div>

		<div class="main-box">
			<div class="main-title">
				💬 인기 게시글
				<a href="<%= request.getContextPath() %>/community/community_list.jsp">더보기 +</a>
			</div>
			<ul class="main-list">
				<li>
					<a href="<%= request.getContextPath() %>/community/community_view.jsp">JLPT N2 공부법</a>
					<span class="main-date">245</span>
				</li>
				<li>
					<a href="<%= request.getContextPath() %>/community/community_view.jsp">추천 단어장</a>
					<span class="main-date">189</span>
				</li>
				<li>
					<a href="<%= request.getContextPath() %>/community/community_view.jsp">일본 생활 후기</a>
					<span class="main-date">120</span>
				</li>
			</ul>
		</div>

	</div>
</section>

<%@ include file="common_footer.jsp" %>

<script>
// 등급 버튼 클릭: JLPT 카드의 등급 표시와 버튼 강조만 변경
function changeLevel(level, btn) {
    document.getElementById("jlpt-level").innerHTML = level;
    document.getElementById("jlpt-text").innerHTML = "선택한 등급";

    var buttons = document.querySelectorAll(".level-btn");
    for (var i = 0; i < buttons.length; i++) {
        buttons[i].classList.remove("current");
    }
    btn.classList.add("current");

    // href="#" 때문에 맨 위로 이동하는 것 방지
    return false;
}

// JLPT 카드 클릭: 카드에 표시된 등급의 단어 리스트로 이동
function goWordList() {
    var level = document.getElementById("jlpt-level").innerText.trim();
    location.href = "<%= request.getContextPath() %>/word?t_gubun=list&t_level="
                  + encodeURIComponent(level);
}
</script>
</body>
</html>
