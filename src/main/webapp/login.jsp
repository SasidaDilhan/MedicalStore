<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
        }

        .container {
            width: 400px;
            margin: 60px auto;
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

        button, .btn {
            width: 100%;
            padding: 12px;
            background-color: #2d89ef;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            text-decoration: none;
            display: block;
            text-align: center;
            box-sizing: border-box;
            margin-top: 10px;
        }

        button:hover, .btn:hover {
            background-color: #1b5fa7;
        }

        .error {
            color: red;
            text-align: center;
        }

        .success {
            color: green;
            text-align: center;
        }
    </style>
</head>
<body>

<div class="container">
    <div class="card">
    <h2>User Login</h2>

    <form action="login" method="post">
        <label>Email</label>
        <input type="email" name="email" placeholder="Email" required>
        <label>Password</label>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
    </form>

    <%
        String error = (String) request.getAttribute("error");
        String message = (String) request.getAttribute("message");

        if (error != null) {
    %>
    <p class="error"><%= error %></p>
    <%
        }

        if (message != null) {
    %>
    <p class="success"><%= message %></p>
    <%
        }
    %>

    <a class="btn" href="register">Create Account</a>
    <a class="btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>