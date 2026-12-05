<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<head>
    <meta charset="UTF-8">
    <title>Kotoba Note | 회원가입</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/1.12.4/jquery.min.js"></script>
</head>

<script>

function goSave(){

    if(member.t_id.value == ""){
        alert("아이디를 입력하세요.");
        member.t_id.focus();
        return;
    }

    // 회원가입 버튼 클릭 시 자동 중복 검사
    // 중복이면 "이미 존재하는 아이디입니다." 알림 후 중단
    if(!goCheckId()){
        return;
    }

    if(member.t_password.value == ""){
        alert("비밀번호를 입력하세요.");
        member.t_password.focus();
        return;
    }

    if(member.t_password.value != member.t_password_check.value){
        alert("비밀번호가 일치하지 않습니다.");
        member.t_password_check.focus();
        return;
    }

    if(member.t_name.value == ""){
        alert("이름을 입력하세요.");
        member.t_name.focus();
        return;
    }

    if(member.t_email.value == ""){
        alert("이메일을 입력하세요.");
        member.t_email.focus();
        return;
    }

    if(member.t_purpose.value == ""){
        alert("이 홈페이지를 이용하는 목적을 선택하세요.");
        member.t_purpose.focus();
        return;
    }

    member.submit();
}

function goCheckId() {
    var id = member.t_id.value.trim();

    if (id == "") {
        alert("아이디를 입력하세요.");
        member.check_id.value = "";
        member.t_id.focus();
        return false;
    }

    member.t_id.value = id;

    var available = false;

    $.ajax({
        type: "POST",
        url: "<%= request.getContextPath() %>/member",
        data: "t_gubun=idCheck&t_id=" + encodeURIComponent(id),
        async: false,
        dataType: "text",

        error: function(xhr) {
            member.check_id.value = "";
            alert("중복 검사 통신 실패입니다. 다시 시도하세요.");
        },

        success: function(data) {
            var result = $.trim(data);
            member.check_id.value = result;

            if (result == "사용불가") {
                alert("이미 존재하는 아이디입니다.");
                member.t_id.focus();
                available = false;
            } else if (result == "사용가능") {
                available = true;
            } else {
                member.check_id.value = "";
                alert("아이디 중복 확인에 실패했습니다.");
            }
        }
    });

    return available;
}

function moveNextOnEnter(event, nextName) {
    if (event.key == "Enter") {
        event.preventDefault();

        var form = document.forms["member"];
        var nextElement = form.elements[nextName];

        if (nextElement) {
            nextElement.focus();
        }
    }
}

function checkIdAndMove(event) {
    if (event.key == "Enter") {
        event.preventDefault();

        if (goCheckId()) {
            document.forms["member"].elements["t_password"].focus();
        } else {
            document.forms["member"].elements["t_id"].focus();
        }
    }
}

function setEmpty() {
    member.check_id.value = "";
}

</script>

<body>

  <%@ include file="../common_header.jsp" %>

    <section class="login-bg">

        <div class="login-card join-card">

            <h1>🎌 회원가입</h1>
            <p>Kotoba Note와 함께 일본어 학습을 시작해보세요.</p>

            <div class="line"></div>

            <form name="member" class="join-form" method="post" action="<%= request.getContextPath() %>/member">
                <input type="hidden" name="t_gubun" value="memberSave">

                <div class="id-check-group">
                    <input class="login-input"
                           type="text"
                           name="t_id"
                           placeholder="아이디를 입력하세요"
                           oninput="setEmpty()"
                           onkeydown="checkIdAndMove(event)">
                    <input type="hidden" name="check_id" value="">
                </div>

                <input class="login-input"
                       type="password"
                       name="t_password"
                       placeholder="비밀번호를 입력하세요"
                       onkeydown="moveNextOnEnter(event, 't_password_check')">

                <input class="login-input"
                       type="password"
                       name="t_password_check"
                       placeholder="비밀번호를 다시 입력하세요"
                       onkeydown="moveNextOnEnter(event, 't_name')">

                <input class="login-input"
                       type="text"
                       name="t_name"
                       placeholder="이름을 입력하세요"
                       onkeydown="moveNextOnEnter(event, 't_email')">

                <input class="login-input"
                       type="email"
                       name="t_email"
                       placeholder="이메일을 입력하세요"
                       onkeydown="moveNextOnEnter(event, 't_purpose')">

                <select class="login-input login-select" name="t_purpose"
                        onkeydown="if(event.key=='Enter'){event.preventDefault(); this.form.querySelector('.main-btn').focus();}">
                    <option value="">이 홈페이지를 이용하는 목적이 무엇인가요?</option>
                    <option value="JLPT 준비">JLPT 준비</option>
                    <option value="회화 연습">회화 연습</option>
                    <option value="여행 일본어">여행 일본어</option>
                    <option value="일상 회화">일상 회화</option>
                </select>

                <button class="main-btn" type="button" onclick="goSave()">회원가입</button>
            </form>

            <div class="bottom-link">
                이미 계정이 있으신가요?
                <a href="<%= request.getContextPath() %>/member?t_gubun=login">로그인 ></a>
            </div>

        </div>

    </section>

</body>

</html>