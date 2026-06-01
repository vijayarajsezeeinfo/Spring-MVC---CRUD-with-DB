<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>
</head>
<body>

	<h2>Edit Student</h2>

	<form action="updateStudent" method="post">

		ID: <input type="text" name="id" value="${student.id}" readonly>
		<br>
		<br> Name: <input type="text" name="name" value="${student.name}">
		<br>
		<br> Course: <input type="text" name="course"
			value="${student.course}"> <br>
		<br> <input type="submit" value="Update">

	</form>

</body>
</html>