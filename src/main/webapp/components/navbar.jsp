<%@ page import="com.medicalstore.model.User" %>

<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    String role = loggedUser != null ? loggedUser.getRole() : "GUEST";
%>

<div class="navbar">
    <h2>MedicalCenter</h2>
    <div>
        <a href="home">Home</a>
        <a href="medicines">Medicines</a>

        <% if ("CUSTOMER".equalsIgnoreCase(role)) { %>
        <a href="cart">Cart</a>
        <% } %>

        <a href="orders">Orders</a>
        <a href="feedback">Feedback</a>

        <% if ("ADMIN".equalsIgnoreCase(role)) { %>
        <a href="users">Users</a>
        <a href="suppliers">Suppliers</a>
        <a href="admin-dashboard">Dashboard</a>
        <% } %>

        <% if (loggedUser != null) { %>
        <a href="logout">Logout</a>
        <% } else { %>
        <a href="login">Login</a>
        <a href="register">Register</a>
        <% } %>
    </div>
</div>