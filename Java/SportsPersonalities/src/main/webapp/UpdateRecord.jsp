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
<% 	PreparedStatement pstmt=
conn.prepareStatement(
"UPDATE players SET name=?, game=?, jersey_number=?, age=?, achievement=? WHERE id=?");

pstmt.setString(1,request.getParameter("pname"));
pstmt.setString(2,request.getParameter("game"));
pstmt.setInt(3,Integer.parseInt(request.getParameter("num")));
pstmt.setInt(4,Integer.parseInt(request.getParameter("age")));
pstmt.setString(5,request.getParameter("achmnt"));
pstmt.setInt(6,Integer.parseInt(request.getParameter("id")));

int row=pstmt.executeUpdate();

if(row>0){
    out.println("<h2>Player Updated Successfully.</h2>");
}
else{
    out.println("<h2>Update Failed.</h2>");
}

pstmt.close();
%>

<br><br>
<button onclick="location.href='ShowPlayers.jsp'">Show Player</button>
<button onclick="location.href='UpdateForm.jsp'">Update Another Player</button>

</body>
</html>