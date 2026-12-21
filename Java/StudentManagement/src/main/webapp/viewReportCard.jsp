<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>View Report Card</title>

</head>

<body>

<div align="center">

<h2>View Student Report Card</h2>

<form action="ReportCard.jsp" method="get">

    <label>Enter Student ID :</label>

    <input type="number" name="id" required>

    <br><br>

    <input type="submit" value="View Report Card">

</form>

<br>

<a href="showStudents.jsp">
    Back to Students
</a>

</div>

</body>

</html>