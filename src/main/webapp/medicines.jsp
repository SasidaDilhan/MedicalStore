<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalstore.model.Medicine" %>

<!DOCTYPE html>
<html>
<head>
    <title>Medicines</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 90%;
            margin: 30px auto;
        }

        h2 {
            text-align: center;
            color: #1e3a5f;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: white;
            box-shadow: 0 0 10px #ccc;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background-color: #2d89ef;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f9f9f9;
        }

        a {
            display: inline-block;
            margin-top: 20px;
            text-decoration: none;
            background-color: #2d89ef;
            color: white;
            padding: 10px 16px;
            border-radius: 6px;
        }

        a:hover {
            background-color: #1b5fa7;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Available Medicines</h2>
    <a href="add-medicine">Add Medicine</a>
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Price</th>
            <th>Stock</th>
            <th>Expiry Date</th>
        </tr>

        <%
            List<Medicine> medicines = (List<Medicine>) request.getAttribute("medicines");
            if (medicines != null) {
                for (Medicine medicine : medicines) {
        %>
        <tr>
            <td><%= medicine.getId() %></td>
            <td><%= medicine.getName() %></td>
            <td><%= medicine.getPrice() %></td>
            <td><%= medicine.getStock() %></td>
            <td><%= medicine.getExpiryDate() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <a href="home">Back to Home</a>
</div>
</body>
</html>