<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%

    application.setAttribute("appName", "Car Rental System");

    session.setAttribute("status", "Booking Form");

    pageContext.setAttribute("message", "Enter Car Rental Details");

    String driver = config.getInitParameter("driver");

%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Rent a Car</title>
<style>

body {
    font-family: Arial;
    background-color: #f2f2f2;
}

.container {
    width: 400px;
    margin: 50px auto;
    background-color: white;
    padding: 25px;
}

input, select {
    width: 100%;
    padding: 10px;
    margin: 8px 0 15px;
    box-sizing: border-box;
}

input[type="submit"] {
    background-color: #333;
    color: white;
    border: none;
}

a {
    color: black;
}
</style>


</head>
<body>
	<div class="container">

<h2><%= application.getAttribute("appName") %></h2>

<h3><%= pageContext.getAttribute("message") %></h3>

<form action="save.jsp" method="post">

<label>Customer Name</label>

<input type="text" name="name" required>


<label>Mobile Number</label>

<input type="text" name="mobile" required>


<label>Select Car</label>

<select name="car">

<option value="Swift">Swift - ₹1000/day</option>

<option value="Creta">Creta - ₹1500/day</option>

<option value="Innova">Innova - ₹2000/day</option>

</select>


<label>Rental Days</label>

<input type="number" name="days" min="1" required>


<input type="submit" value="Rent Car">

</form>

<br>

<p>Current Page: <%= page.getClass().getName() %></p>

<p>Driver: <%= driver %></p>

<a href="index.jsp">Home</a>

</div>
</body>
</html>