<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Medicine</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 420px;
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
            margin-top: 10px;
        }
    </style>
</head>
<body>
<jsp:include page="components/navbar.jsp" />
<div class="container">
    <div class="card">

    <h2>Add Medicine</h2>

    <form action="add-medicine" method="post">
        <input type="text" name="id" placeholder="Medicine ID" required>
        <input type="text" name="name" placeholder="Medicine Name" required>
        <input type="number" step="0.01" name="price" placeholder="Price" required>
        <input type="number" name="stock" placeholder="Stock Quantity" required>
        <input type="text" name="expiryDate" placeholder="Expiry Date (YYYY-MM-DD)" required>
        <button type="submit">Add Medicine</button>
    </form>

    <p class="message">${message}</p>

    <a class="link-btn" href="medicines">View Medicines</a>
    <a class="link-btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>