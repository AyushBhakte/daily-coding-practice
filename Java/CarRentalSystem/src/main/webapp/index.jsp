<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Car Rental System</title>
<style>
body {
    font-family: Arial;
    text-align: center;
    margin-top: 100px;
}

a {
    display: inline-block;
    padding: 12px 25px;
    margin: 10px;
    background-color: #333;
    color: white;
    text-decoration: none;
    border-radius: 5px;
}
</style>
</head>
<body>

<%

String msg = request.getParameter("msg");

%>
    <%

    if(msg != null && !msg.trim().isEmpty()){

    %>

        <div class="success-message">

            <%= msg %>

        </div>

    <%

    }

    %>

	<h1>Car Rental Management System</h1>

	<a href="rent.jsp">Rent a Car</a>

	<a href="view.jsp">View Bookings</a>
</body>
</html>