<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%!
    private Connection conn;

    public void jspInit() {

        String user = "root";
        String pass = "root";
        String url = "jdbc:mysql://localhost:3306/sports_players";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pass);
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void jspDestroy() {
        try {
            conn.close();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
%>



<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<% 	
String id = request.getParameter("id");
PreparedStatement pstmt =
conn.prepareStatement("DELETE FROM players WHERE id=?");

pstmt.setInt(1,Integer.parseInt(id));
int row = pstmt.executeUpdate();

pstmt.close();

if(row>0){
	out.println("<h2>Player Deleted Successfully.</h2>");
}else{
    out.println("<h2>No Player Found with ID : " + id + "</h2>");

}

%>

<br><br>
<button onclick="location.href='ShowPlayers.jsp'">Show Player</button>
<button onclick="location.href='DeleteForm.jsp'">Delete Another Player</button>

</body>
</html>