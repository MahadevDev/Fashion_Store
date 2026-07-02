<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.fashion_store.model.User" %>

<%
    User user = (User) session.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Profile - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/profile.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="profile-page">

    <div class="profile-card">

        <h1>My Profile</h1>

        <div class="profile-info">
            <p><strong>Name:</strong> <%= user.getName() %></p>
            <p><strong>Email:</strong> <%= user.getEmail() %></p>
            <p><strong>Phone:</strong> <%= user.getPhone() %></p>
            <p><strong>Role:</strong> <%= user.getRole() %></p>
        </div>

        <a href="${pageContext.request.contextPath}/orders">
            My Orders
        </a>

    </div>

</section>

</body>
</html>