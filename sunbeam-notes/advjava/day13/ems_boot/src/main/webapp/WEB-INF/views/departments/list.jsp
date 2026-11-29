<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Deaprtment List Page</title>
</head>
<body>
	<h5>Message - ${requestScope.status}</h5>
	<table style="background-color: lightgrey; margin: auto">
		<caption>Department List</caption>
		<thead>
			<th>Department ID</th>
			<th>Department Name</th>
			<th>Location</th>
			<th>Action</th>
			<th>Action</th>
		</thead>
		<tbody>
			<c:forEach var="department" items="${requestScope.dept_list}">
				<tr>
					<td>${department.id}</td>
					<td>${department.name}</td>
					<td>${department.location}</td>					
					<c:url var="url" value="/departments/update?deptId=${department.id}" />
					<td><a href="${url}">Update</a></td>
					<c:url var="url" value="/departments/delete?deptId=${department.id}" />
					<td><a href="${url}">Delete</a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
	<c:url var="url" value="/departments/add"/>
	<h5 align="center">
		<a href="${url}">Add New Department</a>
	</h5>

</body>
</html>