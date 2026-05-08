<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.Medicine" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Search Medicine</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 500px;
            margin: 40px auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }

        h2 {
            text-align: center;
            color: #1e3a5f;
        }

        input {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
            box-sizing: border-box;
        }

        button, .link-btn {
            width: 100%;
            padding: 12px;
            background-color: #2d89ef;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
            text-align: center;
            box-sizing: border-box;
            margin-top: 10px;
        }

        button:hover, .link-btn:hover {
            background-color: #1b5fa7;
        }

        .result {
            margin-top: 20px;
            padding: 15px;
            background-color: #f9f9f9;
            border-radius: 8px;
        }

        .error {
            color: red;
            text-align: center;
        }
    </style>
</head>
<body>
<jsp:include page="components/navbar.jsp" />
<div class="container">
    <div class="card">
    <h2>Search Medicine</h2>

    <form action="search-medicine" method="get">
        <input type="text" name="id" placeholder="Enter Medicine ID" required>
        <button type="submit">Search</button>
    </form>

    <%
        Medicine medicine = (Medicine) request.getAttribute("medicine");
        String error = (String) request.getAttribute("error");

        if (medicine != null) {
    %>
    <div class="result">
        <p><strong>ID:</strong> <%= medicine.getId() %></p>
        <p><strong>Name:</strong> <%= medicine.getName() %></p>
        <p><strong>Price:</strong> <%= medicine.getPrice() %></p>
        <p><strong>Stock:</strong> <%= medicine.getStock() %></p>
        <p><strong>Expiry Date:</strong> <%= medicine.getExpiryDate() %></p>
    </div>
    <%
    } else if (error != null) {
    %>
    <p class="error"><%= error %></p>
    <%
        }
    %>

    <a class="link-btn" href="medicines">View Medicines</a>
    <a class="link-btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>