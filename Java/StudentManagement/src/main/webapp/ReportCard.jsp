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

<title>Student Report Card</title>

</head>

<body>

<div align="center">

<h2>Student Report Card</h2>

<%

int id = Integer.parseInt(request.getParameter("id"));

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
        "SELECT s.id, s.roll_no, s.student_name, "
        + "s.email, s.dob, s.gender, s.course, "
        + "s.phone, s.address, "
        + "sm.maths, sm.science, sm.history, "
        + "sm.geography, sm.marathi, sm.english, sm.hindi "
        + "FROM students s "
        + "JOIN student_marks sm "
        + "ON s.id = sm.student_id "
        + "WHERE s.id = ?";


    pstmt = conn.prepareStatement(sql);

    pstmt.setInt(1, id);

    rs = pstmt.executeQuery();


    if(rs.next()) {

        int maths = rs.getInt("maths");
        int science = rs.getInt("science");
        int history = rs.getInt("history");
        int geography = rs.getInt("geography");
        int marathi = rs.getInt("marathi");
        int english = rs.getInt("english");
        int hindi = rs.getInt("hindi");

        double percentage =
            (maths + science + history + geography
            + marathi + english + hindi) / 7.0;

%>

<h3>Student Details</h3>

<table border="1" cellpadding="8" cellspacing="0">

<tr>
    <th>Student ID</th>
    <td><%=rs.getInt("id")%></td>
</tr>

<tr>
    <th>Roll No</th>
    <td><%=rs.getInt("roll_no")%></td>
</tr>

<tr>
    <th>Student Name</th>
    <td><%=rs.getString("student_name")%></td>
</tr>

<tr>
    <th>Email</th>
    <td><%=rs.getString("email")%></td>
</tr>

<tr>
    <th>Date of Birth</th>
    <td><%=rs.getDate("dob")%></td>
</tr>

<tr>
    <th>Gender</th>
    <td><%=rs.getString("gender")%></td>
</tr>

<tr>
    <th>Course</th>
    <td><%=rs.getString("course")%></td>
</tr>

<tr>
    <th>Phone</th>
    <td><%=rs.getString("phone")%></td>
</tr>

<tr>
    <th>Address</th>
    <td><%=rs.getString("address")%></td>
</tr>

</table>

<br><br>

<h3>Marks</h3>

<table border="1" cellpadding="10" cellspacing="0">

<tr>
    <th>Subject</th>
    <th>Marks</th>
</tr>

<tr>
    <td>Maths</td>
    <td><%=maths%></td>
</tr>

<tr>
    <td>Science</td>
    <td><%=science%></td>
</tr>

<tr>
    <td>History</td>
    <td><%=history%></td>
</tr>

<tr>
    <td>Geography</td>
    <td><%=geography%></td>
</tr>

<tr>
    <td>Marathi</td>
    <td><%=marathi%></td>
</tr>

<tr>
    <td>English</td>
    <td><%=english%></td>
</tr>

<tr>
    <td>Hindi</td>
    <td><%=hindi%></td>
</tr>

</table>

<br>

<h3>
    Total Percentage :
    <%=String.format("%.2f", percentage)%>%
</h3>

<p>
    <strong>
        <%=rs.getString("student_name")%>
        performed excellent in the exam with outstanding marks.
    </strong>
</p>

<br>

<a href="showStudents.jsp">
    Back to Students
</a>

<%

    } else {

%>

<h3>Student with ID <%=id%> not found.</h3>

<br>

<a href="viewReportCard.jsp">
    Back to View Report Card
</a>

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

</div>

</body>

</html>