<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalstore.model.Order" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Orders</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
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
            background: white;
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

        .btn {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 16px;
            background-color: #2d89ef;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .pending {
            color: orange;
            font-weight: bold;
        }

        .completed {
            color: green;
            font-weight: bold;
        }

        .cancelled {
            color: red;
            font-weight: bold;
        }

        .empty {
            text-align: center;
            margin-top: 30px;
            font-size: 18px;
            color: #555;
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
    <h2>Order History</h2>

    <%
        List<Order> orders = (List<Order>) request.getAttribute("orders");

        if (orders == null || orders.isEmpty()) {
    %>
    <div class="empty">No orders found.</div>
    <%
    } else {
    %>

    <table>
        <tr>
            <th>Order ID</th>
            <th>User ID</th>
            <th>Medicine ID</th>
            <th>Quantity</th>
            <th>Total Price</th>
            <th>Status</th>
            <% if ("ADMIN".equalsIgnoreCase(role)) { %>
            <th>Actions</th>
            <% } %>
        </tr>

        <%
            for (Order order : orders) {
                String statusClass = "pending";

                if ("COMPLETED".equalsIgnoreCase(order.getStatus())) {
                    statusClass = "completed";
                } else if ("CANCELLED".equalsIgnoreCase(order.getStatus())) {
                    statusClass = "cancelled";
                }
        %>

        <tr>
            <td><%= order.getOrderId() %></td>
            <td><%= order.getUserId() %></td>
            <td><%= order.getMedicineId() %></td>
            <td><%= order.getQuantity() %></td>
            <td>Rs. <%= order.getTotalPrice() %></td>
            <td class="<%= statusClass %>"><%= order.getStatus() %></td>
            <% if ("ADMIN".equalsIgnoreCase(role)) { %>
            <td>
                <div class="action-cell">
                    <form action="order-action" method="post">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="orderId" value="<%= order.getOrderId() %>">

                        <select name="status">
                            <option value="PENDING" <%= "PENDING".equalsIgnoreCase(order.getStatus()) ? "selected" : "" %>>PENDING</option>
                            <option value="CONFIRMED" <%= "CONFIRMED".equalsIgnoreCase(order.getStatus()) ? "selected" : "" %>>CONFIRMED</option>
                            <option value="COMPLETED" <%= "COMPLETED".equalsIgnoreCase(order.getStatus()) ? "selected" : "" %>>COMPLETED</option>
                            <option value="CANCELLED" <%= "CANCELLED".equalsIgnoreCase(order.getStatus()) ? "selected" : "" %>>CANCELLED</option>
                        </select>

                        <button class="btn btn-success btn-small" type="submit">Update</button>
                    </form>

                    <form action="order-action" method="post"
                          onsubmit="return confirm('Are you sure you want to delete this order?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="orderId" value="<%= order.getOrderId() %>">
                        <button class="btn btn-danger btn-small" type="submit">Delete</button>
                    </form>
                </div>
            </td>
            <% } %>
        </tr>

        <%
            }
        %>
    </table>

    <%
        }
    %>

    <a class="btn" href="medicines">Continue Shopping</a>
    <a class="btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>