<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<!-- HEADER -->

<header class="header">


    <div class="logo">


        <a href="<%= request.getContextPath() %>/index.jsp">

            <img src="<%= request.getContextPath() %>/image/logo.png"
                 alt="Kotoba Note">

        </a>



        <div class="logo-text">

            Kotoba Note

            <small>
                일본어와 함께하는 오늘
            </small>

        </div>


    </div>




    <nav class="menu">


        <a href="<%= request.getContextPath() %>/index">
            🏠 홈
        </a>


        <a href="<%= request.getContextPath() %>/word">
            📖 단어
        </a>


        <a href="<%= request.getContextPath() %>/kanji">
            ⛩️ 한자
        </a>


        <a href="<%= request.getContextPath() %>/community">
            💬 커뮤니티
        </a>


        <a href="<%= request.getContextPath() %>/Notice">
            📢 공지사항
        </a>


    </nav>




    <div class="header-right">


   <form class="search" action="<%= request.getContextPath() %>/word" method="get">

	    <input type="text"
	           name="t_word"
	           placeholder="단어를 검색해보세요!">

	    <button type="submit">
	        🔍
	    </button>

	</form>




        <!-- 로그인 전 -->

        <c:if test="${empty sessionName}">


            <a href="<%= request.getContextPath() %>/member?t_gubun=login">

                로그인

            </a>



            <a href="<%= request.getContextPath() %>/member?t_gubun=join"
               class="join-btn">

                회원가입

            </a>


        </c:if>






        <!-- 로그인 후 -->
		 <c:if test="${not empty sessionName}">
			

            <a href="<%= request.getContextPath() %>/member?t_gubun=myPage"
            class="user-name">

                ${sessionName}님

            </a>
            
            
 


            <!-- 관리자 전용 (세션 아이디가 admin 일 때만 표시) -->
            <c:if test="${sessionId == 'manager'}">

                <a href="<%= request.getContextPath() %>/admin?t_gubun=memberList"
                   class="admin-btn">

                    ⚙️ 

                </a>

            </c:if>
            



            <a href="<%= request.getContextPath() %>/member?t_gubun=logout"
               class="logout-btn">

                🚪 로그아웃

            </a>


        </c:if>



    </div>


</header>
