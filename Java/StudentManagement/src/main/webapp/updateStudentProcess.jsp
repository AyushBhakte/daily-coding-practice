<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%

int id = Integer.parseInt(request.getParameter("id"));

int rollNo = Integer.parseInt(request.getParameter("rollNo"));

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

try {

    Class.forName("com.mysql.cj.jdbc.Driver");

    conn = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/student_db",
        "root",
        "root"
    );

    // Start transaction

    conn.setAutoCommit(false);


    // =====================================
    // 1. Update Student Details
    // =====================================

    String studentSql =
        "UPDATE students SET "
        + "roll_no=?, "
        + "student_name=?, "
        + "email=?, "
        + "dob=?, "
        + "gender=?, "
        + "course=?, "
        + "phone=?, "
        + "address=? "
        + "WHERE id=?";

    studentPstmt = conn.prepareStatement(studentSql);

    studentPstmt.setInt(1, rollNo);
    studentPstmt.setString(2, studentName);
    studentPstmt.setString(3, email);
    studentPstmt.setString(4, dob);
    studentPstmt.setString(5, gender);
    studentPstmt.setString(6, course);
    studentPstmt.setString(7, phone);
    studentPstmt.setString(8, address);
    studentPstmt.setInt(9, id);

    int studentResult = studentPstmt.executeUpdate();


    // =====================================
    // 2. Update Student Marks
    // =====================================

    String marksSql =
        "UPDATE student_marks SET "
        + "maths=?, "
        + "science=?, "
        + "history=?, "
        + "geography=?, "
        + "marathi=?, "
        + "english=?, "
        + "hindi=? "
        + "WHERE student_id=?";

    marksPstmt = conn.prepareStatement(marksSql);

    marksPstmt.setInt(1, maths);
    marksPstmt.setInt(2, science);
    marksPstmt.setInt(3, history);
    marksPstmt.setInt(4, geography);
    marksPstmt.setInt(5, marathi);
    marksPstmt.setInt(6, english);
    marksPstmt.setInt(7, hindi);
    marksPstmt.setInt(8, id);

    int marksResult = marksPstmt.executeUpdate();


    // =====================================
    // 3. Commit Changes
    // =====================================

    if(studentResult > 0 && marksResult > 0) {

        conn.commit();

%>

        <div align="center">

            <h2>Student Updated Successfully!</h2>

            <br>

            <a href="showStudents.jsp">
                Show Students
            </a>

        </div>

<%

    } else {

        conn.rollback();

%>

        <div align="center">

            <h2>Student Not Found</h2>

            <br>

            <a href="showStudents.jsp">
                Back to Students
            </a>

        </div>

<%

    }

} catch(Exception e) {

    if(conn != null) {

        try {
            conn.rollback();
        } catch(Exception ex) {
            ex.printStackTrace();
        }

    }

    out.println("Error : " + e);

} finally {

    if(studentPstmt != null)
        studentPstmt.close();

    if(marksPstmt != null)
        marksPstmt.close();

    if(conn != null)
        conn.close();

}

%>