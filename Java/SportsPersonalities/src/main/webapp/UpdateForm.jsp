<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Player</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<div class="update-container">
<h2>Update Player Details</h2>

<form action="Update.jsp" method="post">

<label>Enter Player ID</label>
<input type="number" name="id" required>

<br><br>

<button type="submit">Search</button>

</form>

<br><br>
 <div class="btn-row">
<button onclick="location.href='ShowPlayers.jsp'">
Back
</button>
</div>
</div>
</body>
</html>