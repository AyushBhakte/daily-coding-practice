<%@page import="java.sql.*"%>

<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>


<%!

private Connection conn;

public void jspInit(){

    String user = "root";
    String pass = "root";
    String url = "jdbc:mysql://localhost:3306/gym_management_system";

    try{

        Class.forName("com.mysql.cj.jdbc.Driver");

        conn = DriverManager.getConnection(url, user, pass);

    }
    catch(Exception e){

        e.printStackTrace();

    }

}


public void jspDestroy(){

    try{

        if(conn != null){
            conn.close();
        }

    }
    catch(Exception e){

        e.printStackTrace();

    }

}

%>


<%

// 1st Implicit Object -> Stores the total registration throughout applications.

int totalRegistrations = 0;

PreparedStatement countStmt = null;
ResultSet countRs = null;

try{

    countStmt = conn.prepareStatement(
        "SELECT COUNT(*) FROM gym_member"
    );

    countRs = countStmt.executeQuery();

    if(countRs.next()){

        totalRegistrations = countRs.getInt(1);

    }

}
finally{

    if(countRs != null){
        countRs.close();
    }

    if(countStmt != null){
        countStmt.close();
    }

}


// 2nd Implicit Object -> Stores the logged in user information

if(session.getAttribute("user") == null){

    session.setAttribute("user", "ADMIN");

}


// Execute database code only after clicking Submit

if(request.getMethod().equalsIgnoreCase("POST")){

    String memberName = request.getParameter("mname");

    String planType = request.getParameter("plantype");

    Long number = 0L;

    Integer fees = 0;


    if(memberName != null && planType != null){

        number = Long.parseLong(
            request.getParameter("mnumber")
        );

        fees = Integer.parseInt(
            request.getParameter("fees")
        );


        PreparedStatement pstmt = conn.prepareStatement(
            "INSERT INTO gym_member " +
            "(member_name,mobile_number,plan_type,fees_paid) " +
            "VALUES(?,?,?,?)"
        );


        try{

            pstmt.setString(1, memberName);

            pstmt.setLong(2, number);

            pstmt.setString(3, planType);

            pstmt.setInt(4, fees);


            int row = pstmt.executeUpdate();


            if(row > 0){

                response.sendRedirect(
                    "gym_portal.jsp?msg=Member+Registered+successfully"
                );

                return;

            }

        }
        finally{

            pstmt.close();

        }

    }

}

%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Member Registration</title>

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

    /* Main Form Container */
    .form-container {
        width: 500px;
        margin: 50px auto;
        padding: 30px 40px;
        background-color: white;
        border: 3px solid goldenrod;
        border-radius: 15px;
        box-shadow: 0 0 20px goldenrod;
    }

    h1 {
        text-align: center;
        color: black;
        margin-bottom: 25px;
    }

    /* User information */
    .info {
        text-align: center;
        margin-bottom: 25px;
    }

    .info strong {
        color: green;
    }

    .total {
        color: green;
        font-weight: bold;
    }

    /* Form */
    form {
        width: 100%;
    }

    label {
        display: block;
        margin-bottom: 8px;
        font-weight: bold;
    }

    input,
    select {
        width: 100%;
        padding: 10px;
        margin-bottom: 18px;
        border: 2px solid goldenrod;
        border-radius: 6px;
        font-size: 15px;
    }

    input:focus,
    select:focus {
        outline: none;
        border-color: green;
    }

    /* Submit Button */
    .submit-button {
        display: block;
        margin: 10px auto 0;
        padding: 10px 30px;
        background-color: green;
        color: white;
        border: 2px solid goldenrod;
        border-radius: 7px;
        font-size: 16px;
        font-weight: bold;
        cursor: pointer;
    }

    .submit-button:hover {
        background-color: darkgreen;
    }

    /* Back Button */
    .back-button {
        display: block;
        width: fit-content;
        margin: 25px auto 0;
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


<div class="form-container">

    <div class="info">

        <p>
            Logged In User :
            <strong>
                <%= session.getAttribute("user") %>
            </strong>
        </p>

        <p class="total">
            Total Registrations :
            <%= totalRegistrations %>
        </p>

    </div>


    <h1>Member Registration Form</h1>


    <form action="register.jsp" method="post">


        <label for="mname">
            Member Name :
        </label>

        <input type="text"
               name="mname"
               id="mname"
               required>


        <label for="mnumber">
            Mobile Number :
        </label>

        <input type="number"
               name="mnumber"
               id="mnumber"
               required>


        <label for="plantype">
            Membership Plan :
        </label>

        <select name="plantype"
                id="plantype">

            <option value="Monthly Plan">
                Monthly Plan
            </option>

            <option value="Annual Plan">
                Annual Plan
            </option>

            <option value="Personal Training">
                Personal Training
            </option>

        </select>


        <label for="fees">
            Fees Paid :
        </label>

        <input type="number"
               name="fees"
               id="fees"
               required>


        <button type="submit"
                class="submit-button">

            Submit

        </button>


    </form>


    <a href="gym_portal.jsp"
       class="back-button">

        Back to Portal

    </a>


</div>


</body>

</html>