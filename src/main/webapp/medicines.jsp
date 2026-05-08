<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalstore.model.Medicine" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Medicines</title>
    <link rel="stylesheet" href="css/style.css">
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


        button {
            padding: 8px 12px;
            background-color: #dc3545;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        button:hover {
            background-color: #a71d2a;
        }
    </style>
</head>
<body>

<jsp:include page="components/navbar.jsp" />
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    String role = loggedUser != null ? loggedUser.getRole() : "GUEST";
%>
<div class="container">
    <div class="card">
    <h2>Available Medicines</h2>
        <% if ("ADMIN".equalsIgnoreCase(role)) { %>
        <a class="btn" href="add-medicine">Add Medicine</a>
        <a class="btn" href="search-medicine">Search Medicine</a>

        <% } %>
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Price</th>
            <th>Stock</th>
            <th>Expiry Date</th>

            <% if ("ADMIN".equalsIgnoreCase(role)) { %>
            <th>Action</th>
            <% } %>

            <% if ("CUSTOMER".equalsIgnoreCase(role)) { %>
            <th>Add to Cart</th>
            <% } %>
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
            <td><%= medicine.getExpiryDate() %></td>

            <% if ("ADMIN".equalsIgnoreCase(role)) { %>
            <td>
                <div class="table-actions">
                    <a class="btn btn-success btn-small" href="edit-medicine?id=<%= medicine.getId() %>">Edit</a>

                    <form action="delete-medicine" method="post"
                          onsubmit="return confirm('Are you sure you want to delete this medicine?');">
                        <input type="hidden" name="id" value="<%= medicine.getId() %>">
                        <button class="btn btn-danger btn-small" type="submit">Delete</button>
                    </form>
                </div>
            </td>
            <% } %>

            <% if ("CUSTOMER".equalsIgnoreCase(role)) { %>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="medicineId" value="<%= medicine.getId() %>">
                    <input type="number" name="quantity" value="1" min="1" style="width:60px;">
                    <button class="btn btn-small" type="submit">Add</button>
                </form>
            </td>
            <% } %>
        </tr>
        <%
                }
            }
        %>
    </table>

        <a class="btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>