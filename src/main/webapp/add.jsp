<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="EmployeeServlet" method="post">
Name : <input type="text" name="name" required="required"><br>
Date of Birth : <input type="date" name="dob"><br>
Position : <input type="text" name="position" required="required"><br>
Department : <input type="text" name="department"><br>
<input type="submit" value="Add">
</form>
</body>
</html>