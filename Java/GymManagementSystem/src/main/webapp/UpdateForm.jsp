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
            url,
            user,
            pass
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

String memberName = "";
String mobileNumber = "";
String planType = "";
String feesPaid = "";

boolean memberFound = false;


// =====================================
// FETCH MEMBER DETAILS
// =====================================

if(id != null && !id.trim().isEmpty()) {

    PreparedStatement pstmt = conn.prepareStatement(
        "SELECT * FROM gym_member WHERE id = ?"
    );

    pstmt.setInt(
        1,
        Integer.parseInt(id)
    );

    ResultSet rs = pstmt.executeQuery();


    if(rs.next()) {

        memberFound = true;

        memberName =
            rs.getString("member_name");

        mobileNumber =
            rs.getString("mobile_number");

        planType =
            rs.getString("plan_type");

        feesPaid =
            rs.getString("fees_paid");
    }

    rs.close();
    pstmt.close();
}

%>


<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Update Member</title>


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

	text-align: center;
	
    color: black;

    margin-bottom: 30px;

}


label {
    display: block;

    text-align: center;

    font-weight: bold;

    margin-top: 15px;
    
    margin-bottom: 10px;}


input,
select {
    
    width: 80%;

    box-sizing: border-box;

    padding: 11px;

    border: 2px solid goldenrod;

    border-radius: 7px;
	
	text-align: center;

    font-size: 16px;
    }


input:focus,
select:focus {

	outline: none;
	
    box-shadow: 0 0 8px goldenrod;

}


.button-container {

    display: flex;

    justify-content: center;
    
    align-items: center;

    gap: 10px;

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


.error {

    color: red;

    text-align: center;

    font-weight: bold;

    margin-bottom: 20px;

}

</style>

</head>


<body>


<div class="container">


<%
if(id == null || id.trim().isEmpty()) {
%>

    <!-- ============================= -->
    <!-- ENTER MEMBER ID FORM -->
    <!-- ============================= -->

    <h1>✏️ Update Member</h1>

    <form action="UpdateForm.jsp" method="get">

        <label for="id">
            Enter Member ID
        </label>

        <input type="number"
               name="id"
               id="id"
               required>

        <div class="button-container">

            <button type="submit">
                Search Member
            </button>

            <button type="button"
                    onclick="location.href='gym_portal.jsp'">
                Back
            </button>

        </div>

    </form>


<%
}
else if(!memberFound) {
%>

    <!-- ============================= -->
    <!-- MEMBER NOT FOUND -->
    <!-- ============================= -->

    <h1>❌ Member Not Found</h1>

    <p class="error">
        No Member Found with ID : <%=id%>
    </p>

    <div class="button-container">

        <button type="button"
                onclick="location.href='UpdateForm.jsp'">
            Try Again
        </button>

        <button type="button"
                onclick="location.href='gym_portal.jsp'">
            Back
        </button>

    </div>


<%
}
else {
%>

    <!-- ============================= -->
    <!-- MEMBER DETAILS FORM -->
    <!-- ============================= -->

    <h1>✏️ Update Member Details</h1>


    <form action="Update.jsp" method="post">


        <label>
            Member ID
        </label>

        <input type="number"
               name="id"
               value="<%=id%>"
               readonly>


        <label>
            Member Name
        </label>

        <input type="text"
               name="mname"
               value="<%=memberName%>"
               required>


        <label>
            Mobile Number
        </label>

        <input type="number"
               name="mnumber"
               value="<%=mobileNumber%>"
               required>


        <label>
            Membership Plan
        </label>

        <select name="plantype">

            <option value="Monthly Plan"
                <%= "Monthly Plan".equals(planType)
                    ? "selected" : "" %>>
                Monthly Plan
            </option>


            <option value="Annual Plan"
                <%= "Annual Plan".equals(planType)
                    ? "selected" : "" %>>
                Annual Plan
            </option>


            <option value="Personal Training"
                <%= "Personal Training".equals(planType)
                    ? "selected" : "" %>>
                Personal Training
            </option>

        </select>


        <label>
            Fees Paid
        </label>

        <input type="number"
               name="fees"
               value="<%=feesPaid%>"
               required>


        <div class="button-container">

            <button type="submit">
                Update Member
            </button>

            <button type="button"
                    onclick="location.href='gym_portal.jsp'">
                Back
            </button>

        </div>


    </form>

<%
}
%>


</div>

</body>

</html>