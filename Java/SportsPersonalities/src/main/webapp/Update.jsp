<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%!
private Connection conn;

public void jspInit(){

    String user="root";
    String pass="root";
    String url="jdbc:mysql://localhost:3306/sports_players";

    try{

        Class.forName("com.mysql.cj.jdbc.Driver");
        conn=DriverManager.getConnection(url,user,pass);

    }catch(Exception e){
        e.printStackTrace();
    }
}

public void jspDestroy(){

    try{
        conn.close();
    }catch(Exception e){
        e.printStackTrace();
    }
}
%>

<%

String id=request.getParameter("id");

PreparedStatement pstmt=
conn.prepareStatement("SELECT * FROM players WHERE id=?");

pstmt.setInt(1,Integer.parseInt(id));

ResultSet rs=pstmt.executeQuery();

if(rs.next()){
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Player</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
<div class="update-container">
<h2>Update Player Details</h2>

<form action="UpdateRecord.jsp" method="post">

<input type="hidden" name="id"
value="<%=rs.getInt("id")%>">

<label>Player Name</label>
<input type="text" name="pname"
value="<%=rs.getString("name")%>">

<br><br>

<label>Game</label>
<input type="text" name="game"
value="<%=rs.getString("game")%>">

<br><br>

<label>Jersey Number</label>
<input type="number" name="num"
value="<%=rs.getInt("jersey_number")%>">

<br><br>

<label>Age</label>
<input type="number" name="age"
value="<%=rs.getInt("age")%>">

<br><br>

<label>Achievement</label>
<input type="text" name="achmnt"
value="<%=rs.getString("achievement")%>">

<br><br>

<button type="submit">
Update Player
</button>
</div>
</form>

</body>
</html>

<%
}
else{
    out.println("<h2>Player ID Not Found!</h2>");
}
%>