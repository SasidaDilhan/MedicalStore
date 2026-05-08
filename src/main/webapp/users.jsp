<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalstore.model.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">
    <div class="card">
        <h2>User Management</h2>

        <table>
            <tr>
                <th>User ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Role</th>
                <th>Actions</th>
            </tr>

            <%
                List<User> users = (List<User>) request.getAttribute("users");

                if (users != null) {
                    for (User user : users) {
            %>

            <tr>
                <td><%= user.getId() %></td>
                <td><%= user.getName() %></td>
                <td><%= user.getEmail() %></td>
                <td><%= user.getRole() %></td>
                <td>
                    <div class="table-actions">
                        <a class="btn btn-success btn-small" href="edit-user?id=<%= user.getId() %>">Edit</a>

                        <form action="user-action" method="post"
                              onsubmit="return confirm('Are you sure you want to delete this user?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="userId" value="<%= user.getId() %>">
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

        <a class="btn" href="register">Add User</a>
        <a class="btn" href="admin-dashboard">Back to Dashboard</a>
    </div>
</div>

</body>
</html>