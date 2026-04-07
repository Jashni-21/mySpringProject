<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form:form action="/update/${empid}" method="post">
Employee name:<form:input path="empname"/><br>
Job position :<form:input path="job"/><br>
Salary :<form:input path="salary"/><br>
<input type="submit" value="save">
</form:form>
</body>
</html>