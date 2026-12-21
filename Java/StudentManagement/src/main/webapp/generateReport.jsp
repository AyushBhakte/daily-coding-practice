<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Generate Report</title>

</head>

<body>

<div align="center">

<%

String id = request.getParameter("id");

%>

<h2>Report Generated Successfully!</h2>

<p>
    Report card has been generated successfully for Student ID :
    <strong><%=id%></strong>
</p>

<br>

<a href="showStudents.jsp">
    Back to Students
</a>

</div>

</body>

</html>