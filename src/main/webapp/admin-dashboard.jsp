<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f8fb;
            margin: 0;
        }

        .container {
            width: 90%;
            margin: 30px auto;
        }

        h2 {
            text-align: center;
            color: #1e3a5f;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            text-align: center;
            box-shadow: 0 0 10px #ccc;
        }

        .card h3 {
            color: #2d89ef;
            margin-bottom: 10px;
        }

        .stat-icon {
            display: block;
            width: 88px;
            height: 88px;
            max-width: 88px;
            object-fit: contain;
            margin: 10px auto 12px;
        }

        .card p {
            font-size: 28px;
            font-weight: bold;
            color: #333;
            margin: 8px 0 0;
        }

        .btn {
            display: inline-block;
            margin-top: 25px;
            padding: 12px 18px;
            background-color: #2d89ef;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }
    </style>
</head>

<body>
<jsp:include page="components/navbar.jsp" />

<div class="container">
    <div class="card">
    <h2>Admin Dashboard</h2>

    <div class="cards">

        <div class="card">
            <h3>Total Medicines</h3>
            <img class="stat-icon" src="${pageContext.request.contextPath}/images/total-medicines-card.svg" alt="Total medicines" width="88" height="88">
            <p>${totalMedicines}</p>
        </div>

        <div class="card">
            <h3>Total Orders</h3>
            <img class="stat-icon" src="${pageContext.request.contextPath}/images/total-orders-card.svg" alt="Total orders" width="88" height="88">
            <p>${totalOrders}</p>
        </div>

        <div class="card">
            <h3>Total Feedbacks</h3>
            <img class="stat-icon" src="${pageContext.request.contextPath}/images/total-feedbacks-card.svg" alt="Total feedbacks" width="88" height="88">
            <p>${totalFeedbacks}</p>
        </div>

        <div class="card">
            <h3>Total Revenue</h3>
            <img class="stat-icon" src="${pageContext.request.contextPath}/images/total-revenue-card.svg" alt="Total revenue" width="88" height="88">
            <p>Rs. ${totalRevenue}</p>
        </div>

        <div class="card">
            <h3>Average Rating</h3>
            <img class="stat-icon" src="${pageContext.request.contextPath}/images/average-rating-card.svg" alt="Average rating" width="88" height="88">
            <p>${averageRating}</p>
        </div>

        <div class="card">
            <h3>Low Stock Items</h3>
            <img class="stat-icon" src="${pageContext.request.contextPath}/images/low-stock-card.svg" alt="Low stock items" width="88" height="88">
            <p>${lowStockCount}</p>
        </div>

    </div>
</div>
</div>
</body>
</html>
