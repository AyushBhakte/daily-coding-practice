<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Update Student</title>

</head>

<body>

<div align="center">

<h2>Update Student</h2>

<form action="updateStudent.jsp" method="get">

    <label>Enter Student ID :</label>

    <input type="number" name="id" required>

    <input type="submit" value="Search Student">

</form>

<br>

<%

String idParameter = request.getParameter("id");

if(idParameter != null && !idParameter.isEmpty()) {

    int id = Integer.parseInt(idParameter);

    Connection conn = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;

    try {

        Class.forName("com.mysql.cj.jdbc.Driver");

        conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student_db",
            "root",
            "root"
        );

        String sql =
            "SELECT s.id, s.roll_no, s.student_name, s.email, "
            + "s.dob, s.gender, s.course, s.phone, s.address, "
            + "sm.maths, sm.science, sm.history, sm.geography, "
            + "sm.marathi, sm.english, sm.hindi "
            + "FROM students s "
            + "JOIN student_marks sm "
            + "ON s.id = sm.student_id "
            + "WHERE s.id=?";

        pstmt = conn.prepareStatement(sql);

        pstmt.setInt(1, id);

        rs = pstmt.executeQuery();

        if(rs.next()) {

%>

<hr>

<h3>Student Details</h3>

<form action="updateStudentProcess.jsp" method="post">

    <input type="hidden"
           name="id"
           value="<%=rs.getInt("id")%>">


    <label>Roll No :</label>

    <input type="number"
           name="rollNo"
           value="<%=rs.getInt("roll_no")%>"
           required>

    <br><br>


    <label>Student Name :</label>

    <input type="text"
           name="studentName"
           value="<%=rs.getString("student_name")%>"
           required>

    <br><br>


    <label>Email :</label>

    <input type="email"
           name="email"
           value="<%=rs.getString("email")%>"
           required>

    <br><br>


    <label>Date of Birth :</label>

    <input type="date"
           name="dob"
           value="<%=rs.getDate("dob")%>"
           required>

    <br><br>


    <label>Gender :</label>

    <input type="radio"
           name="gender"
           value="Male"
           <%= "Male".equals(rs.getString("gender")) ? "checked" : "" %>>
    Male

    <input type="radio"
           name="gender"
           value="Female"
           <%= "Female".equals(rs.getString("gender")) ? "checked" : "" %>>
    Female

    <br><br>


    <label>Course :</label>

    <input type="text"
           name="course"
           value="<%=rs.getString("course")%>"
           required>

    <br><br>


    <label>Phone :</label>

    <input type="tel"
           name="phone"
           value="<%=rs.getString("phone")%>"
           required>

    <br><br>


    <label>Address :</label>

    <textarea name="address"
              rows="3"
              cols="25"
              required><%=rs.getString("address")%></textarea>

    <br><br>


    <h3>Enter Marks</h3>


    <label>Maths :</label>

    <input type="number"
           name="maths"
           value="<%=rs.getInt("maths")%>"
           min="0"
           max="100"
           required>

    <br><br>


    <label>Science :</label>

    <input type="number"
           name="science"
           value="<%=rs.getInt("science")%>"
           min="0"
           max="100"
           required>

    <br><br>


    <label>History :</label>

    <input type="number"
           name="history"
           value="<%=rs.getInt("history")%>"
           min="0"
           max="100"
           required>

    <br><br>


    <label>Geography :</label>

    <input type="number"
           name="geography"
           value="<%=rs.getInt("geography")%>"
           min="0"
           max="100"
           required>

    <br><br>


    <label>Marathi :</label>

    <input type="number"
           name="marathi"
           value="<%=rs.getInt("marathi")%>"
           min="0"
           max="100"
           required>

    <br><br>


    <label>English :</label>

    <input type="number"
           name="english"
           value="<%=rs.getInt("english")%>"
           min="0"
           max="100"
           required>

    <br><br>


    <label>Hindi :</label>

    <input type="number"
           name="hindi"
           value="<%=rs.getInt("hindi")%>"
           min="0"
           max="100"
           required>

    <br><br>


    <input type="submit" value="Update Student">

</form>

<%

        } else {

%>

        <p>
            Student with ID <%=id%> not found.
        </p>

<%

        }

    } catch(Exception e) {

        out.println("Error : " + e);

    } finally {

        if(rs != null)
            rs.close();

        if(pstmt != null)
            pstmt.close();

        if(conn != null)
            conn.close();

    }

}

%>

<br>

<a href="showStudents.jsp">
    Back to Students
</a>

</div>

</body>

</html>