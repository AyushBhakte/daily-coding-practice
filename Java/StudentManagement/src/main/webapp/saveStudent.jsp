<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%

String rollNo = request.getParameter("rollNo");
String studentName = request.getParameter("studentName");
String email = request.getParameter("email");
String dob = request.getParameter("dob");
String gender = request.getParameter("gender");
String course = request.getParameter("course");
String phone = request.getParameter("phone");
String address = request.getParameter("address");

int maths = Integer.parseInt(request.getParameter("maths"));
int science = Integer.parseInt(request.getParameter("science"));
int history = Integer.parseInt(request.getParameter("history"));
int geography = Integer.parseInt(request.getParameter("geography"));
int marathi = Integer.parseInt(request.getParameter("marathi"));
int english = Integer.parseInt(request.getParameter("english"));
int hindi = Integer.parseInt(request.getParameter("hindi"));

Connection conn = null;

PreparedStatement studentPstmt = null;
PreparedStatement marksPstmt = null;
ResultSet rs = null;

try {

    Class.forName("com.mysql.cj.jdbc.Driver");

    conn = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/student_db",
        "root",
        "root"
    );

    // Start transaction

    conn.setAutoCommit(false);


    // ==============================
    // 1. Insert Student Details
    // ==============================

    String studentSql =
        "INSERT INTO students "
        + "(roll_no, student_name, email, dob, gender, course, phone, address) "
        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    studentPstmt = conn.prepareStatement(
        studentSql,
        Statement.RETURN_GENERATED_KEYS
    );

    studentPstmt.setInt(1, Integer.parseInt(rollNo));
    studentPstmt.setString(2, studentName);
    studentPstmt.setString(3, email);
    studentPstmt.setString(4, dob);
    studentPstmt.setString(5, gender);
    studentPstmt.setString(6, course);
    studentPstmt.setString(7, phone);
    studentPstmt.setString(8, address);

    int result = studentPstmt.executeUpdate();


    // ==============================
    // 2. Get Generated Student ID
    // ==============================

    rs = studentPstmt.getGeneratedKeys();

    int studentId = 0;

    if(rs.next()) {

        studentId = rs.getInt(1);

    }


    // ==============================
    // 3. Insert Student Marks
    // ==============================

    String marksSql =
        "INSERT INTO student_marks "
        + "(student_id, maths, science, history, geography, "
        + "marathi, english, hindi) "
        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    marksPstmt = conn.prepareStatement(marksSql);

    marksPstmt.setInt(1, studentId);
    marksPstmt.setInt(2, maths);
    marksPstmt.setInt(3, science);
    marksPstmt.setInt(4, history);
    marksPstmt.setInt(5, geography);
    marksPstmt.setInt(6, marathi);
    marksPstmt.setInt(7, english);
    marksPstmt.setInt(8, hindi);

    marksPstmt.executeUpdate();


    // ==============================
    // 4. Commit Transaction
    // ==============================

    conn.commit();


    if(result > 0) {

%>

        <h2>Student Registered Successfully!</h2>

        <p>
            Student ID :
            <strong><%=studentId%></strong>
        </p>

        <br>

        <a href="index.jsp">
            Add Another Student
        </a>

        <br><br>

        <a href="showStudents.jsp">
            Show Students
        </a>

<%

    }

} catch(Exception e) {

    // If anything goes wrong, rollback

    if(conn != null) {

        try {
            conn.rollback();
        } catch(Exception ex) {
            ex.printStackTrace();
        }

    }

    out.println("Error : " + e);

} finally {


    if(rs != null)
        rs.close();

    if(studentPstmt != null)
        studentPstmt.close();

    if(marksPstmt != null)
        marksPstmt.close();

    if(conn != null)
        conn.close();

}

%>