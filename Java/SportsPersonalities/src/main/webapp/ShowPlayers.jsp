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
<title>Show Players</title>

<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Players Details</h2>

<table>
<tr>
   	<th>ID</th>
    <th>Name</th>
    <th>Game</th>
    <th>Jersey Number</th>
    <th>Age</th>
    <th>Achievement</th>
</tr>

<%
PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM players");
ResultSet rs = pstmt.executeQuery();

while(rs.next())
{
%>

<tr>
   <td><%= rs.getInt("id") %></td>
    <td><%= rs.getString("name") %></td>
    <td><%= rs.getString("game") %></td>
    <td><%= rs.getInt("jersey_number") %></td>
    <td><%= rs.getInt("age") %></td>
    <td><%= rs.getString("achievement") %></td>
</tr>


<%
}
rs.close();
pstmt.close();
%>

</table>

<br><br>

<button onclick="location.href='index.html'">Add New Player</button>
<button onclick="location.href='UpdateForm.jsp'">Update Player</button>
<button onclick="location.href='DeleteForm.jsp'">Delete Player</button>

</body>
</html>
