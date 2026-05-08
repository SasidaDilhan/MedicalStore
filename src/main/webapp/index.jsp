<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>MedicalCenter Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">

    <%
        User user = (User) session.getAttribute("loggedUser");
    %>

    <div class="card">
        <% if (user != null) { %>
        <h1>Welcome, <%= user.getName() %> 👋</h1>
        <p>You are logged in as <b><%= user.getRole() %></b></p>
        <p>Manage medicines, orders, cart, feedback and reports from one place.</p>
        <% } else { %>
        <h1>Welcome to MedicalCenter</h1>
        <p>Please login or register to continue.</p>
        <a class="btn" href="login">Login</a>
        <a class="btn" href="register">Register</a>
        <% } %>
    </div>

    <br>

    <div class="dashboard-grid">

        <div class="dashboard-card">
            <h3>Medicines</h3>
            <img class="dashboard-card-image" src="${pageContext.request.contextPath}/images/medicine-card.svg" alt="Medicine bottle and pills" width="110" height="110">
            <a class="btn" href="medicines">Manage Medicines</a>
        </div>

        <div class="dashboard-card">
            <h3>Cart</h3>
            <img class="dashboard-card-image" src="${pageContext.request.contextPath}/images/cart-card.svg" alt="Shopping cart" width="110" height="110">
            <a class="btn" href="cart">View Cart</a>
        </div>

        <div class="dashboard-card">
            <h3>Orders</h3>
            <img class="dashboard-card-image" src="${pageContext.request.contextPath}/images/orders-card.svg" alt="Order checklist and package" width="110" height="110">
            <a class="btn" href="orders">View Orders</a>
        </div>

        <div class="dashboard-card">
            <h3>Feedback</h3>
            <img class="dashboard-card-image" src="${pageContext.request.contextPath}/images/feedback-card.svg" alt="Feedback chat and thumbs up" width="110" height="110">
            <a class="btn" href="feedback">Give Feedback</a>
        </div>

        <div class="dashboard-card">
            <h3>Account</h3>
            <img class="dashboard-card-image" src="${pageContext.request.contextPath}/images/user-card.svg" alt="User account" width="110" height="110">
            <% if (user != null) { %>
            <a class="btn btn-danger" href="logout">Logout</a>
            <% } else { %>
            <a class="btn" href="login">Login</a>
            <% } %>
        </div>

    </div>

</div>

</body>
</html>
