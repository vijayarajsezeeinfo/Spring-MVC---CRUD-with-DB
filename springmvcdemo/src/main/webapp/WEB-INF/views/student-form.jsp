<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>
</head>
<body>
    <form action="saveStudent" method="post">
      Id: <input type="text" name="id">
      <br>
      Name: <input type="text" name="name">
      <br>
      Course: <input type="text" name="course">
      <br>
      <input type="submit" value="Save">
    </form>
</body>
</html>