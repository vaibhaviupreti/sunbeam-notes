<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Department Update Form</title>
</head>
<body>
	<c:set var="dept" value="${requestScope.dept_details}" />
	<form:form method="post" modelAttribute="dept_details">
		<table style="background-color: lightgrey; margin: auto">
			<caption>Department Update Form</caption>
			<tr>
				<td>Department Name</td>
				<td><form:input path="name" /></td>
			</tr>
			<tr>
				<td>Department Location</td>
				<td><form:input path="location" /></td>
			</tr>
			<tr>
				<td><input type="submit" value="Update Department Details" /></td>
			</tr>
		</table>
	</form:form>
</body>
</html>