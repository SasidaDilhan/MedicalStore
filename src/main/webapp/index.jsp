<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Online Medical Store</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 80%;
            margin: 40px auto;
            text-align: center;
        }

        h1 {
            color: #1e3a5f;
        }

        p {
            color: #444;
            font-size: 18px;
        }

        .nav {
            margin-top: 30px;
        }

        .nav a {
            display: inline-block;
            margin: 10px;
            padding: 12px 20px;
            text-decoration: none;
            background-color: #2d89ef;
            color: white;
            border-radius: 8px;
        }

        .nav a:hover {
            background-color: #1b5fa7;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Online Medical Store Management System</h1>
    <p>${message}</p>

    <div class="nav">
        <a href="register.jsp">Register</a>
        <a href="login.jsp">Login</a>
        <a href="medicines">View Medicines</a>
        <a href="orders.jsp">Orders</a>
        <a href="feedback.jsp">Feedback</a>
        <a href="admin-dashboard.jsp">Admin Dashboard</a>
    </div>
</div>
</body>
</html>