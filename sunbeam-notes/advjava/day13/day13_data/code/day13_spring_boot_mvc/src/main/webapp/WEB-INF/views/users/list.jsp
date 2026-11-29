<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List Page</title>
</head>
<body>
	<h5>Message - ${requestScope.status}</h5>
	<table style="background-color: lightgrey; margin: auto">
		<caption>User List</caption>
		<thead>
			<th>User ID</th>
			<th>User Name</th>
			<th>Email</th>
			<th>Dob</th>
			<th>Role</th>
		</thead>
		<tbody>
			<c:forEach var="user" items="${requestScope.user_list}">
				<tr>
					<td>${user.id}</td>
					<td>${user.firstName}${user.lastName}</td>
					<td>${user.email}</td>
					<td>${user.dob}</td>
					<td>${user.userRole}</td>
					<c:url var="url" value="/users/update?uid=${user.id}" />
					<td><a href="${url}">Update</a></td>
					<c:url var="url" value="/users/delete?uid=${user.id}" />
					<td><a href="${url}">Delete</a></td>

				</tr>
			</c:forEach>
		</tbody>
	</table>
	<c:url var="url" value="/users/add"/>
	<h5 align="center">
		<a href="${url}">Add New User</a>
	</h5>

</body>
</html>