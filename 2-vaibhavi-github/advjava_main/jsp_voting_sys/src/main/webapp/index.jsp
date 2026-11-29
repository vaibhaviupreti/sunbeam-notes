<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login JSP</title>
</head>
<body>
	<form method="post" action="loginBean.jsp">
		Email:<input type="text" name="email" /> Password:<input
			type="password" name="passwd" /> <input type="submit" name="Sign in" />
		<a href="newuser.jsp">Sign Up</a>
	</form>
</body>
</html>