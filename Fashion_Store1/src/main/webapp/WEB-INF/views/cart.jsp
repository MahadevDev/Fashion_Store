<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fashion_store.model.Product" %>

<%
    List<Product> cart =
            (List<Product>) request.getAttribute("cart");

    double total = 0;
%>

<!DOCTYPE html>
<html>
<head>
    <title>Cart - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/cart.css?v=30">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="cart-page">

    <div class="cart-header">
        <h1>My Cart</h1>
        <p>Your selected products are listed below.</p>
    </div>

    <% if (cart != null && !cart.isEmpty()) { %>

    <form action="${pageContext.request.contextPath}/checkout"
          method="post">

        <div class="cart-container">

            <%
                for (Product product : cart) {
                    total += product.getPrice() * product.getStock();
            %>

            <div class="cart-item">

                <div class="cart-select">
                    <input type="checkbox"
                           name="selectedProducts"
                           value="<%= product.getVariantId() %>"
                           class="product-check"
                           data-price="<%= product.getPrice() * product.getStock() %>">
                </div>

                <div class="cart-image">
                    <img src="<%= request.getContextPath() %>/assets/images/<%= product.getImageUrl() %>"
                         alt="<%= product.getName() %>">
                </div>

                <div class="cart-info">

                    <h3><%= product.getName() %></h3>

                    <p class="cart-brand">
                        Brand: <%= product.getBrand() %>
                    </p>

                    <p class="cart-desc">
                        <%= product.getDescription() %>
                    </p>

                    <div class="quantity-box">

                        <a class="qty-btn"
                           href="<%= request.getContextPath() %>/update-cart?variantId=<%= product.getVariantId() %>&action=minus">
                            -
                        </a>

                        <span class="qty-value">
                            <%= product.getStock() %>
                        </span>

                        <a class="qty-btn"
                           href="<%= request.getContextPath() %>/update-cart?variantId=<%= product.getVariantId() %>&action=plus">
                            +
                        </a>

                    </div>

                    <h4>₹<%= product.getPrice() %></h4>

                    <a class="remove-btn"
                       href="<%= request.getContextPath() %>/remove-from-cart?variantId=<%= product.getVariantId() %>">
                        Remove
                    </a>

                </div>

            </div>

            <%
                }
            %>

        </div>

        <div class="cart-summary">

            <h2>
                Total Amount:
                ₹<span id="totalAmount"><%= total %></span>
            </h2>

            <div class="cart-actions">

                <a class="continue-btn"
                   href="${pageContext.request.contextPath}/products">
                    Continue Shopping
                </a>

                <button type="submit"
                        class="place-order-btn">
                    Checkout
                </button>

            </div>

        </div>

    </form>

    <% } else { %>

    <div class="cart-empty">

        <h2>Your cart is empty</h2>

        <a href="${pageContext.request.contextPath}/products">
            Continue Shopping
        </a>

    </div>

    <% } %>

</section>

<script>
    const checks = document.querySelectorAll(".product-check");
    const totalAmount = document.getElementById("totalAmount");

    if (totalAmount) {
        const originalTotal = parseFloat(totalAmount.innerText);

        checks.forEach(function(cb) {
            cb.addEventListener("change", function() {

                let total = 0;
                let selected = false;

                checks.forEach(function(item) {
                    if (item.checked) {
                        selected = true;
                        total += parseFloat(item.dataset.price);
                    }
                });

                totalAmount.innerText =
                    selected ? total.toFixed(1) : originalTotal.toFixed(1);
            });
        });
    }
</script>

</body>
</html>