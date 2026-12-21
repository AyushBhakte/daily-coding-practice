<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="exception.jsp"%>


<%!

	private Connection conn;

	public void jspInit(){

		String user = "root";
		String pass = "root";
		String url = "jdbc:mysql://localhost:3306/car_rental";

		try{

			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection(url,user,pass);

		}
		catch(Exception e){

			e.printStackTrace();

		}
	}


	public void jspDestroy(){

		try{

			conn.close();

		}
		catch(Exception e){

			e.printStackTrace();

		}
	}

%>


<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>View Booking Details</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

<h1>Car Rental Booking Details</h1>


<%

	Statement stmt = conn.createStatement();

	ResultSet rs = stmt.executeQuery("select * from booking");


%>


<table border="1">

<tr>

	<th>ID</th>

	<th>Customer Name</th>

	<th>Mobile</th>

	<th>Car</th>

	<th>Days</th>

	<th>Total</th>

	<th>Update</th>

	<th>Delete</th>

</tr>


<%

	while(rs.next()){

%>


<tr>

	<td>
		<%= rs.getInt("id") %>
	</td>

	<td>
		<%= rs.getString("customer_name") %>
	</td>

	<td>
		<%= rs.getString("mobile") %>
	</td>

	<td>
		<%= rs.getString("car") %>
	</td>

	<td>
		<%= rs.getInt("days") %>
	</td>

	<td>
		₹ <%= rs.getInt("total") %>
	</td>

	<td>
		<a href="update.jsp?id=<%= rs.getInt("id") %>">
			Update
		</a>
	</td>

	<td>
		<a href="delete.jsp?id=<%= rs.getInt("id") %>">
			Delete
		</a>
	</td>

</tr>


<%

	}

	rs.close();

	stmt.close();

%>


</table>


<br><br>


<button>
	<a href="rent.jsp">Add New Booking</a>
</button>


<br><br>


<button>
	<a href="index.jsp">Home</a>
</button>


</body>

</html>