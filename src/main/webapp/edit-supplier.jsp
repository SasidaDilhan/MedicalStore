<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.medicalstore.model.Supplier" %>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Supplier</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">
    <div class="card form-box">
        <h2>Edit Supplier</h2>

        <%
            Supplier supplier = (Supplier) request.getAttribute("supplier");

            if (supplier != null) {
        %>

        <form action="edit-supplier" method="post">
            <input type="text" name="id" value="<%= supplier.getId() %>" readonly>
            <input type="text" name="name" value="<%= supplier.getName() %>" required>
            <input type="text" name="company" value="<%= supplier.getCompany() %>" required>
            <input type="text" name="phone" value="<%= supplier.getPhone() %>" required>
            <input type="email" name="email" value="<%= supplier.getEmail() %>" required>

            <button class="btn btn-success" type="submit">Update Supplier</button>
        </form>

        <% } else { %>
        <p class="message-error">Supplier not found.</p>
        <% } %>

        <a class="btn" href="suppliers">Back to Suppliers</a>
    </div>
</div>

</body>
</html>