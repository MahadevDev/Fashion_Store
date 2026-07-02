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
          href="${pageContext.request.contextPath}/assets/css/product-details.css?v=10">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="details-page">

    <div class="details-card">

        <div class="details-image">

            <img src="${pageContext.request.contextPath}/assets/images/<%= product.getImageUrl() %>"
                 alt="<%= product.getName() %>">

        </div>

        <div class="details-info">

            <h1><%= product.getName() %></h1>

            <h3><%= product.getBrand() %></h3>

            <p class="rating">
                ⭐ 4.3 | 1,245 Ratings
            </p>

            <p class="category">
                Category: Men / Women Fashion
            </p>

            <p class="description">
                <%= product.getDescription() %>
            </p>

            <%
    String name = product.getName().toLowerCase();
%>

<div class="size-section">

    <% if (name.contains("shoe") || name.contains("sneaker")) { %>

        <span>Shoe Size:</span>
        <button type="button">7</button>
        <button type="button">8</button>
        <button type="button">9</button>
        <button type="button">10</button>

    <% } else if (name.contains("sunglass")) { %>

        <span>Frame Size:</span>
        <button type="button">Medium</button>
        <button type="button">Large</button>

    <% } else if (name.contains("bag") || name.contains("handbag")) { %>

        <span>Bag Size:</span>
        <button type="button">Small</button>
        <button type="button">Medium</button>
        <button type="button">Large</button>

    <% } else if (name.contains("watch")) { %>

        <span>Dial Size:</span>
        <button type="button">38mm</button>
        <button type="button">42mm</button>
        <button type="button">45mm</button>

    <% } else { %>

        <span>Size:</span>
        <button type="button">S</button>
        <button type="button">M</button>
        <button type="button">L</button>
        <button type="button">XL</button>

    <% } %>

</div>

            <p class="price">
                ₹<%= product.getPrice() %>
            </p>

            <p class="stock">

                <% if (product.getStock() > 0) { %>

                    In Stock : <%= product.getStock() %>

                <% } else { %>

                    Out Of Stock

                <% } %>

            </p>

            <% if (product.getStock() > 0) { %>

            <div class="product-actions">

                <a class="cart-btn"
                   href="${pageContext.request.contextPath}/add-to-cart?id=<%= product.getId() %>">
                    Add To Cart
                </a>

                <a class="buy-btn"
                   href="${pageContext.request.contextPath}/add-to-cart?id=<%= product.getId() %>&buyNow=true">
                    Buy Now
                </a>

            </div>

            <% } else { %>

            <button class="out-stock-btn" disabled>
                Out Of Stock
            </button>

            <% } %>

            <a class="back-link"
               href="${pageContext.request.contextPath}/products">
                Back to Products
            </a>

        </div>

    </div>

</section>

<script>
    const sizeButtons = document.querySelectorAll(".size-section button");

    sizeButtons.forEach(function(button) {
        button.addEventListener("click", function() {

            sizeButtons.forEach(function(btn) {
                btn.classList.remove("selected-size");
            });

            button.classList.add("selected-size");
        });
    });
</script>
</body>
</html>