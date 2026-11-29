<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Department Update Form</title>
</head>
<body>
	<c:set var="dept" value="${requestScope.dept_details}" />
	<form method="post">
		<table style="background-color: lightgrey; margin: auto">
			<caption>Department Update Form</caption>
			<tr>
				<td>Department Name</td>
				<td><input type="text" name="name" value="${dept.name}" /></td>
			</tr>
			<tr>
				<td>Department Location</td>
				<td><input type="text" name="location" value="${dept.location}" /></td>
			</tr>
			<tr>
				<td><input type="submit" value="Update Department Details" /></td>
			</tr>
		</table>
	</form>
</body>
</html>