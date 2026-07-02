<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.fashion_store.model.Product" %>

<%
    Product product = (Product) request.getAttribute("product");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Product Details</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/product-details.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="details-page">

    <div class="details-card">

        <div class="details-image">
            <img src="<%= request.getContextPath() %>/assets/images/<%= product.getImageUrl() %>"
                 alt="<%= product.getName() %>">
        </div>

        <div class="details-info">

            <h1><%= product.getName() %></h1>

            <h3><%= product.getBrand() %></h3>

            <p class="description">
                <%= product.getDescription() %>
            </p>

            <p class="price">
                ₹<%= product.getPrice() %>
            </p>

            <p class="stock">
                Available Stock: <%= product.getStock() %>
            </p>

            <button>Add To Cart</button>

            <a href="${pageContext.request.contextPath}/products">
                Back to Products
            </a>

        </div>

    </div>

</section>

<jsp:include page="partials/footer.jsp" />

</body>
</html>