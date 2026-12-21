<%@page import="java.sql.*"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%!
    private Connection conn;

    public void jspInit() {

        String user = "root";
        String pass = "root";
        String url = "jdbc:mysql://localhost:3306/gym_management_system";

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

<%
String id = request.getParameter("id");

String message = "";

PreparedStatement pstmt = conn.prepareStatement(
    "DELETE FROM gym_member WHERE id = ?"
);

pstmt.setInt(1, Integer.parseInt(id));

int row = pstmt.executeUpdate();

pstmt.close();

if(row > 0){

    message = "Member Deleted Successfully.";

}
else{

    message = "No Member Found with ID : " + id;

}

%>
<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Delete Member</title>


<style>

    * {
        box-sizing: border-box;
    }


    body {

        margin: 0;

        padding: 0;

        min-height: 100vh;

        background-color: black;

        font-family: Arial, sans-serif;

        display: flex;

        justify-content: center;

        align-items: center;

    }


    /* Main Container */

    .delete-container {

        width: 550px;

        padding: 45px;

        background-color: white;

        border: 3px solid goldenrod;

        border-radius: 15px;

        box-shadow: 0 0 25px goldenrod;

        text-align: center;

    }


    /* Heading */

    h1 {

        margin-bottom: 30px;

        color: black;

    }


    /* Message */

    .message {

        padding: 15px;

        margin-bottom: 25px;

        border: 2px solid goldenrod;

        border-radius: 8px;

        font-weight: bold;

        color: green;

    }


    /* Buttons */

    button {

        padding: 11px 25px;

        background-color: green;

        color: white;

        border: 2px solid goldenrod;

        border-radius: 7px;

        font-size: 15px;

        font-weight: bold;

        cursor: pointer;

        margin: 5px;

        transition: 0.3s;

    }


    button:hover {

        background-color: darkgreen;

        box-shadow: 0 0 10px goldenrod;

        transform: translateY(-2px);

    }


    /* Button Container */

    .button-container {

        margin-top: 25px;

        display: flex;

        justify-content: center;

        gap: 10px;

        flex-wrap: wrap;

    }

</style>

</head>


<body>


<div class="delete-container">


    <h1>
        🗑️ Member Deleted
    </h1>


    <div class="message">

        <%= message %>

    </div>


    <div class="button-container">


        <button type="button"
                onclick="location.href='show-details.jsp'">

            Show Member

        </button>


        <button type="button"
                onclick="location.href='DeleteForm.jsp'">

            Delete Another Member

        </button>


        <button type="button"
                onclick="location.href='gym_portal.jsp'">

            Back to Portal

        </button>


    </div>


</div>


</body>

</html>