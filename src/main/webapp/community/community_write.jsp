<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">

<head>

    <meta charset="UTF-8">

    <title>Kotoba Note | 게시글 작성</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

    <!-- HEADER -->

    <%@ include file="../common_header.jsp" %>

    <!-- CONTENT -->

    <section class="login-bg">

        <div class="write-card">

            <h1>💬 게시글 작성</h1>

            <p>일본어와 관련된 이야기를 자유롭게 작성해보세요.</p>

            <div class="line"></div>

            <form method="post"
                  action="${pageContext.request.contextPath}/community"
                  onsubmit="return checkForm();">

                <input type="hidden" name="t_gubun" value="save">

                <table class="write-table">

                    <tr>

                        <th>분류</th>

                        <td>

                            <select name="t_category"
                                    class="write-input login-select">

                                <option value="질문">질문</option>
                                <option value="공부후기">공부후기</option>
                                <option value="자유" selected>자유</option>

                            </select>

                        </td>

                    </tr>

                    <tr>

                        <th>제목</th>

                        <td>

                            <input type="text"
                                   id="t_title"
                                   name="t_title"
                                   class="write-input"
                                   maxlength="60"
                                   placeholder="제목을 입력하세요">

                        </td>

                    </tr>

                    <tr>

                        <th>내용</th>

                        <td>

                            <textarea id="t_content"
                                      name="t_content"
                                      class="write-textarea"
                                      maxlength="1000"
                                      placeholder="내용을 입력하세요"></textarea>

                        </td>

                    </tr>

                </table>

                <div class="board-btn-area">

                    <button class="main-btn" type="submit">

                        등록

                    </button>

                    <button class="sub-btn" type="button"
                            onclick="location.href='${pageContext.request.contextPath}/community?t_gubun=list'">

                        목록

                    </button>

                </div>

            </form>

        </div>

    </section>

    <!-- FOOTER -->

    <%@ include file="../common_footer.jsp" %>

<script>
function checkForm() {

    var title = document.getElementById("t_title");
    var content = document.getElementById("t_content");

    if (title.value.trim() == "") {
        alert("제목을 입력하세요.");
        title.focus();
        return false;
    }

    if (content.value.trim() == "") {
        alert("내용을 입력하세요.");
        content.focus();
        return false;
    }

    return true;
}
</script>

</body>

</html>
