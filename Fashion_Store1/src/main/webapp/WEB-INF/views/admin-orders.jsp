<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fashion_store.model.Order" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Orders</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-orders.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="admin-orders-page">

    <h1>Manage Orders</h1>

    <div class="admin-orders-table">

        <table>
            <thead>
            <tr>
                <th>Order ID</th>
                <th>User ID</th>
                <th>Total</th>
                <th>Payment</th>
                <th>Order Status</th>
                <th>Delivery</th>
                <th>Date</th>
                <th>Action</th>
            </tr>
            </thead>

            <tbody>

            <%
                List<Order> orders = (List<Order>) request.getAttribute("orders");

                if (orders != null && !orders.isEmpty()) {

                    for (Order order : orders) {
            %>

            <tr>
                <td><%= order.getOrderId() %></td>
                <td><%= order.getUserId() %></td>
                <td>₹<%= order.getTotalAmount() %></td>
                <td><%= order.getPaymentMethod() %> / <%= order.getPaymentStatus() %></td>
                <td><%= order.getStatus() %></td>
                <td><%= order.getDeliveryStatus() %></td>
                <td><%= order.getOrderDate() %></td>
               
               <td>

    <form action="${pageContext.request.contextPath}/admin/update-order-status"
          method="post"
          class="status-form">

        <input type="hidden"
               name="orderId"
               value="<%= order.getOrderId() %>">

       <select name="status">
    <option value="PLACED" <%= "PLACED".equals(order.getStatus()) ? "selected" : "" %>>PLACED</option>
    <option value="CONFIRMED" <%= "CONFIRMED".equals(order.getStatus()) ? "selected" : "" %>>CONFIRMED</option>
    <option value="SHIPPED" <%= "SHIPPED".equals(order.getStatus()) ? "selected" : "" %>>SHIPPED</option>
    <option value="DELIVERED" <%= "DELIVERED".equals(order.getStatus()) ? "selected" : "" %>>DELIVERED</option>
    <option value="CANCELLED" <%= "CANCELLED".equals(order.getStatus()) ? "selected" : "" %>>CANCELLED</option>
</select>

<select name="deliveryStatus">
    <option value="PROCESSING" <%= "PROCESSING".equals(order.getDeliveryStatus()) ? "selected" : "" %>>PROCESSING</option>
    <option value="PACKED" <%= "PACKED".equals(order.getDeliveryStatus()) ? "selected" : "" %>>PACKED</option>
    <option value="SHIPPED" <%= "SHIPPED".equals(order.getDeliveryStatus()) ? "selected" : "" %>>SHIPPED</option>
    <option value="OUT_FOR_DELIVERY" <%= "OUT_FOR_DELIVERY".equals(order.getDeliveryStatus()) ? "selected" : "" %>>OUT FOR DELIVERY</option>
    <option value="DELIVERED" <%= "DELIVERED".equals(order.getDeliveryStatus()) ? "selected" : "" %>>DELIVERED</option>
</select>

        <button type="submit">
            Update
        </button>

    </form>

</td>
               
            </tr>

            <%
                    }

                } else {
            %>

            <tr>
                <td colspan="8">No orders found</td>
            </tr>

            <%
                }
            %>

            </tbody>
        </table>

    </div>

</section>

</body>
</html>