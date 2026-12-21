<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    errorPage="errorPage.jsp"%>

<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.DriverManager" %>
<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>

<%

/* =========================================================
   1. SESSION OBJECT
   ========================================================= */

String currentUser =
        (String) session.getAttribute("currentUser");

if (currentUser == null) {

    currentUser = "Admin";

    session.setAttribute("currentUser", currentUser);
}


/* =========================================================
   2. APPLICATION OBJECT
   Read database configuration from web.xml
   ========================================================= */

String dbUrl =
        application.getInitParameter("dbUrl");

String dbUser =
        application.getInitParameter("dbUser");

String dbPassword =
        application.getInitParameter("dbPassword");


/* =========================================================
   3. CONFIG OBJECT
   Read tax rate from web.xml
   ========================================================= */

String taxRateValue =
        config.getInitParameter("taxRate");

double taxRate =
        Double.parseDouble(taxRateValue);


/* =========================================================
   4. PAGECONTEXT OBJECT
   ========================================================= */

pageContext.setAttribute("taxRate", taxRate);

double pageTaxRate =
        (Double) pageContext.getAttribute("taxRate");


/* =========================================================
   5. PAGE OBJECT
   Used to demonstrate the page implicit object.
   It is not displayed on the webpage.
   ========================================================= */

String servletClassName =
        page.getClass().getName();


/* =========================================================
   DATABASE VARIABLES
   ========================================================= */

Class.forName("com.mysql.cj.jdbc.Driver");

Connection conn = null;

PreparedStatement pstmt = null;

ResultSet rs = null;


/* =========================================================
   6. REQUEST OBJECT
   ========================================================= */

String action =
        request.getParameter("action");


/* =========================================================
   CREATE / UPDATE
   ========================================================= */

if ("save".equals(action)) {

    String name =
            request.getParameter("name");

    String salaryValue =
            request.getParameter("grossSalary");

    double grossSalary =
            Double.parseDouble(salaryValue);


    /* =====================================================
       BONUS CALCULATION
       ===================================================== */

    double bonus = 0;


    if (grossSalary > 50000) {

        bonus = grossSalary * 0.10;

    } else {

        bonus = 0;

    }


    /* =====================================================
       NET SALARY CALCULATION
       ===================================================== */

    double tax =
            grossSalary * pageTaxRate;

    double netSalary =
            (grossSalary + bonus) - tax;


    String idValue =
            request.getParameter("id");


    conn =
            DriverManager.getConnection(
                    dbUrl,
                    dbUser,
                    dbPassword
            );


    /* =====================================================
       UPDATE EXISTING EMPLOYEE
       ===================================================== */

    if (idValue != null &&
        !idValue.trim().equals("")) {


        int id =
                Integer.parseInt(idValue);


        String sql =
                "UPDATE employees " +
                "SET name=?, gross_salary=?, bonus=?, net_salary=? " +
                "WHERE id=?";


        pstmt =
                conn.prepareStatement(sql);


        pstmt.setString(1, name);

        pstmt.setDouble(2, grossSalary);

        pstmt.setDouble(3, bonus);

        pstmt.setDouble(4, netSalary);

        pstmt.setInt(5, id);


        pstmt.executeUpdate();


        pstmt.close();

        conn.close();


        /* RESPONSE OBJECT */

        response.sendRedirect("payroll");

        return;
    }


    /* =====================================================
       CREATE NEW EMPLOYEE
       ===================================================== */

    String sql =
            "INSERT INTO employees " +
            "(name, gross_salary, bonus, net_salary) " +
            "VALUES (?, ?, ?, ?)";


    pstmt =
            conn.prepareStatement(sql);


    pstmt.setString(1, name);

    pstmt.setDouble(2, grossSalary);

    pstmt.setDouble(3, bonus);

    pstmt.setDouble(4, netSalary);


    pstmt.executeUpdate();


    pstmt.close();

    conn.close();


    /* RESPONSE OBJECT */

    response.sendRedirect("payroll");

    return;
}


/* =========================================================
   DELETE
   ========================================================= */

if ("delete".equals(action)) {


    String idValue =
            request.getParameter("id");


    int id =
            Integer.parseInt(idValue);


    conn =
            DriverManager.getConnection(
                    dbUrl,
                    dbUser,
                    dbPassword
            );


    String sql =
            "DELETE FROM employees WHERE id=?";


    pstmt =
            conn.prepareStatement(sql);


    pstmt.setInt(1, id);


    pstmt.executeUpdate();


    pstmt.close();

    conn.close();


    /* RESPONSE OBJECT */

    response.sendRedirect("payroll");

    return;
}


/* =========================================================
   ERROR TEST
   ========================================================= */

if ("error".equals(action)) {

    int number = 10;

    int result = number / 0;
}


/* =========================================================
   EDIT OPERATION
   ========================================================= */

String editName = "";

double editSalary = 0;

int editId = 0;

boolean editMode = false;


if ("edit".equals(action)) {


    String editIdValue =
            request.getParameter("id");


    editId =
            Integer.parseInt(editIdValue);


    conn =
            DriverManager.getConnection(
                    dbUrl,
                    dbUser,
                    dbPassword
            );


    String editSql =
            "SELECT * FROM employees WHERE id=?";


    pstmt =
            conn.prepareStatement(editSql);


    pstmt.setInt(1, editId);


    rs =
            pstmt.executeQuery();


    if (rs.next()) {

        editMode = true;

        editName =
                rs.getString("name");

        editSalary =
                rs.getDouble("gross_salary");
    }


    rs.close();

    pstmt.close();

    conn.close();
}

%>


<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Employee Payroll</title>


<style>

body {

    font-family: Arial, sans-serif;

    background-color: #f2f2f2;

    margin: 0;

    padding: 10px;
}


.container {

    width: 100%;

    margin: 0 auto;
}


.header {

    background-color: #333;

    color: white;

    padding: 20px;

    border-radius: 8px;
}


.header h1 {

    margin: 0;
}


.info {

    background-color: white;

    margin-top: 20px;

    padding: 20px;

    border-radius: 8px;
}


table {

    width: 100%;

    border-collapse: collapse;

    background-color: white;

    margin-top: 20px;
}


th {

    background-color: #333;

    color: white;

    padding: 12px;
}


td {

    padding: 10px;

    border: 1px solid #ddd;

    text-align: center;
}


tr:hover {

    background-color: #f5f5f5;
}


.button {

    display: inline-block;

    padding: 7px 12px;

    text-decoration: none;

    border-radius: 5px;

    color: white;

    margin-right: 3px;
}


.add {

    background-color: #27ae60;
}


.delete {

    background-color: #c0392b;
}


.update {

    background-color: #2980b9;
}


.button:hover {

    opacity: 0.85;
}


/* =====================================================
   PAYROLL SUMMARY
   ===================================================== */

.summary {

    background-color: white;

    margin-top: 20px;

    padding: 20px;

    border-radius: 8px;

    box-shadow: 0 0 5px #ddd;
}


.summary h2 {

    margin-top: 0;

    color: #333;
}


.summary-table {

    width: 100%;

    margin-top: 10px;

    border-collapse: collapse;
}


.summary-table td {

    padding: 12px;

    border: 1px solid #ddd;

    text-align: left;
}


.summary-table td:first-child {

    font-weight: bold;

    width: 50%;
}


.summary-table td:last-child {

    text-align: right;

    font-weight: bold;
}


.footer {

    margin-top: 20px;

    background-color: white;

    padding: 20px;

    border-radius: 8px;
}


input {

    padding: 10px;

    width: 300px;

    margin: 5px 0 15px 0;
}


.form-button {

    padding: 10px 20px;

    border: none;

    background-color: #2980b9;

    color: white;

    border-radius: 5px;

    cursor: pointer;
}


.form-button:hover {

    background-color: #1f6391;
}

</style>

</head>


<body>


<div class="container">


<!-- =====================================================
     HEADER
     ===================================================== -->

<div class="header">

<h1>
Employee Payroll & Tax Management System
</h1>

</div>


<!-- =====================================================
     INFORMATION
     ===================================================== -->

<div class="info">

<p>

<strong>Current User:</strong>

<%= currentUser %>

</p>


<p>

<strong>Tax Rate:</strong>

<%= pageTaxRate * 100 %>%

</p>


<p>

<strong>Page Context Tax Rate:</strong>

<%= pageTaxRate %>

</p>

</div>


<br>


<!-- =====================================================
     BUTTONS
     ===================================================== -->

<a href="index.jsp"
   class="button add">

Add Employee

</a>


<a href="payroll?action=error"
   class="button delete">

Test Error

</a>


<!-- =====================================================
     UPDATE FORM
     ===================================================== -->

<%

if (editMode) {

%>

<div class="info">

<h2>Update Employee</h2>


<form action="payroll" method="post">


<input type="hidden"
       name="action"
       value="save">


<input type="hidden"
       name="id"
       value="<%= editId %>">


<label>

<strong>Employee Name:</strong>

</label>

<br>


<input type="text"
       name="name"
       value="<%= editName %>"
       required>

<br>


<label>

<strong>Gross Salary:</strong>

</label>

<br>


<input type="number"
       name="grossSalary"
       step="0.01"
       value="<%= editSalary %>"
       required>

<br>


<button type="submit"
        class="form-button">

Update Employee

</button>


</form>

</div>

<%

}

%>


<!-- =====================================================
     EMPLOYEE TABLE
     ===================================================== -->

<table>

<tr>

<th>ID</th>

<th>Name</th>

<th>Gross Salary</th>

<th>Bonus</th>

<th>Tax</th>

<th>Net Salary</th>

<th>Actions</th>

</tr>


<%

/* =========================================================
   READ OPERATION
   ========================================================= */

conn =
        DriverManager.getConnection(
                dbUrl,
                dbUser,
                dbPassword
        );


String sql =
        "SELECT * FROM employees";


pstmt =
        conn.prepareStatement(sql);


rs =
        pstmt.executeQuery();


boolean hasRecords = false;


/* =========================================================
   PAYROLL SUMMARY VARIABLES
   ========================================================= */

int totalEmployees = 0;

double totalGrossSalary = 0;

double totalBonus = 0;

double totalTax = 0;

double totalNetSalary = 0;


/* =========================================================
   DISPLAY EMPLOYEES
   ========================================================= */

while (rs.next()) {


    hasRecords = true;


    int id =
            rs.getInt("id");


    String name =
            rs.getString("name");


    double grossSalary =
            rs.getDouble("gross_salary");


    double bonus =
            rs.getDouble("bonus");


    double netSalary =
            rs.getDouble("net_salary");


    double tax =
            grossSalary * pageTaxRate;


    /* =====================================================
       CALCULATE PAYROLL SUMMARY
       ===================================================== */

    totalEmployees++;

    totalGrossSalary += grossSalary;

    totalBonus += bonus;

    totalTax += tax;

    totalNetSalary += netSalary;

%>


<tr>


<td>

<%= id %>

</td>


<td>

<%= name %>

</td>


<td>

$<%= String.format("%.2f", grossSalary) %>

</td>


<td>

$<%= String.format("%.2f", bonus) %>

</td>


<td>

$<%= String.format("%.2f", tax) %>

</td>


<td>

$<%= String.format("%.2f", netSalary) %>

</td>


<td>


<a href="payroll?action=edit&id=<%= id %>"
   class="button update">

Update

</a>


<a href="payroll?action=delete&id=<%= id %>"
   class="button delete"
   onclick="return confirm('Are you sure you want to delete this employee?');">

Delete

</a>


</td>


</tr>


<%

}


/* =========================================================
   OUT OBJECT
   ========================================================= */

if (!hasRecords) {

    out.println(
        "<tr>" +
        "<td colspan='7'>" +
        "No employee records found." +
        "</td>" +
        "</tr>"
    );

}


/* =========================================================
   CLOSE DATABASE RESOURCES
   ========================================================= */

rs.close();

pstmt.close();

conn.close();

%>


</table>


<!-- =====================================================
     PAYROLL SUMMARY
     ===================================================== -->

<div class="summary">


<h2>
Payroll Summary
</h2>


<table class="summary-table">


<tr>

<td>
Total Employees
</td>

<td>
<%= totalEmployees %>
</td>

</tr>


<tr>

<td>
Total Gross Salary
</td>

<td>
$<%= String.format("%.2f", totalGrossSalary) %>
</td>

</tr>


<tr>

<td>
Total Performance Bonus
</td>

<td>
$<%= String.format("%.2f", totalBonus) %>
</td>

</tr>


<tr>

<td>
Total Tax Deducted
</td>

<td>
$<%= String.format("%.2f", totalTax) %>
</td>

</tr>


<tr>

<td>
Total Net Salary
</td>

<td>
$<%= String.format("%.2f", totalNetSalary) %>
</td>

</tr>


</table>


</div>


<!-- =====================================================
     PAYROLL INFORMATION
     ===================================================== -->

<div class="footer">


<p>

<strong>
Payroll System Information
</strong>

</p>


<p>

Tax Rate:

<%= pageTaxRate * 100 %>%

</p>


<p>

Bonus Rule:

Employees earning more than $50,000 receive a 10% performance bonus.

</p>


<p>

Net Salary Formula:

(Gross Salary + Bonus) - (Gross Salary × Tax Rate)

</p>


</div>


</div>


</body>

</html>