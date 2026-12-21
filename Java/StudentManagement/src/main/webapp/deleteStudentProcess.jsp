<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%

int id = Integer.parseInt(request.getParameter("id"));

Connection conn = null;

PreparedStatement marksPstmt = null;
PreparedStatement studentPstmt = null;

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
    // 1. Delete Student Marks
    // =====================================

    String marksSql =
        "DELETE FROM student_marks WHERE student_id=?";

    marksPstmt = conn.prepareStatement(marksSql);

    marksPstmt.setInt(1, id);

    marksPstmt.executeUpdate();


    // =====================================
    // 2. Delete Student Details
    // =====================================

    String studentSql =
        "DELETE FROM students WHERE id=?";

    studentPstmt = conn.prepareStatement(studentSql);

    studentPstmt.setInt(1, id);

    int result = studentPstmt.executeUpdate();


    // =====================================
    // 3. Commit Transaction
    // =====================================

    if(result > 0) {

        conn.commit();

        response.sendRedirect("showStudents.jsp");

    } else {

        conn.rollback();

        out.println("<h2>Student Not Found</h2>");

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

    if(marksPstmt != null)
        marksPstmt.close();

    if(studentPstmt != null)
        studentPstmt.close();

    if(conn != null)
        conn.close();

}

%>