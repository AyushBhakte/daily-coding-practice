<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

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


    /* Main Form Container */

    .delete-container {

        width: 500px;

        padding: 40px;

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


    /* Label */

    label {

        display: block;

        margin-bottom: 10px;

        font-weight: bold;

        font-size: 17px;

    }


    /* Input */

    input {

        width: 80%;

        padding: 11px;

        border: 2px solid goldenrod;

        border-radius: 7px;

        font-size: 16px;

        text-align: center;

        outline: none;

    }


    input:focus {

        box-shadow: 0 0 8px goldenrod;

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

        gap: 15px;

    }

</style>

</head>


<body>


<div class="delete-container">


    <h1>
        🗑️ Delete Member
    </h1>


    <form action="Delete.jsp" method="post">


        <label for="id">
            Enter Member ID
        </label>


        <input type="number"
               name="id"
               id="id"
               required>


        <br><br>


        <button type="submit">
            Delete
        </button>


    </form>


    <div class="button-container">


        <button type="button"
                onclick="location.href='gym_portal.jsp'">

            Back to Portal

        </button>


    </div>


</div>


</body>

</html>