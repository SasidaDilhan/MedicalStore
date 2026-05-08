<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalstore.model.CartItem" %>
<%@ page import="com.medicalstore.model.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>Cart</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f8fb; }
        .container { width: 90%; margin: 30px auto; }
        h2 { text-align: center; color: #1e3a5f; }
        table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 0 10px #ccc; }
        th, td { padding: 12px; border: 1px solid #ddd; text-align: center; }
        th { background-color: #2d89ef; color: white; }
        .btn { display: inline-block; margin-top: 20px; padding: 10px 16px; background-color: #2d89ef; color: white; text-decoration: none; border-radius: 6px; border: none; cursor: pointer; }
        .remove { background-color: #dc3545; }
        .update { background-color: #198754; }
        .total { text-align: right; font-size: 20px; margin-top: 20px; font-weight: bold; }
        input[type="number"] { width: 70px; padding: 6px; }
        form { display: inline-block; }
    </style>
</head>
<body>
<jsp:include page="components/navbar.jsp" />
<div class="container">
    <div class="card">
    <h2>Your Cart</h2>

    <table>
        <tr>
            <th>Cart ID</th>
            <th>Medicine ID</th>
            <th>Medicine Name</th>
            <th>Quantity</th>
            <th>Price</th>
            <th>Total</th>
            <th>Actions</th>
        </tr>

        <%
            List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");
            double grandTotal = 0;

            if (cartItems != null) {
                for (CartItem item : cartItems) {
                    grandTotal += item.getTotal();
        %>
        <tr>
            <td><%= item.getCartId() %></td>
            <td><%= item.getMedicineId() %></td>
            <td><%= item.getMedicineName() %></td>
            <td>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="cartId" value="<%= item.getCartId() %>">
                    <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1">
                    <button class="btn btn-success" type="submit">Update</button>
                </form>
            </td>
            <td><%= item.getPrice() %></td>
            <td><%= item.getTotal() %></td>
            <td>
                <form action="cart" method="post" onsubmit="return confirm('Remove this item from cart?');">
                    <input type="hidden" name="action" value="remove">
                    <input type="hidden" name="cartId" value="<%= item.getCartId() %>">
                    <button class="btn btn-danger" type="submit">Remove</button>
                </form>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <div class="total">Grand Total: Rs. <%= grandTotal %></div>

    <form action="checkout" method="post">
        <button class="btn" type="submit">Checkout / Place Order</button>
    </form>

    <a class="btn" href="medicines">Continue Shopping</a>
    <a class="btn" href="home">Back to Home</a>
</div>
</div>
</body>
</html>