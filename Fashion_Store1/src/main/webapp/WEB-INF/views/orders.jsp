<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.fashion_store.model.Order" %>
<%@ page import="com.fashion_store.model.OrderItem" %>

<!DOCTYPE html>
<html>
<head>
    <title>Orders - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/css/orders.css?v=5">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="orders-page">

    <div class="orders-header">
        <h1>My Orders</h1>
        <p>Track your recent purchases and delivery status.</p>
    </div>

    <%
        List<Order> orders =
                (List<Order>) request.getAttribute("orders");

        Map<Integer, List<OrderItem>> orderItemsMap =
                (Map<Integer, List<OrderItem>>) request.getAttribute("orderItemsMap");

        if (orders != null && !orders.isEmpty()) {

            for (Order order : orders) {
    %>

    <div class="order-card">

        <div class="order-top">

            <div>
                <h2>Order #<%= order.getOrderId() %></h2>
                <p class="order-date"><%= order.getOrderDate() %></p>
            </div>

            <span class="status-badge">
                <%= order.getStatus() %>
            </span>

        </div>

        <div class="order-info">

            <p><strong>Total:</strong> ₹<%= order.getTotalAmount() %></p>

            <p><strong>Payment:</strong> <%= order.getPaymentMethod() %> / <%= order.getPaymentStatus() %></p>

            <p><strong>Delivery:</strong> <%= order.getDeliveryStatus() %></p>

            <p>
                <strong>Phone:</strong>
                <%= order.getPhone() != null ? order.getPhone() : "Not provided" %>
            </p>

        </div>

        <div class="order-products">

            <h3>Order Items</h3>

            <%
                List<OrderItem> items =
                        orderItemsMap.get(order.getOrderId());

                if (items != null && !items.isEmpty()) {

                    for (OrderItem item : items) {
            %>

            <div class="order-product-row">

                <img src="<%= request.getContextPath() %>/assets/images/<%= item.getImageUrl() %>"
                     alt="<%= item.getProductName() %>">

                <div>
                    <h4><%= item.getProductName() %></h4>
                    <p>Brand: <%= item.getBrand() %></p>
                    <p>Quantity: <%= item.getQuantity() %></p>
                    <p>Price: ₹<%= item.getPrice() %></p>
                    <p>Total: ₹<%= item.getTotalPrice() %></p>
                </div>

            </div>

            <%
                    }

                } else {
            %>

            <p class="no-items">No items found for this order.</p>

            <%
                }
            %>

        </div>

        <% if (!"CANCELLED".equals(order.getStatus())
                && !"DELIVERED".equals(order.getStatus())) { %>

        <a class="cancel-order-btn"
           href="${pageContext.request.contextPath}/cancel-order?id=<%= order.getOrderId() %>"
           onclick="return confirm('Are you sure you want to cancel this order?');">
            Cancel Order
        </a>

        <% } %>

    </div>

    <%
            }

        } else {
    %>

    <div class="empty-orders">
        <h2>No orders found</h2>

        <a href="${pageContext.request.contextPath}/products">
            Start Shopping
        </a>
    </div>

    <%
        }
    %>

</section>

</body>
</html>