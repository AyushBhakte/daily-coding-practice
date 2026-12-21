<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>E-commerce Dashboard</title>

<style>

    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
    }

    body {
        font-family: Arial, Helvetica, sans-serif;
        background-color: #f5f6fa;
    }

    /* Navbar */
    .navbar {
        width: 600px;
        height: 40px;

        margin: 18px auto 0 auto;

        padding: 0 18px;

        background-color: white;

        display: flex;
        justify-content: space-between;
        align-items: center;

        border-radius: 3px;

        box-shadow: 0px 3px 8px rgba(0, 0, 0, 0.08);
    }


    /* Logo / Portal Name */
    .logo {
        font-size: 13px;
        font-weight: bold;
        color: #1e293b;
    }


    /* Navigation */
    .nav-links {
        display: flex;
        align-items: center;
        gap: 5px;
    }


    .nav-links a {
        text-decoration: none;

        font-size: 9px;

        color: #475569;

        padding: 7px 12px;

        border-radius: 4px;

        transition: 0.2s;
    }


    /* Dashboard Active Button */
    .nav-links a:first-child {
        background-color: #2563eb;
        color: white;
    }


    /* Hover */
    .nav-links a:hover {
        background-color: #eef2ff;
        color: #2563eb;
    }


    /* Keep Dashboard blue even on hover */
    .nav-links a:first-child:hover {
        background-color: #2563eb;
        color: white;
    }


    /* Mobile */
    @media (max-width: 650px) {

        .navbar {
            width: 90%;
        }

    }

</style>

</head>

<body>

    <div class="navbar">

        <h3 class="logo">
            🏬 Smart Bazaar Admin Portal 🛒
        </h3>

        <div class="nav-links">

            <a href="dashboard.jsp">
                Dashboard
            </a>

            <a href="orders.jsp">
                Orders
            </a>

            <a href="reports.jsp">
                Reports
            </a>

        </div>

    </div>

</body>

</html>