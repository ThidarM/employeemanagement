<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<c:if test="${departments == null}">
	<jsp:forward page="/EmployeeServlet" />
</c:if>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
</head>
<body>

	<c:if test="${not empty error}">
		<p style="color: red;">${error}</p>
	</c:if>

	<form action="${pageContext.request.contextPath}/EmployeeServlet"
		method="post">

		Name: <input type="text" name="name" required="required"> <br>

		Date of Birth: <input type="date" name="dob"> <br>

		Position: <input type="text" name="position" required="required"> <br>
		
		Department: <select name="departmentId" required>
			<option value="">-- Select Department --</option>

			<c:forEach var="dept" items="${departments}">
				<option value="${dept.id}">${dept.name}</option>
			</c:forEach>

		</select> <br>
		 <input type="submit" value="Add">

	</form>

</body>
</html>
