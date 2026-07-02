<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.fashion_store.model.Product" %>

<%
    Product product = (Product) request.getAttribute("product");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Product</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-form.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="admin-form-page">

    <div class="admin-form-card">

        <h1>Edit Product</h1>

        <form action="${pageContext.request.contextPath}/admin/edit-product"
              method="post">

            <input type="hidden"
                   name="id"
                   value="<%= product.getId() %>">

            <input type="text"
                   name="name"
                   value="<%= product.getName() %>"
                   required>

            <input type="text"
                   name="brand"
                   value="<%= product.getBrand() %>"
                   required>

            <textarea name="description" required><%= product.getDescription() %></textarea>

            <input type="number"
                   name="price"
                   value="<%= product.getPrice() %>"
                   required>

            <input type="number"
                   name="categoryId"
                   value="<%= product.getCategoryId() %>"
                   required>

            <input type="text"
                   name="imageUrl"
                   value="<%= product.getImageUrl() %>"
                   required>

            <button type="submit">
                Update Product
            </button>

        </form>

    </div>

</section>

</body>
</html>