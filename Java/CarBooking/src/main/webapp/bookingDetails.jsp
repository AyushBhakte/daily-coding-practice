<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booking details</title>
<style type="text/css">
	body{
	background-color:white;
	}
	table{
	border:solid;
	}

</style>
</head>
<body>
	<h1 style="color:green">Customer Booking Details</h1>
	<h3>Thankyou for choosing Bayerishche Motoren Werke</h3>
	<p>Congratulations for taking first steps towards your dream car,
		we will try to arrange to your delivery as soon as popssible,
		we are glad to welcome you in BMW family.
	</p>
	<p>Below are your car Details </p>
	<%
		String name = request.getParameter("uname");
		String email = request.getParameter("email");
		String car = request.getParameter("car");	
		String address = request.getParameter("add");				
		String paymentMode = request.getParameter("payment");
	%>
	
	<table border=2>
		<thead>
		<tr>
			<th>Customer Name</th>
			<th>Email</th>
			<th>car model</th>
			<th>Address</th>
			<th>Payment mode</th>
		</tr>
		</thead>
		<tbody>
			<tr>
				<td><%out.println(name); %></td>
				<td><%out.println(email); %></td>
				<td><%out.println(car); %></td>
				<td><%out.println(address); %></td>
				<td><%out.println(paymentMode); %></td>
			</tr>
		</tbody>	
	</table>
</body>
</html>