<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">

<head>

    <meta charset="UTF-8">

    <title>Kotoba Note | 한자 상세</title>

    <link rel="stylesheet" href="css/style.css">

</head>

<body>

    <!-- HEADER -->

	<%@ include file = "../common_header.jsp" %>


    <!-- CONTENT -->

    <section class="container">

        <div class="kanji-view">

            <h1>⛩ 한자 정보</h1>

            <table class="kanji-view-table">

                <tr>

                    <th>한자</th>

                    <td class="kanji-char">食</td>

                </tr>

                <tr>

                    <th>뜻</th>

                    <td>먹다</td>

                </tr>

                <tr>

                    <th>음독</th>

                    <td>ショク</td>

                </tr>

                <tr>

                    <th>훈독</th>

                    <td>たべる</td>

                </tr>

                <tr>

                    <th>JLPT</th>

                    <td>N3</td>

                </tr>

                <tr>

                    <th>예문</th>

                    <td>

                        食べます。<br><br>

                        먹습니다.

                    </td>

                </tr>

            </table>

            <div class="view-btn">

                <button onclick="location.href='<%= request.getContextPath() %>/kanji?t_gubun=list'">
				    목록
				</button>

            </div>

        </div>

    </section>



    <!-- FOOTER -->

<%@ include file= "../common_footer.jsp" %>

</body>

</html>