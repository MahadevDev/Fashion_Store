<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Login - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="auth-page">

    <div class="auth-card">

        <h1>Login</h1>

<p>
    Welcome back! Login to continue shopping with FashionStore.
</p>
        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>

        <div class="error-message">
            <%= error %>
        </div>

        <%
            }
        %>

       <form action="${pageContext.request.contextPath}/login"
      method="post">

    <input type="email"
           name="email"
           placeholder="Email Address"
           required>

    <input type="password"
           name="password"
           placeholder="Password"
           required>

    <button type="submit">
        Login
    </button>

</form>

<div class="divider">
    <span>OR</span>
</div>

<div class="social-login">

    <a class="google-login"
       href="${pageContext.request.contextPath}/google-login">

        <img src="https://cdn-icons-png.flaticon.com/512/281/281764.png"
             alt="Google">

        <span>Continue with Google</span>

    </a>

</div>

<p class="auth-link">

    Don’t have an account?

    <a href="${pageContext.request.contextPath}/register">
        Register
    </a>

</p>

           
           
</section>

</body>
</html>