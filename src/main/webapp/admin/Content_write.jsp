<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%--
    관리자 전용: 단어 / 한자 등록 페이지
    ※ 관리자 판별 조건은 프로젝트의 로그인 세션 값에 맞게 아래 한 줄만 수정하세요.
--%>
<c:set var="isAdmin" value="${sessionId == 'manager'}" />

<c:if test="${not isAdmin}">
    <script>
        alert("관리자만 접근할 수 있습니다.");
        location.href = "${pageContext.request.contextPath}/index.jsp";
    </script>
</c:if>

<c:if test="${isAdmin}">

<!DOCTYPE html>
<html lang="ko">

<head>
    <meta charset="UTF-8">
    <title>Kotoba Note | 단어·한자 등록</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>

<body>

    <!-- ================= HEADER ================= -->
    <%@ include file="../common_header.jsp"%>

    <!-- ================= CONTENT ================= -->
    <section class="container" style="display:flex; justify-content:center;">

        <div class="write-card">

            <h1>✏️ 단어·한자 등록</h1>
            <p>등록할 항목을 선택하고 내용을 입력하세요.</p>

            <!-- 탭: 단어 / 한자 -->
            <div class="admin-tab">
                <button type="button" id="tabWord"  class="${param.t_type == 'kanji' ? '' : 'active'}" onclick="showTab('word')">📖 단어 등록</button>
                <button type="button" id="tabKanji" class="${param.t_type == 'kanji' ? 'active' : ''}" onclick="showTab('kanji')">⛩ 한자 등록</button>
            </div>

            <!-- ============ 단어 등록 폼 ============ -->
            <form id="formWord"
                  action="${pageContext.request.contextPath}/admin?t_gubun=wordSave"
                  method="post"
                  onsubmit="return checkWord(this);"
                  style="${param.t_type == 'kanji' ? 'display:none;' : ''}">

                <table class="write-table">
                    <tr>
                        <th>단어</th>
                        <td><input type="text" name="t_word" class="write-input" placeholder="예) 勉強" maxlength="50"></td>
                    </tr>
                    <tr>
                        <th>읽기</th>
                        <td><input type="text" name="t_reading" class="write-input" placeholder="예) べんきょう" maxlength="50"></td>
                    </tr>
                    <tr>
                        <th>뜻</th>
                        <td><input type="text" name="t_meaning" class="write-input" placeholder="예) 공부" maxlength="100"></td>
                    </tr>
                    <tr>
                        <th>예문</th>
                        <td><textarea name="t_example" class="write-textarea" rows="3" style="min-height:90px;" placeholder="예) 毎日日本語を勉強します。 (선택)"></textarea></td>
                    </tr>
                    <tr>
                        <th>JLPT</th>
                        <td>
                            <select name="t_jlpt_level" class="write-input">
                                <option value="">등급 선택</option>
                                <option value="N3">N3</option>
                                <option value="N2">N2</option>
                                <option value="N1">N1</option>
                            </select>
                        </td>
                    </tr>
                </table>

                <div class="board-btn-area">
                    <button type="submit" class="main-btn">등록</button>
                    <button type="button" class="sub-btn"
                            onclick="location.href='${pageContext.request.contextPath}/word?t_gubun=list'">목록</button>
                </div>
            </form>

            <!-- ============ 한자 등록 폼 ============ -->
            <form id="formKanji"
                  action="${pageContext.request.contextPath}/admin?t_gubun=kanjiSave"
                  method="post"
                  onsubmit="return checkKanji(this);"
                  style="${param.t_type == 'kanji' ? '' : 'display:none;'}">

                <table class="write-table">
                    <tr>
                        <th>한자</th>
                        <td><input type="text" name="t_kanji" class="write-input" placeholder="예) 学 (한자 1글자)" maxlength="1"></td>
                    </tr>
                    <tr>
                        <th>음독</th>
                        <td><input type="text" name="t_onyomi" class="write-input" placeholder="예) ガク (가타카나)" maxlength="50"></td>
                    </tr>
                    <tr>
                        <th>훈독</th>
                        <td><input type="text" name="t_kunyomi" class="write-input" placeholder="예) まな.ぶ (히라가나)" maxlength="50"></td>
                    </tr>
                    <tr>
                        <th>뜻</th>
                        <td><input type="text" name="t_meaning" class="write-input" placeholder="예) 배우다" maxlength="100"></td>
                    </tr>
                    <tr>
                        <th>예문</th>
                        <td><textarea name="t_example" class="write-textarea" rows="3" style="min-height:90px;" placeholder="예) 学校に行く。 (선택)"></textarea></td>
                    </tr>
                    <tr>
                        <th>JLPT</th>
                        <td>
                            <select name="t_jlpt_level" class="write-input">
                                <option value="">등급 선택</option>
                                <option value="N3">N3</option>
                                <option value="N2">N2</option>
                                <option value="N1">N1</option>
                            </select>
                        </td>
                    </tr>
                </table>

                <div class="board-btn-area">
                    <button type="submit" class="main-btn">등록</button>
                    <button type="button" class="sub-btn"
                            onclick="location.href='${pageContext.request.contextPath}/kanji?t_gubun=list'">목록</button>
                </div>
            </form>

        </div>

    </section>

    <!-- ================= FOOTER ================= -->
    <%@ include file="../common_footer.jsp"%>

    <script>
        // 탭 전환
        function showTab(type) {
            var isWord = (type === 'word');
            document.getElementById('formWord').style.display  = isWord ? '' : 'none';
            document.getElementById('formKanji').style.display = isWord ? 'none' : '';
            document.getElementById('tabWord').classList.toggle('active', isWord);
            document.getElementById('tabKanji').classList.toggle('active', !isWord);
        }

        // 문자 종류별 정규식
        var RE_KANJI_ONE = /^[\u4E00-\u9FFF\u3400-\u4DBF々]$/;                            // 한자 1글자
        var RE_WORD      = /^[\u4E00-\u9FFF\u3400-\u4DBF々\u3040-\u309F\u30A0-\u30FF]+$/; // 한자+히라가나+가타카나
        var RE_KANA      = /^[\u3040-\u309F\u30A0-\u30FF]+$/;                              // 히라가나/가타카나
        var RE_KATA      = /^[\u30A0-\u30FF]+$/;                                           // 가타카나(ー 포함)
        var RE_KUN       = /^[\u3040-\u309F.\-、]+$/;                                      // 히라가나 + . - 、

        // 공통 필수값 검사
        function required(f, name, label) {
            var el = f.elements[name];
            if (el.value.trim() === '') {
                alert(label + "을(를) 입력하세요.");
                el.focus();
                return false;
            }
            return true;
        }

        // 형식 검사
        function matchCheck(f, name, regex, msg) {
            var el = f.elements[name];
            el.value = el.value.trim();
            if (!regex.test(el.value)) {
                alert(msg);
                el.focus();
                return false;
            }
            return true;
        }

        function checkWord(f) {
            if (!required(f, 't_word', '단어')) return false;
            if (!matchCheck(f, 't_word', RE_WORD, "단어 칸에는 일본어 단어(한자·히라가나·가타카나)만 입력할 수 있습니다.")) return false;
            if (RE_KANJI_ONE.test(f.elements['t_word'].value)) {
                alert("한자 1글자는 한자 등록 메뉴에서 등록하세요.");
                f.elements['t_word'].focus();
                return false;
            }
            if (!required(f, 't_reading', '읽기')) return false;
            if (!matchCheck(f, 't_reading', RE_KANA, "읽기에는 히라가나 또는 가타카나만 입력할 수 있습니다.")) return false;
            if (!required(f, 't_meaning', '뜻')) return false;
            if (!required(f, 't_jlpt_level', 'JLPT 등급')) return false;
            return true;
        }

        function checkKanji(f) {
            if (!required(f, 't_kanji', '한자')) return false;
            if (!matchCheck(f, 't_kanji', RE_KANJI_ONE, "한자 칸에는 한자 1글자만 입력할 수 있습니다.")) return false;
            if (!required(f, 't_onyomi', '음독')) return false;
            if (!matchCheck(f, 't_onyomi', RE_KATA, "음독에는 가타카나만 입력할 수 있습니다.")) return false;
            if (!required(f, 't_kunyomi', '훈독')) return false;
            if (!matchCheck(f, 't_kunyomi', RE_KUN, "훈독에는 히라가나(와 . - 、)만 입력할 수 있습니다.")) return false;
            if (!required(f, 't_meaning', '뜻')) return false;
            if (!required(f, 't_jlpt_level', 'JLPT 등급')) return false;
            return true;
        }
    </script>

</body>

</html>

</c:if>
