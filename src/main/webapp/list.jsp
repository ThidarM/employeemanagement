
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>
</head>
<body>

<h2>Employee Management System</h2>

<a href="${pageContext.request.contextPath}/EmployeeServlet">Add Employee</a>

<c:if test="${not empty error}">
    <p style="color: red;">${error}</p>
</c:if>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>DOB</th>
        <th>Position</th>
        <th>Department</th>
        <th>Action</th>
    </tr>

    <c:forEach var="emp" items="${employees}">
        <tr>
            <td>${emp.id}</td>
            <td>${emp.name}</td>
            <td>${emp.dob}</td>
            <td>${emp.position}</td>
            <td>${emp.department}</td>
            <td>
                <a href="${pageContext.request.contextPath}/EditServlet?id=${emp.id}">Edit</a>
                |
                <a href="${pageContext.request.contextPath}/DeleteServlet?id=${emp.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
