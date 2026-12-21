<%@page import="java.sql.PreparedStatement"%>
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

<title>Save Car Booking</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

<%

	String customerName = request.getParameter("name");

	String mobile = request.getParameter("mobile");

	String car = request.getParameter("car");

	Integer days = Integer.parseInt(request.getParameter("days"));


	int price = 0;


	if(car.equals("Swift")){

		price = 1000;

	}
	else if(car.equals("Creta")){

		price = 1500;

	}
	else if(car.equals("Innova")){

		price = 2000;

	}


	int total = price * days;


	PreparedStatement pstmt =

			conn.prepareStatement(
			"insert into booking "
			+ "(customer_name,mobile,car,days,total)"
			+ " values(?,?,?,?,?)");


	pstmt.setString(1,customerName);

	pstmt.setString(2,mobile);

	pstmt.setString(3,car);

	pstmt.setInt(4,days);

	pstmt.setInt(5,total);


	int row = pstmt.executeUpdate();


	if(row > 0){

		session.setAttribute("customerName", customerName);

		session.setAttribute("totalAmount", total);

%>

		<h2>Record Saved Successfully</h2>

		<p>Customer Name: <%= customerName %></p>

		<p>Car: <%= car %></p>

		<p>Total Amount: ₹<%= total %></p>

<%

	}
	else{

%>

		<h2>Record Not Saved, Something Went Wrong</h2>

<%

	}

%>


<br><br>

<button>
	<a href="view.jsp">View Booking Details</a>
</button>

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