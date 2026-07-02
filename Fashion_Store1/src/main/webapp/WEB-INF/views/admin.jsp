<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="admin-page">

    <div class="admin-header">
        <h1>Admin Dashboard</h1>
        <p>Manage products, users, orders and store activities.</p>
    </div>

    <div class="admin-cards">

        <div class="admin-card">
            <h2><%= request.getAttribute("totalProducts") %></h2>
            <p>Total Products</p>
            <a href="${pageContext.request.contextPath}/admin/products">
                Manage Products
            </a>
        </div>

        <div class="admin-card">
            <h2><%= request.getAttribute("totalUsers") %></h2>
            <p>Total Users</p>
            <a href="${pageContext.request.contextPath}/admin/users">
                Manage Users
            </a>
        </div>

        <div class="admin-card">
            <h2><%= request.getAttribute("totalOrders") %></h2>
            <p>Total Orders</p>
            <a href="${pageContext.request.contextPath}/admin/orders">
                Manage Orders
            </a>
        </div>

        <div class="admin-card">
            <h2>₹<%= request.getAttribute("totalRevenue") %></h2>
            <p>Total Revenue</p>
            <a href="${pageContext.request.contextPath}/admin/orders">
                View Revenue
            </a>
        </div>

    </div>

</section>

</body>
</html>