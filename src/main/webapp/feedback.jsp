<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalstore.model.Feedback" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Feedback</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f8fb; }
        .container { width: 90%; margin: 30px auto; }
        .form-box, table { background: white; padding: 20px; box-shadow: 0 0 10px #ccc; border-radius: 10px; }
        h2 { text-align: center; color: #1e3a5f; }
        input, select, textarea { width: 100%; padding: 10px; margin: 8px 0; box-sizing: border-box; }
        button, .btn { padding: 10px 16px; background-color: #2d89ef; color: white; border: none; border-radius: 6px; text-decoration: none; cursor: pointer; display:inline-block; margin-top:10px; }
        table { width: 100%; border-collapse: collapse; margin-top: 25px; padding: 0; }
        th, td { padding: 12px; border: 1px solid #ddd; text-align: center; }
        th { background-color: #2d89ef; color: white; }
    </style>
</head>
<body>
<jsp:include page="components/navbar.jsp" />
<div class="container">
    <div class="card">
    <h2>Store Feedback</h2>

    <div class="form-box">
        <form action="feedback" method="post">
            <label>Rating</label>
            <select name="rating" required>
                <option value="">Select Rating</option>
                <option value="5">5 - Excellent</option>
                <option value="4">4 - Good</option>
                <option value="3">3 - Average</option>
                <option value="2">2 - Poor</option>
                <option value="1">1 - Very Poor</option>
            </select>
            <label>Category</label>
            <select name="category" required>
                <option value="">Select Category</option>
                <option value="Delivery">Delivery</option>
                <option value="Customer Service">Customer Service</option>
                <option value="Website">Website</option>
                <option value="Packaging">Packaging</option>
                <option value="Overall Experience">Overall Experience</option>
            </select>
            <label>Comment</label>
            <textarea name="comment" rows="4" placeholder="Write your feedback..." required></textarea>

            <button type="submit">Submit Feedback</button>
        </form>
    </div>

    <table>
        <tr>
            <th>ID</th>
            <th>User ID</th>
            <th>Rating</th>
            <th>Category</th>
            <th>Comment</th>
            <th>Date</th>
            <th>Actions</th>
        </tr>

        <%
            List<Feedback> feedbacks = (List<Feedback>) request.getAttribute("feedbacks");

            if (feedbacks != null) {
                for (Feedback feedback : feedbacks) {
        %>
        <tr>
            <td><%= feedback.getFeedbackId() %></td>
            <td><%= feedback.getUserId() %></td>
            <td><%= feedback.getRating() %></td>
            <td><%= feedback.getCategory() %></td>
            <td class="comment-cell"><%= feedback.getComment() %></td>
            <td><%= feedback.getDate() %></td>
            <td>
                <div class="table-actions">
                    <a class="btn btn-success btn-small" href="edit-feedback?id=<%= feedback.getFeedbackId() %>">Edit</a>

                    <form action="feedback-action" method="post"
                          onsubmit="return confirm('Are you sure you want to delete this feedback?');">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="feedbackId" value="<%= feedback.getFeedbackId() %>">
                        <button class="btn btn-danger btn-small" type="submit">Delete</button>
                    </form>
                </div>
            </td>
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