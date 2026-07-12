<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fashion_store.model.Product" %>

<!DOCTYPE html>
<html>
<head>
    <title>Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/products.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbarc.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<!-- SUCCESS POPUP -->
<%
    String successMessage = (String) session.getAttribute("successMessage");

    if(successMessage != null){
%>

<div id="success-popup" class="success-popup">
    <%= successMessage %>
</div>

<%
        session.removeAttribute("successMessage");
    }
%>

<!-- HERO SECTION -->
<section class="hero">
    <div class="hero-content">
        <h1>Discover Latest Fashion</h1>
        <p>Trending collections, premium quality and best prices.</p>

        <a href="${pageContext.request.contextPath}/products" class="shop-btn">
            Shop Now
        </a>
    </div>
</section>

<!-- CATEGORY SECTION -->
<section class="categories">

    <div class="category-header">

        <h2>Shop By Category</h2>

        <p>
            Explore trending fashion collections for men, women, shoes and accessories.
            Discover premium styles, latest arrivals and best quality products at affordable prices.
        </p>

    </div>


    <div class="category-container">


        <!-- MEN -->
        <div class="category-card">

            <h3>Men</h3>

            <p>
                Explore stylish shirts, jeans, t-shirts and fashion collections for men.
            </p>

            <a href="${pageContext.request.contextPath}/products?category=1">
    Explore
</a>
        </div>



        <!-- WOMEN -->
        <div class="category-card">

            <h3>Women</h3>

            <p>
                Discover elegant dresses, tops, handbags and trending collections.
            </p>

            <a href="${pageContext.request.contextPath}/products?category=2">
                Explore
            </a>

        </div>



        <!-- SHOES -->
        <div class="category-card">

            <h3>Shoes</h3>

            <p>
                Find comfortable running shoes, sneakers and premium footwear.
            </p>

            <a href="${pageContext.request.contextPath}/products?category=3">
                Explore
            </a>

        </div>



        <!-- ACCESSORIES -->
        <div class="category-card">

            <h3>Accessories</h3>

            <p>
                Premium watches, belts, wallets and stylish everyday accessories.
            </p>

            <a href="${pageContext.request.contextPath}/products?category=4">
                Explore
            </a>

        </div>


    </div>

</section>

<!-- TRENDING PRODUCTS -->
<section class="products-section">

    <h2>Trending Products</h2>

    <div class="products-container">

        <%
            List<Product> products =
                    (List<Product>) request.getAttribute("products");

            if (products != null && !products.isEmpty()) {

                for (Product product : products) {
        %>

        <div class="product-card">

            <!-- Product Image -->
            <div class="product-image">
                <img src="<%= request.getContextPath() %>/assets/images/<%= product.getImageUrl() %>"
                     alt="<%= product.getName() %>">
            </div>

            <!-- Product Details -->
            <div class="product-info">

                <h3><%= product.getName() %></h3>

                <p class="brand">
                    <%= product.getBrand() %>
                </p>

                <p class="description">
                    <%= product.getDescription() %>
                </p>

                <p class="price">
                    ₹<%= product.getPrice() %>
                </p>

                <p class="stock">
                    Stock: <%= product.getStock() %>
                </p>

            </div>

        </div>

        <%
                }
            } else {
        %>

        <p>No products found.</p>

        <%
            }
        %>

    </div>

</section>

<jsp:include page="partials/footer.jsp" />

<!-- AUTO HIDE POPUP -->
<script>
setTimeout(function () {
    let popup = document.getElementById("success-popup");
    if (popup) {
        popup.style.display = "none";
    }
}, 3000);
</script>

</body>
</html>