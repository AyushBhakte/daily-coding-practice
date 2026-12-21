<%@page import="java.sql.*"%>

<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<%!
private Connection conn;

public void jspInit() {

    String user = "root";
    String pass = "root";
    String url =
        "jdbc:mysql://localhost:3306/gym_management_system";

    try {

        Class.forName("com.mysql.cj.jdbc.Driver");

        conn = DriverManager.getConnection(
            url, user, pass
        );

    }
    catch(Exception e) {

        e.printStackTrace();

    }
}


public void jspDestroy() {

    try {

        if(conn != null) {
            conn.close();
        }

    }
    catch(Exception e) {

        e.printStackTrace();

    }
}
%>


<%

String id = request.getParameter("id");

String memberName =
    request.getParameter("mname");

String mobileNumber =
    request.getParameter("mnumber");

String planType =
    request.getParameter("plantype");

String fees =
    request.getParameter("fees");


PreparedStatement pstmt = conn.prepareStatement(

    "UPDATE gym_member SET " +
    "member_name = ?, " +
    "mobile_number = ?, " +
    "plan_type = ?, " +
    "fees_paid = ? " +
    "WHERE id = ?"

);


pstmt.setString(1, memberName);

pstmt.setLong(
    2,
    Long.parseLong(mobileNumber)
);

pstmt.setString(3, planType);

pstmt.setInt(
    4,
    Integer.parseInt(fees)
);

pstmt.setInt(
    5,
    Integer.parseInt(id)
);


int row = pstmt.executeUpdate();

pstmt.close();

%>


<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Member Updated</title>


<style>

body {

    margin: 0;

    min-height: 100vh;

    background-color: black;

    font-family: Arial, sans-serif;

    display: flex;

    justify-content: center;

    align-items: center;

}


.container {

    width: 550px;

    padding: 40px;

    background-color: white;

    border: 3px solid goldenrod;

    border-radius: 15px;

    box-shadow: 0 0 25px goldenrod;

    text-align: center;

}


h1 {

    color: green;

    margin-bottom: 25px;

}


.message {

    font-size: 20px;

    font-weight: bold;

    color: green;

    margin-bottom: 30px;

}


.button-container {

    text-align: center;

}


button {

    padding: 12px 22px;

    background-color: green;

    color: white;

    border: 2px solid goldenrod;

    border-radius: 7px;

    font-weight: bold;

    cursor: pointer;

    margin: 8px;

}


button:hover {

    background-color: darkgreen;

    box-shadow: 0 0 10px goldenrod;

}

</style>

</head>


<body>


<div class="container">


<%

if(row > 0) {

%>

    <h1>✅ Member Updated</h1>

    <div class="message">

        Member Updated Successfully.

    </div>


    <div class="button-container">

        <button type="button"
                onclick="location.href='show-details.jsp'">

            Show Details

        </button>


        <button type="button"
                onclick="location.href='UpdateForm.jsp'">

            Update Another Member

        </button>


        <button type="button"
                onclick="location.href='gym_portal.jsp'">

            Back to Portal

        </button>

    </div>


<%

}
else {

%>

    <h1>❌ Update Failed</h1>

    <div class="message"
         style="color:red;">

        No Member Found with ID : <%=id%>

    </div>


    <div class="button-container">

        <button type="button"
                onclick="location.href='UpdateForm.jsp'">

            Try Again

        </button>


        <button type="button"
                onclick="location.href='gym_portal.jsp'">

            Back to Portal

        </button>

    </div>

<%

}

%>


</div>


</body>

</html>