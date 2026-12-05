<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html lang="ko">


<head>

    <meta charset="UTF-8">

    <title>Kotoba Note | 단어 상세</title>

    <link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

</head>



<body>


    <!-- HEADER -->

    <%@ include file="../common_header.jsp" %>



    <!-- CONTENT -->

    <section class="container">


        <div class="kanji-view">


            <h1>📖 단어 정보</h1>



            <table class="kanji-view-table">


                <tr>

                    <th>단어</th>

                    <td class="kanji-char">
                        ${t_dto.word}
                    </td>

                </tr>



                <tr>

                    <th>읽기</th>

                    <td>
                        ${t_dto.reading}
                    </td>

                </tr>



                <tr>

                    <th>뜻</th>

                    <td>
                        ${t_dto.meaning}
                    </td>

                </tr>



                <tr>

                    <th>JLPT</th>

                    <td>
                        ${t_dto.jlpt_level}
                    </td>

                </tr>



                <tr>

                    <th>예문</th>

                    <td>

                        ${t_dto.example}

                    </td>

                </tr>



            </table>





            <div class="view-btn">


                <button type="button"
                    onclick="location.href='${pageContext.request.contextPath}/word?t_gubun=list'">

                    목록

                </button>


            </div>



        </div>


    </section>





    <!-- FOOTER -->

    <%@ include file="../common_footer.jsp" %>



</body>


</html>