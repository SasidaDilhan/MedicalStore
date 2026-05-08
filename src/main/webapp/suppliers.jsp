<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.medicalstore.model.Supplier" %>

<!DOCTYPE html>
<html>
<head>
    <title>Supplier Management</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<jsp:include page="components/navbar.jsp" />

<div class="container">

    <div class="card form-box">
        <h2>Add Supplier</h2>

        <form action="suppliers" method="post">
            <label>Supplier ID</label>
            <input type="text" name="id"
                   placeholder="Supplier ID (S001)" required>
            <label>Supplier Name</label>
            <input type="text" name="name"
                   placeholder="Supplier Name" required>
            <label>Company Name</label>
            <input type="text" name="company"
                   placeholder="Company Name" required>
            <label>Phone Number</label>
            <input type="text" name="phone"
                   placeholder="Phone Number" required>
            <label>Email</label>
            <input type="email" name="email"
                   placeholder="Email Address" required>

            <button class="btn btn-success" type="submit">
                Add Supplier
            </button>

        </form>
    </div>

    <br>

    <div class="card">
        <h2>Supplier List</h2>

        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Company</th>
                <th>Phone</th>
                <th>Email</th>
                <th>Actions</th>
            </tr>

            <%
                List<Supplier> suppliers =
                        (List<Supplier>) request.getAttribute("suppliers");

                if (suppliers != null) {
                    for (Supplier supplier : suppliers) {
            %>

            <tr>
                <td><%= supplier.getId() %></td>
                <td><%= supplier.getName() %></td>
                <td><%= supplier.getCompany() %></td>
                <td><%= supplier.getPhone() %></td>
                <td><%= supplier.getEmail() %></td>
                <td>
                    <div class="table-actions">
                        <a class="btn btn-success btn-small" href="edit-supplier?id=<%= supplier.getId() %>">Edit</a>

                        <form action="supplier-action" method="post"
                              onsubmit="return confirm('Are you sure you want to delete this supplier?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="supplierId" value="<%= supplier.getId() %>">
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

    </div>

</div>

</body>
</html>