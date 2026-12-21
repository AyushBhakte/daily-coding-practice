<%@page import="java.sql.*"%>

<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<%
Connection conn = null;
PreparedStatement pstmt = null;
ResultSet rs = null;

try {

    // Database connection
    String user = "root";
    String pass = "root";
    String url = "jdbc:mysql://localhost:3306/gym_management_system";

    Class.forName("com.mysql.cj.jdbc.Driver");

    conn = DriverManager.getConnection(url, user, pass);


    // Query
    pstmt = conn.prepareStatement(
        "SELECT * FROM gym_member"
    );

    rs = pstmt.executeQuery();

%>


<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>List of Gym Members</title>


<style>

    * {
        box-sizing: border-box;
    }


    body {
        margin: 0;
        padding: 0;
        background-color: black;
        font-family: Arial, sans-serif;
        color: black;
    }


    /* Main Table Container */

    .table-container {

        width: 90%;

        margin: 50px auto;

        padding: 30px;

        background-color: white;

        border: 3px solid goldenrod;

        border-radius: 15px;

        box-shadow: 0 0 20px goldenrod;

    }


    /* Heading */

    h1 {

        text-align: center;

        margin-bottom: 30px;

    }


    /* Table */

    table {

        width: 100%;

        border-collapse: collapse;

        background-color: white;

    }


    /* Table Heading */

    th {

        background-color: black;

        color: white;

        border: 2px solid goldenrod;

        padding: 12px;

        text-align: center;

    }


    /* Table Data */

    td {

        border: 2px solid goldenrod;

        padding: 12px;

        text-align: center;

    }


    /* Hover Effect */

    tr:hover {

        background-color: #fff8dc;

    }


    /* Back Button */

    .back-button {

        display: block;

        width: fit-content;

        margin: 30px auto 0;

        padding: 10px 25px;

        background-color: green;

        color: white;

        border: 2px solid goldenrod;

        border-radius: 7px;

        text-decoration: none;

        font-weight: bold;

    }


    .back-button:hover {

        background-color: darkgreen;

    }


</style>

</head>


<body>


<div class="table-container">


    <h1>
        🏋️ Gym Member Information 🏋️
    </h1>


    <table>

        <tr>

            <th>Sr.No</th>

            <th>Name</th>

            <th>Mobile Number</th>

            <th>Plan</th>

            <th>Fees Paid</th>

        </tr>


        <%

        while(rs.next()) {

        %>


        <tr>

            <td>
                <%= rs.getInt("id") %>
            </td>


            <td>
                <%= rs.getString("member_name") %>
            </td>


            <td>
                <%= rs.getLong("mobile_number") %>
            </td>


            <td>
                <%= rs.getString("plan_type") %>
            </td>


            <td>
                ₹ <%= rs.getInt("fees_paid") %>
            </td>

        </tr>


        <%

        }

        %>

    </table>


    <!-- Back Button -->

    <a href="gym_portal.jsp"
       class="back-button">

        Back to Portal

    </a>


</div>


</body>

</html>


<%

}
catch(Exception e) {

    out.println(
        "<p style='color:red;'>Error : "
        + e.getMessage()
        + "</p>"
    );

}
finally {


    if(rs != null) {

        rs.close();

    }


    if(pstmt != null) {

        pstmt.close();

    }


    if(conn != null) {

        conn.close();

    }

}

%>