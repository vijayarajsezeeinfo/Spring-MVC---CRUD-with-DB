<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student List</title>
</head>
<body>

	<h2>Student List</h2>

	<table border="1">

		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Course</th>
			<th>Action</th>
		</tr>

		<c:forEach var="s" items="${students}">

			<tr>
				<td>${s.id}</td>
				<td>${s.name}</td>
				<td>${s.course}</td>
				<td><a
					href="${pageContext.request.contextPath}/editStudent?id=${s.id}">
						Edit </a> | <a
					href="${pageContext.request.contextPath}/deleteStudent?id=${s.id}">
						Delete </a></td>
			</tr>

		</c:forEach>

	</table>

</body>
</html>