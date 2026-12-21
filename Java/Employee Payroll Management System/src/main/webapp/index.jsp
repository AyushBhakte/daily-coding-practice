<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Employee Payroll Management</title>

<style>

body {
    font-family: Arial, sans-serif;
    background-color: #f2f2f2;
    margin: 0;
    padding: 0;
}

.container {
    width: 700px;
    margin: 50px auto;
    background-color: white;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0 0 10px gray;
}

h1 {
    text-align: center;
    color: #333;
}

.form-group {
    margin-bottom: 15px;
}

label {
    display: block;
    margin-bottom: 5px;
    font-weight: bold;
}

input {
    width: 100%;
    padding: 10px;
    box-sizing: border-box;
}

button {
    padding: 10px 20px;
    border: none;
    background-color: #333;
    color: white;
    cursor: pointer;
    border-radius: 5px;
}

button:hover {
    background-color: #555;
}

.links {
    margin-top: 20px;
    text-align: center;
}

.links a {
    text-decoration: none;
    margin: 10px;
    color: blue;
}

</style>

</head>

<body>

<div class="container">

    <h1>Employee Payroll & Tax Management System</h1>

    <h2>Add Employee</h2>

    <form action="payroll" method="post">

        <input type="hidden" name="action" value="save">

        <div class="form-group">

            <label>Employee Name</label>

            <input type="text"
                   name="name"
                   required>

        </div>


        <div class="form-group">

            <label>Gross Salary</label>

            <input type="number"
                   name="grossSalary"
                   step="0.01"
                   required>

        </div>


        <button type="submit">
            Add Employee
        </button>

    </form>


    <div class="links">

        <a href="payroll">
            View All Employees
        </a>

        <br><br>

        <a href="payroll?action=error">
            Test Error Handling
        </a>

    </div>

</div>

</body>

</html>