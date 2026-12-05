<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="ko">

<head>

<meta charset="UTF-8">

<title>Kotoba Note | 비밀번호 변경</title>

<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">

</head>


<script>

function goUpdate(){

    if(member.t_password.value==""){

        alert("새 비밀번호를 입력하세요.");

        member.t_password.focus();

        return;

    }


    if(member.t_password_check.value==""){

        alert("비밀번호 확인을 입력하세요.");

        member.t_password_check.focus();

        return;

    }


    if(member.t_password.value != member.t_password_check.value){

        alert("비밀번호가 일치하지 않습니다.");

        member.t_password_check.focus();

        return;

    }


    member.submit();

}

</script>


<body>


<%@ include file="../common_header.jsp" %>


<section class="password-bg">


    <div class="password-card">


        <h1>🔒 비밀번호 변경</h1>


        <p>
            새로운 비밀번호를 입력해주세요.
        </p>


        <hr>


        <form name="member"
              method="post"
              action="<%= request.getContextPath() %>/member">


            <input type="hidden"
                   name="t_gubun"
                   value="passwordUpdate">


            <div class="password-form">


                <label for="newPw">
                    새 비밀번호
                </label>


                <input id="newPw"
                       class="password-input"
                       type="password"
                       name="t_password"
                       placeholder="새 비밀번호를 입력하세요">



                <label for="newPwCheck">
                    비밀번호 확인
                </label>


                <input id="newPwCheck"
                       class="password-input"
                       type="password"
                       name="t_password_check"
                       placeholder="한 번 더 입력하세요">


            </div>



            <button class="password-btn"
                    type="button"
                    onclick="goUpdate()">

                변경하기

            </button>


        </form>



    </div>


</section>


</body>

</html>
