<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fashion_store.model.Product" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Products</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-products.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="admin-products-page">

    <div class="admin-products-header">

        <h1>Manage Products</h1>

        <a class="add-product-btn"
   href="${pageContext.request.contextPath}/admin/add-product">
    Add Product
</a>

    </div>

    <div class="admin-product-table">

        <table>

            <thead>

            <tr>
                <th>ID</th>
                <th>Image</th>
                <th>Name</th>
                <th>Brand</th>
                <th>Price</th>
                <th>Actions</th>
            </tr>

            </thead>

            <tbody>

            <%
                List<Product> products =
                        (List<Product>) request.getAttribute("products");

                if (products != null) {

                    for (Product product : products) {
            %>

            <tr>

                <td>
                    <%= product.getId() %>
                </td>

                <td>
                    <img src="<%= request.getContextPath() %>/assets/images/<%= product.getImageUrl() %>"
                         width="80">
                </td>

                <td>
                    <%= product.getName() %>
                </td>

                <td>
                    <%= product.getBrand() %>
                </td>

                <td>
                    ₹<%= product.getPrice() %>
                </td>

                <td>

                    <a class="edit-btn"
                      href="${pageContext.request.contextPath}/admin/edit-product?id=<%= product.getId() %>">
                        Edit
                    </a>

                   <a class="delete-btn"
   href="${pageContext.request.contextPath}/admin/delete-product?id=<%= product.getId() %>"
   onclick="return confirm('Are you sure you want to delete this product?');">
    Delete
</a>

                </td>

            </tr>

            <%
                    }
                }
            %>

            </tbody>

        </table>

    </div>

</section>

</body>
</html>