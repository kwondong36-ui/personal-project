<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="ko">

<head>

    <meta charset="UTF-8">

    <title>Kotoba Note | 단어장</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

</head>


<body>

    <!-- HEADER -->
    <%@ include file="../common_header.jsp" %>

    <!-- CONTENT -->
    <section class="container">

        <div class="kanji-box">

            <h1>📖 단어장</h1>

            <p>JLPT 단어를 공부해보세요.</p>

            <!-- JLPT LEVEL -->
            <div class="kanji-level">

                <button type="button" class="${empty param.t_level ? 'active' : ''}"
                    onclick="location.href='${pageContext.request.contextPath}/word?t_gubun=list'">
                    전체
                </button>

                <button type="button" class="${param.t_level == 'N3' ? 'active' : ''}"
                    onclick="location.href='${pageContext.request.contextPath}/word?t_gubun=list&t_level=N3'">
                    N3
                </button>

                <button type="button" class="${param.t_level == 'N2' ? 'active' : ''}"
                    onclick="location.href='${pageContext.request.contextPath}/word?t_gubun=list&t_level=N2'">
                    N2
                </button>

                <button type="button" class="${param.t_level == 'N1' ? 'active' : ''}"
                    onclick="location.href='${pageContext.request.contextPath}/word?t_gubun=list&t_level=N1'">
                    N1
                </button>

            </div>

            <!-- SEARCH -->
            <div class="kanji-search">

                <form action="${pageContext.request.contextPath}/word" method="get">

                    <input type="hidden" name="t_gubun" value="list">
                    <input type="hidden" name="t_level" value="${param.t_level}">

                    <input type="text"
                           name="t_word"
                           value="${param.t_word}"
                           placeholder="단어를 입력하세요">

                    <button type="submit">
                        검색
                    </button>

                </form>

                <%-- 관리자(manager)에게만 보이는 등록 페이지 진입 버튼 --%>
                <c:if test="${sessionId == 'manager'}">
                    <a class="gear-btn" title="단어 등록"
                       href="${pageContext.request.contextPath}/admin?t_gubun=contentwrite&amp;t_type=word">⚙</a>
                </c:if>

            </div>

            <p>
                총 단어 : ${t_totalCount}건
            </p>

            <!-- TABLE -->
            <table class="kanji-table">

                <tr>
                    <th>번호</th>
                    <th>단어</th>
                    <th>읽기</th>
                    <th>뜻</th>
                    <th>JLPT</th>
                </tr>

                <c:if test="${empty t_arr}">
                    <tr>
                        <td colspan="5" style="text-align:center;">
                            등록된 단어가 없습니다.
                        </td>
                    </tr>
                </c:if>

                <%-- 한 페이지에 보여주는 건수: 서블릿의 값과 똑같이 맞추세요 --%>
                <c:set var="pageSize" value="10" />
                <c:set var="curPage" value="${empty t_clickPage ? 1 : t_clickPage}" />

                <c:forEach var="dto" items="${t_arr}" varStatus="st">
                    <tr>
                        <td>${(curPage - 1) * pageSize + st.count}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/word?t_gubun=view&amp;t_no=${dto.no}">
                                ${dto.word}
                            </a>
                        </td>
                        <td>${dto.reading}</td>
                        <td>${dto.meaning}</td>
                        <td>${dto.jlpt_level}</td>
                    </tr>
                </c:forEach>

            </table>

            <!-- PAGING -->
            <div class="paging">

                <c:if test="${t_clickPage > 1}">
                    <a href="${pageContext.request.contextPath}/word?t_gubun=list&amp;t_clickPage=${t_clickPage-1}&amp;t_level=${param.t_level}&amp;t_word=${param.t_word}">
                        ◀ 이전
                    </a>
                </c:if>

                <c:forEach var="page"
                           begin="${t_startPage}"
                           end="${t_endPage}">

                    <c:choose>

                        <c:when test="${page == t_clickPage}">
                            <a class="active">
                                ${page}
                            </a>
                        </c:when>

                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/word?t_gubun=list&amp;t_clickPage=${page}&amp;t_level=${param.t_level}&amp;t_word=${param.t_word}">
                                ${page}
                            </a>
                        </c:otherwise>

                    </c:choose>

                </c:forEach>

                <c:if test="${t_clickPage < t_totalPage}">
                    <a href="${pageContext.request.contextPath}/word?t_gubun=list&amp;t_clickPage=${t_clickPage+1}&amp;t_level=${param.t_level}&amp;t_word=${param.t_word}">
                        다음 ▶
                    </a>
                </c:if>

            </div>

        </div>

    </section>

    <!-- FOOTER -->
    <%@ include file="../common_footer.jsp" %>

</body>

</html>
