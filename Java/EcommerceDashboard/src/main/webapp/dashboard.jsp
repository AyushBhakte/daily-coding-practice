<%@ page import="java.util.*"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="errorpage.jsp"%>

<%@taglib prefix="t"
    uri="http://java.sun.com/jsp/jstl/core"%>

<%
    List<String> orders = new ArrayList();

    orders.add("Order #001 — MacBook Air M4 (₹2,00,000)");
    orders.add("Order #002 — iPhone 16 Pro (₹1,18,000)");
    orders.add("Order #003 — AirPods Pro 3 (₹18,000)");
    orders.add("Order #004 — iPad (₹35,000)");
    orders.add("Order #005 — Apple Watch (₹20,000)");

    request.setAttribute("orderList", orders);
    request.setAttribute("totalPrice", 391000);
    request.setAttribute("adminRole", "Manager");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Dashboard</title>

<style>

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: Arial, Helvetica, sans-serif;
    background-color: #f5f6fa;
    color: #172033;
}

/* Main dashboard area */
.dashboard-container {
    width: 600px;
    margin: 10px auto 50px auto;
}

/* Business Overview */
.overview {
    margin-bottom: 15px;
}

.overview h2 {
    font-size: 18px;
    margin-bottom: 6px;
    color: #111827;
}

.overview p {
    font-size: 9px;
    color: #64748b;
}

.overview strong {
    color: #475569;
}


/* Revenue and Role Cards */
.cards {
    display: flex;
    gap: 13px;
    margin-bottom: 18px;
}

.card {
    background-color: white;
    width: 50%;
    height: 67px;

    padding: 14px;

    border: 1px solid #e5e7eb;
    border-radius: 6px;

    box-shadow: 0px 3px 8px rgba(0,0,0,0.06);
}

.card span {
    display: block;

    font-size: 8px;
    color: #64748b;

    text-transform: uppercase;

    margin-bottom: 6px;
}

.revenue {
    font-size: 19px;
    font-weight: bold;
    color: #2563eb;
}

.role {
    font-size: 19px;
    font-weight: bold;
    color: #079681;
}


/* Recent Orders */
.orders-container {
    background-color: white;

    padding: 16px 14px 13px 14px;

    border: 1px solid #e5e7eb;
    border-radius: 6px;

    box-shadow: 0px 3px 8px rgba(0,0,0,0.06);
}

.orders-container h3 {
    font-size: 11px;
    color: #111827;

    margin-bottom: 10px;
}


/* Remove default list design */
.orders-container ul {
    list-style: none;
}


/* Each Order */
.orders-container li {
    height: 28px;

    margin-bottom: 5px;

    background-color: #f7f8fb;

    border-radius: 3px;

    display: flex;
    align-items: center;

    padding: 0 10px;

    font-size: 9px;

    color: #172033;

    position: relative;

    transition: 0.2s;
}


/* Box icon */
.orders-container li::before {
    content: "📦";

    position: absolute;
    left: 10px;

    font-size: 9px;
}


/* Order text on right */
.orders-container li {
    justify-content: flex-end;
}


/* Hover effect */
.orders-container li:hover {
    background-color: #eef2ff;
    transform: translateX(2px);
}


/* Responsive */
@media(max-width: 650px) {

    .dashboard-container {
        width: 90%;
    }

}

@media(max-width: 500px) {

    .cards {
        flex-direction: column;
    }

    .card {
        width: 100%;
    }

}

</style>

</head>


<body>

    <!-- Your Header / Navbar -->
    <%@ include file="index.jsp" %>


    <div class="dashboard-container">

        <!-- Business Overview -->

        <div class="overview">

            <h2>
                Business Overview
            </h2>

            <p>
                System Report Generated on
                <strong><%= new Date() %></strong>
            </p>

        </div>


        <!-- Cards -->

        <div class="cards">

            <!-- Today's Revenue -->

            <div class="card">

                <span>
                    Today's Revenue
                </span>

                <div class="revenue">
                    ₹<t:out value="${totalPrice}"></t:out>
                </div>

            </div>


            <!-- Admin Role -->

            <div class="card">

                <span>
                    Active Admin Role
                </span>

                <div class="role">
                    <t:out value="${adminRole}"></t:out>
                </div>

            </div>

        </div>


        <!-- Recent Orders -->

        <div class="orders-container">

            <h3>
                Recent Orders
            </h3>

            <ul>

                <t:forEach var="od" items="${orderList}">

                    <li>
                        ${od}
                    </li>

                </t:forEach>

            </ul>

        </div>

    </div>

</body>

</html>