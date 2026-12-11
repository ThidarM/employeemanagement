<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/EditServlet" method="post">
		<input type="hidden" name="id" value="${emp.id }"><br>
		Name : <input type="text" name="name" value='<c:out value="${emp.name}"></c:out>' required="required"><br>
		Date of Birth : <input type="date" name="dob" value='<c:out value="${emp.dob}"></c:out>'><br>
		Position : <input type="text" name="position" value='<c:out value="${emp.position}"></c:out>' required="required"><br>
		Department : <select name="departmentId" required="required">
			<option value="">-- Select Department --</option>
			<c:forEach var="dept" items="${departments}">
				<option value="${dept.id}" ${dept.id == emp.departmentId ? 'selected' : ''}>${dept.name}</option>
			</c:forEach>
		</select><br>
		<input type="submit" value="Update">
	</form>
</body>
</html>