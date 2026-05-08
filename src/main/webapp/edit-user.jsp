<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.User" %>
<%@ page import="com.medicalstore.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit User</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">
    <div class="card form-box">
        <h2>Edit User</h2>

        <%
            User userData = (User) request.getAttribute("userData");

            if (userData != null) {
        %>

        <form action="edit-user" method="post">
            <label>User ID</label>
            <input type="text" name="id" value="<%= userData.getId() %>" readonly>
            <label>Name</label>
            <input type="text" name="name" value="<%= userData.getName() %>" required>
            <label>Email</label>
            <input type="email" name="email" value="<%= userData.getEmail() %>" required>
            <label>Password</label>
            <input type="text" name="password" value="<%= userData.getPassword() %>" required>
            <label>Role</label>
            <select name="role" required>
                <option value="CUSTOMER" <%= "CUSTOMER".equalsIgnoreCase(userData.getRole()) ? "selected" : "" %>>CUSTOMER</option>
                <option value="ADMIN" <%= "ADMIN".equalsIgnoreCase(userData.getRole()) ? "selected" : "" %>>ADMIN</option>
            </select>

            <button class="btn btn-success" type="submit">Update User</button>
        </form>

        <% } else { %>
        <p class="message-error">User not found.</p>
        <% } %>

        <a class="btn" href="users">Back to Users</a>
    </div>
</div>

</body>
</html>