<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Student Registration</title>

</head>

<body>

<h2>Student Registration Form</h2>

<form action="saveStudent.jsp" method="post">

<label>Roll No :</label>
<input type="number" name="rollNo" required>
<br><br>

<label>Student Name :</label>
<input type="text" name="studentName" required>
<br><br>

<label>Email :</label>
<input type="email" name="email" required>
<br><br>

<label>Date of Birth :</label>
<input type="date" name="dob" required>
<br><br>

<label>Gender :</label>

<input type="radio" name="gender" value="Male" required>
Male

<input type="radio" name="gender" value="Female">
Female

<br><br>

<label>Course :</label>
<input type="text" name="course" required>
<br><br>

<label>Phone :</label>
<input type="tel" name="phone" required>
<br><br>

<label>Address :</label>
<textarea name="address" rows="3" cols="25" required></textarea>

<br><br>


<h3>Enter Marks</h3>

<label>Maths :</label>
<input type="number" name="maths" min="0" max="100" required>
<br><br>

<label>Science :</label>
<input type="number" name="science" min="0" max="100" required>
<br><br>

<label>History :</label>
<input type="number" name="history" min="0" max="100" required>
<br><br>

<label>Geography :</label>
<input type="number" name="geography" min="0" max="100" required>
<br><br>

<label>Marathi :</label>
<input type="number" name="marathi" min="0" max="100" required>
<br><br>

<label>English :</label>
<input type="number" name="english" min="0" max="100" required>
<br><br>

<label>Hindi :</label>
<input type="number" name="hindi" min="0" max="100" required>
<br><br>

<input type="submit" value="Register Student">

</form>

<br>

<a href="showStudents.jsp">
    Show All Students
</a>

</body>
</html>