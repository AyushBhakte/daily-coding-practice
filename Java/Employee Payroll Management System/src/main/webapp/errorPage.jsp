<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    isErrorPage="true"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Error Page</title>


<style>

body {
    font-family: Arial, sans-serif;
    background-color: #f2f2f2;
}

.container {
    width: 700px;
    margin: 80px auto;
    background-color: white;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0 0 10px gray;
    text-align: center;
}

h1 {
    color: #c0392b;
}

.error-box {
    background-color: #f9e6e6;
    padding: 20px;
    margin-top: 20px;
    text-align: left;
    border-radius: 5px;
}

a {
    display: inline-block;
    margin-top: 20px;
    padding: 10px 20px;
    background-color: #333;
    color: white;
    text-decoration: none;
    border-radius: 5px;
}

</style>

</head>


<body>


<div class="container">


<h1>Something Went Wrong!</h1>


<p>
The application encountered an unexpected error.
</p>


<div class="error-box">


<p>

<strong>Exception Type:</strong>

<%= exception.getClass().getName() %>

</p>


<p>

<strong>Error Message:</strong>

<%= exception.getMessage() %>

</p>


<p>

<strong>Detailed Error:</strong>

</p>


<pre>

<%

exception.printStackTrace(
    new java.io.PrintWriter(out)
);

%>

</pre>


</div>


<a href="payroll">
Back to Payroll
</a>


</div>


</body>

</html>