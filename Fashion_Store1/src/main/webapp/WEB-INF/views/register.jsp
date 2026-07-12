<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Register - Fashion Store</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/auth.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="auth-page">

    <div class="auth-card">

        <h1>Create Account</h1>

        <p>
            Register to start shopping with FashionStore.
        </p>

        <!-- ERROR MESSAGE -->
        <%
            String error = (String) request.getAttribute("error");

            if(error != null){
        %>

        <div class="error-message">
            <%= error %>
        </div>

        <%
            }
        %>

        <!-- REGISTER FORM -->
        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <input type="text"
                   name="name"
                   placeholder="Full Name"
                   required>

            <input type="email"
                   name="email"
                   placeholder="Email Address"
                   required>

            <input type="password"
                   name="password"
                   placeholder="Password"
                   required>

            <input type="text"
                   name="phone"
                   placeholder="Phone Number"
                   required>

            <button type="submit">
                Register
            </button>

        </form>

        <!-- LOGIN LINK -->
        <p class="auth-link">
            Already have an account?

            <a href="${pageContext.request.contextPath}/login">
                Login
            </a>
        </p>

    </div>

</section>

</body>
</html>