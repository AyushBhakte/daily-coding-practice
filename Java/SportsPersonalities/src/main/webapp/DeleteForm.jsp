<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Delete Player</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<div class="delete-container">
<h2>Delete Player</h2>
	
	<form action="Delete.jsp" method="post">
	<label>Enter Player ID</label>
	<input type="number" name="id" required><br><br>
	
	<button type="submit">Delete</button>
	</form><br><br>
	
	<button type="button" onclick="location.href='ShowPlayers.jsp'">Back</button>
	
</div>
</body>
</html>