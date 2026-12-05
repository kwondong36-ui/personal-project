<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

</head>

<body>
<form name= "work">
	<input type= "hidden" name ="t_gubun" value="${t_gubun}">
	<!--공지사항-->
	<input type= "hidden" name ="t_no" value="${t_no}">
</form>
<script type="text/javascript">
	alert("${t_msg}");
	work.method="post";
	work.action = "${t_url}";
	work.submit();
</script>
</body>
</html>