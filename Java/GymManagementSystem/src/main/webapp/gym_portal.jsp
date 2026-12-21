<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Universal Fitness</title>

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

    /* Main Welcome Container */

    .portal-container {

        width: 750px;

        padding: 50px 40px;

        background-color: white;

        border: 3px solid goldenrod;

        border-radius: 20px;

        box-shadow: 0 0 25px goldenrod;

        text-align: center;
    }

    /* Heading */

    h1 {

        margin-bottom: 15px;

        color: black;

        font-size: 32px;
    }

    /* Subtitle */

    .subtitle {

        color: #555;

        font-size: 18px;

        margin-bottom: 40px;
    }

    /* Buttons */

    .button-container {

        display: flex;

        justify-content: center;

        gap: 20px;

        flex-wrap: wrap;
    }

    .portal-button {

        display: inline-block;

        padding: 12px 25px;

        background-color: green;

        color: white;

        border: 2px solid goldenrod;

        border-radius: 8px;

        text-decoration: none;

        font-size: 16px;

        font-weight: bold;

        transition: 0.3s;
    }

    .portal-button:hover {

        background-color: darkgreen;

        transform: translateY(-2px);

        box-shadow: 0 0 10px goldenrod;
    }

    /* Success Message */

    .success-message {

        color: green;

        font-weight: bold;

        margin-bottom: 20px;
    }

    /* Footer */

    .footer {

        margin-top: 40px;

        color: #777;

        font-size: 14px;
    }

</style>

</head>


<body>


<%

String msg = request.getParameter("msg");

%>


<div class="portal-container">


    <%

    if(msg != null && !msg.trim().isEmpty()){

    %>

        <div class="success-message">

            <%= msg %>

        </div>

    <%

    }

    %>


    <h1>
        🏋️‍♂️ Universal Fitness 🏋️‍♂️
    </h1>


    <p class="subtitle">
        Management Portal
    </p>


    <div class="button-container">


        <a href="register.jsp"
           class="portal-button">

            Register Member

        </a>


        <a href="show-details.jsp"
           class="portal-button">

            Show Details

        </a>


        <a href="FeesStructure.jsp"
           class="portal-button">

            Membership Plans

        </a>
		
			<a href="UpdateForm.jsp"
           class="portal-button">

            Update Member

        </a>
				
		<a href="DeleteForm.jsp" 
			class="portal-button">
  		  	
  		  	Delete Member
		</a>
				
    </div>


    <div class="footer">

        Manage your gym members easily and efficiently.

    </div>


</div>


</body>

</html>