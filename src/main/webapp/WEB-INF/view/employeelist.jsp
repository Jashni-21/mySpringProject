<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table border="1">
	<tr>
	<th> employee id </th>
	<th> employee name </th>
	<th> employee job </th>
	<th> salary </th>
	<th> Action </th>
	</tr>
	<c:forEach var="employee" items="${employees }">
	<tr>
	<td>${employee.empid } </td>
	<td>${employee.empname } </td>
	<td>${employee.job }</td>
	<td>${employee.salary }</td>
	<td> 
	<a href="/edit/${employee.empid }"> EDIT </a>
	<a href="/delete/${employee.empid }"> DELETE </a>
	</td>
	
	</tr>
	</c:forEach>
	</table>
</body>
</html>