<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fashion_store.model.Product" %>

<!DOCTYPE html>
<html>

<head>
    <title>Products - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/products.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="product-page">

    <div class="product-header">
        <h1>All Products</h1>
        <p>Explore our latest fashion collections with premium quality and best prices.</p>
    </div>

    <div class="product-grid">

            <%
                List<Product> products =
                        (List<Product>) request.getAttribute("products");

                if (products != null && !products.isEmpty()) {

                    for (Product product : products) {
            %>

                <a class="product-card"
                   href="${pageContext.request.contextPath}/product-details?id=<%= product.getId() %>">

                    <img src="<%= request.getContextPath() %>/assets/images/<%= product.getImageUrl() %>"
                         alt="<%= product.getName() %>">

                    <div class="product-info">

                        <h3><%= product.getName() %></h3>

                        <p class="brand">
                            <%= product.getBrand() %>
                        </p>

                        <p class="description">
                            <%= product.getDescription() %>
                        </p>

                        <h4>₹<%= product.getPrice() %></h4>

                    </div>

                </a>

            <%
                    }

                } else {
            %>

                <p class="no-products">
                    No products found.
                </p>

            <%
                }
            %>

            </div>

</section>

<jsp:include page="partials/footer.jsp" />

</body>
</html>