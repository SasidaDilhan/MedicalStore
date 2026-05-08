<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Checkout</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
        }

        .container {
            width: 450px;
            margin: 60px auto;
            background: white;
            padding: 30px;
            text-align: center;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            color: #1e3a5f;
        }

        .message {
            color: green;
            font-size: 18px;
            margin: 20px 0;
        }

        .btn {
            display: block;
            margin: 10px 0;
            padding: 12px;
            background-color: #2d89ef;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .btn:hover {
            background-color: #1b5fa7;
        }
    </style>
</head>
<body>
<jsp:include page="components/navbar.jsp" />
<div class="container">
    <div class="card">
    <h2>Checkout Status</h2>

    <p class="message">${message}</p>

    <a class="btn" href="orders">View Orders</a>
    <a class="btn" href="medicines">Continue Shopping</a>
    <a class="btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>