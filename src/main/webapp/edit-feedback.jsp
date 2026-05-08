<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.Feedback" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Feedback</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">
    <div class="card form-box">
        <h2>Edit Feedback</h2>

        <%
            Feedback feedback = (Feedback) request.getAttribute("feedback");
            if (feedback != null) {
        %>

        <form action="edit-feedback" method="post">
            <input type="hidden" name="feedbackId" value="<%= feedback.getFeedbackId() %>">

            <select name="rating" required>
                <option value="5" <%= feedback.getRating() == 5 ? "selected" : "" %>>5 - Excellent</option>
                <option value="4" <%= feedback.getRating() == 4 ? "selected" : "" %>>4 - Good</option>
                <option value="3" <%= feedback.getRating() == 3 ? "selected" : "" %>>3 - Average</option>
                <option value="2" <%= feedback.getRating() == 2 ? "selected" : "" %>>2 - Poor</option>
                <option value="1" <%= feedback.getRating() == 1 ? "selected" : "" %>>1 - Very Poor</option>
            </select>

            <select name="category" required>
                <option value="Delivery" <%= "Delivery".equalsIgnoreCase(feedback.getCategory()) ? "selected" : "" %>>Delivery</option>
                <option value="Customer Service" <%= "Customer Service".equalsIgnoreCase(feedback.getCategory()) ? "selected" : "" %>>Customer Service</option>
                <option value="Website" <%= "Website".equalsIgnoreCase(feedback.getCategory()) ? "selected" : "" %>>Website</option>
                <option value="Packaging" <%= "Packaging".equalsIgnoreCase(feedback.getCategory()) ? "selected" : "" %>>Packaging</option>
                <option value="Overall Experience" <%= "Overall Experience".equalsIgnoreCase(feedback.getCategory()) ? "selected" : "" %>>Overall Experience</option>
            </select>

            <textarea name="comment" rows="4" required><%= feedback.getComment() %></textarea>

            <button class="btn btn-success" type="submit">Update Feedback</button>
        </form>

        <% } else { %>
        <p class="message-error">Feedback not found.</p>
        <% } %>

        <a class="btn" href="feedback">Back to Feedback</a>
    </div>
</div>

</body>
</html>