<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error Page</title>
</head>
<body>
	
	<h2>Dashboard Exception Occurred</h2>
	<p><%= exception!=null?exception.getMessage():"Unkown Error Occured" %></p>
	<br><br>
	<a href="dashboard.jsp">Go Back to Dashboard</a>

</body>
</html>