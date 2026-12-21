<%@page import="java.sql.*"%>

<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Membership Plans</title>


<style>

/* =========================
   BODY
========================= */

body {

    margin: 0;

    min-height: 100vh;

    background-color: black;

    font-family: Arial, sans-serif;

    display: flex;

    justify-content: center;

    align-items: center;

}


/* =========================
   MAIN CONTAINER
========================= */

.container {

    width: 900px;

    padding: 35px;

    background-color: white;

    border: 3px solid goldenrod;

    border-radius: 15px;

    box-shadow: 0 0 25px goldenrod;

}


/* =========================
   HEADING
========================= */

h1 {

    text-align: center;

    margin-bottom: 30px;

    color: black;

}


/* =========================
   TABLE
========================= */

table {

    width: 100%;

    border-collapse: collapse;

    text-align: center;

}


/* TABLE BORDER */

th,
td {

    border: 2px solid goldenrod;

    padding: 15px;

}


/* TABLE HEADER */

th {

    background-color: black;

    color: white;

    font-size: 18px;

}


/* TABLE ROW */

tr:hover td {

    background-color: #fff8dc;

}


/* =========================
   PLAN HOVER
========================= */

.plan {

    position: relative;

    color: green;

    font-weight: bold;

    cursor: pointer;

}


/* =========================
   FACILITIES POPUP
========================= */

.facilities {

    display: none;

    position: absolute;

    left: 50%;

    transform: translateX(-50%);

    bottom: 100%;

    width: 250px;

    padding: 15px;

    margin-bottom: 10px;

    background-color: black;

    color: white;

    border: 2px solid goldenrod;

    border-radius: 10px;

    box-shadow: 0 0 15px goldenrod;

    z-index: 10;

    text-align: left;

}


/* SHOW FACILITIES */

.plan:hover .facilities {

    display: block;

}


/* =========================
   BUTTON
========================= */

.button-container {

    text-align: center;

    margin-top: 30px;

}


button {

    padding: 11px 25px;

    background-color: green;

    color: white;

    border: 2px solid goldenrod;

    border-radius: 7px;

    font-weight: bold;

    cursor: pointer;

    margin: 5px;

}


button:hover {

    background-color: darkgreen;

    box-shadow: 0 0 10px goldenrod;

}

</style>

</head>


<body>


<div class="container">


<h1>🏋️‍♂️ Membership Plans 🏋️‍♂️</h1>


<table>

<thead>

<tr>

    <th>Plan</th>

    <th>Duration</th>

    <th>Fees</th>

</tr>

</thead>


<tbody>


<%

Connection conn = null;

PreparedStatement pstmt = null;

ResultSet rs = null;


try {

    String user = "root";

    String pass = "root";

    String url =
        "jdbc:mysql://localhost:3306/gym_management_system";


    Class.forName(
        "com.mysql.cj.jdbc.Driver"
    );


    conn = DriverManager.getConnection(
        url,
        user,
        pass
    );


    pstmt = conn.prepareStatement(

        "SELECT * FROM fees_structure " +
        "ORDER BY id"

    );


    rs = pstmt.executeQuery();


    while(rs.next()) {

%>


<tr>


<td>


<div class="plan">

    <%=rs.getString("plan_name")%>


    <div class="facilities">

        <strong>Facilities</strong>

        <br><br>

        <%=rs.getString("facilities")%>

    </div>


</div>


</td>


<td>

    <%=rs.getString("duration")%>

</td>


<td>

    ₹ <%=rs.getInt("fees")%>

</td>


</tr>


<%

    }

}

catch(Exception e) {

%>


<tr>

<td colspan="3">

    <p style="color:red;">

        Error :
        <%=e.getMessage()%>

    </p>

</td>

</tr>


<%

}

finally {


    try {

        if(rs != null)
            rs.close();

        if(pstmt != null)
            pstmt.close();

        if(conn != null)
            conn.close();

    }

    catch(Exception e) {

        e.printStackTrace();

    }

}

%>


</tbody>

</table>


<div class="button-container">


<button
    type="button"
    onclick="location.href='gym_portal.jsp'">

    Back to Portal

</button>


</div>


</div>


</body>

</html>