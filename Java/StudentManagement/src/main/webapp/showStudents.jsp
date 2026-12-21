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

<title>Student Records</title>

</head>

<body>

<div align="center">

<h2>Student Records</h2>

<table border="1" cellpadding="8" cellspacing="0">

<tr>

    <th>ID</th>
    <th>Roll No</th>
    <th>Student Name</th>
    <th>Email</th>
    <th>Date of Birth</th>
    <th>Gender</th>
    <th>Course</th>
    <th>Phone</th>
    <th>Address</th>

    <th>Maths</th>
    <th>Science</th>
    <th>History</th>
    <th>Geography</th>
    <th>Marathi</th>
    <th>English</th>
    <th>Hindi</th>

</tr>

<%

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
        + "ON s.id = sm.student_id";


    pstmt = conn.prepareStatement(sql);

    rs = pstmt.executeQuery();


    while(rs.next()) {

%>

<tr>

    <td>
        <%=rs.getInt("id")%>
    </td>

    <td>
        <%=rs.getInt("roll_no")%>
    </td>

    <td>
        <%=rs.getString("student_name")%>
    </td>

    <td>
        <%=rs.getString("email")%>
    </td>

    <td>
        <%=rs.getDate("dob")%>
    </td>

    <td>
        <%=rs.getString("gender")%>
    </td>

    <td>
        <%=rs.getString("course")%>
    </td>

    <td>
        <%=rs.getString("phone")%>
    </td>

    <td>
        <%=rs.getString("address")%>
    </td>


    <td>
        <%=rs.getInt("maths")%>
    </td>

    <td>
        <%=rs.getInt("science")%>
    </td>

    <td>
        <%=rs.getInt("history")%>
    </td>

    <td>
        <%=rs.getInt("geography")%>
    </td>

    <td>
        <%=rs.getInt("marathi")%>
    </td>

    <td>
        <%=rs.getInt("english")%>
    </td>

    <td>
        <%=rs.getInt("hindi")%>
    </td>

</tr>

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

%>

</table>


<br><br>


<!-- Buttons below the table -->

<div align="center">

    <a href="updateStudent.jsp">
        <button type="button">
            Update Student
        </button>
    </a>

    &nbsp;&nbsp;&nbsp;

    <a href="deleteStudent.jsp">
        <button type="button">
            Delete Student
        </button>
    </a>

    &nbsp;&nbsp;&nbsp;

    <a href="viewReportCard.jsp">
        <button type="button">
            View Report Card
        </button>
    </a>

</div>


<br><br>


<!-- Add Student link -->

<div align="center">

    <a href="index.jsp">
        Add New Student
    </a>

</div>

</div>

</body>

</html>