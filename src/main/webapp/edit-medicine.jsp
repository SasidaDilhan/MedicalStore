<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.Medicine" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Medicine</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
        }

        .container {
            width: 450px;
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

        .message {
            text-align: center;
            color: green;
        }

        .error {
            text-align: center;
            color: red;
        }
    </style>
</head>
<body>
<jsp:include page="components/navbar.jsp" />
<div class="container">
    <div class="card">
    <h2>Edit Medicine</h2>

    <%
        Medicine medicine = (Medicine) request.getAttribute("medicine");
        String message = (String) request.getAttribute("message");
        String error = (String) request.getAttribute("error");

        if (message != null) {
    %>
    <p class="message"><%= message %></p>
    <%
        }

        if (error != null) {
    %>
    <p class="error"><%= error %></p>
    <%
        }

        if (medicine != null) {
    %>

        <form action="edit-medicine" method="post">

            <label>Medicine ID</label>
            <input type="text" name="id"
                   value="<%= medicine.getId() %>" readonly>

            <label>Medicine Name</label>
            <input type="text" name="name"
                   value="<%= medicine.getName() %>" required>

            <label>Price (LKR)</label>
            <input type="text" name="price"
                   value="<%= medicine.getPrice() %>" required>

            <label>Stock Quantity</label>
            <input type="number" name="stock"
                   value="<%= medicine.getStock() %>" required>

            <label>Expiry Date</label>
            <input type="date" name="expiryDate"
                   value="<%= medicine.getExpiryDate() %>" required>

            <button class="btn btn-success" type="submit">
                Update Medicine
            </button>
        </form>

    <%
        }
    %>

    <a class="link-btn" href="medicines">View Medicines</a>
    <a class="link-btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>