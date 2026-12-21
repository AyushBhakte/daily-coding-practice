<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Car Booking System</title>
</head>
<body>

<h1>Welcome to Bayerische Motoren Werke (BMW)</h1>

<form action="bookingDetails.jsp" method="post">

    <label for="uname">Customer Name:</label>
    <input type="text" id="uname" name="uname" required>
    <br><br>

    <label for="email">Email ID:</label>
    <input type="email" id="email" name="email" required>
    <br><br>

    <label for="car">Select Car:</label>
    <select id="car" name="car">
        <option value="M330i">M330i (High Performance 3 Series, 3.0L Petrol)</option>
        <option value="M5 CS">M5 CS (High Performance 5 Series Competition)</option>
        <option value="Z4">Z4 (Sports Model)</option>
        <option value="i8">i8 (Super Sports Model)</option>
        <option value="X7">X7 (SUV)</option>
        <option value="i7">i7 (Electric Long Wheelbase Sedan)</option>
        <option value="M4">M4 (High Performance 4 Series)</option>
        <option value="720d">720d (7 Series 2.0L Diesel)</option>
    </select>
    <br><br>

    <label for="add">Address:</label>
    <textarea id="add" name="add" rows="3" cols="30" required></textarea>
    <br><br>

    <label for="payment">Select Payment Mode:</label>
    <select id="payment" name="payment">
        <option value="EMI">EMI</option>
        <option value="Bank Transfer">Bank Transfer</option>
        <option value="Cash">Cash</option>
    </select>
    <br><br>

    <button type="submit">Book Now</button>

</form>

</body>
</html>