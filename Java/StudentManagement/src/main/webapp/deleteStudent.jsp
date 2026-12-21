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

<title>Delete Student</title>

</head>

<body>

<div align="center">

<h2>Delete Student</h2>

<form action="deleteStudent.jsp" method="get">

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
            "SELECT id, roll_no, student_name, email, "
            + "gender, course, phone "
            + "FROM students "
            + "WHERE id=?";

        pstmt = conn.prepareStatement(sql);

        pstmt.setInt(1, id);

        rs = pstmt.executeQuery();

        if(rs.next()) {

%>

<h3>Student Found</h3>

<p>
    Student ID :
    <strong><%=rs.getInt("id")%></strong>
</p>

<p>
    Roll No :
    <strong><%=rs.getInt("roll_no")%></strong>
</p>

<p>
    Student Name :
    <strong><%=rs.getString("student_name")%></strong>
</p>

<p>
    Email :
    <strong><%=rs.getString("email")%></strong>
</p>

<p>
    Gender :
    <strong><%=rs.getString("gender")%></strong>
</p>

<p>
    Course :
    <strong><%=rs.getString("course")%></strong>
</p>

<p>
    Phone :
    <strong><%=rs.getString("phone")%></strong>
</p>

<br>

<form action="deleteStudentProcess.jsp" method="post">

    <input type="hidden"
           name="id"
           value="<%=rs.getInt("id")%>">

    <input type="submit"
           value="Delete Student"
           onclick="return confirm('Are you sure you want to delete this student?');">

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