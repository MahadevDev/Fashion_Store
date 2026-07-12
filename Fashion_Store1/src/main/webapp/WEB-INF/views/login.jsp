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

<!-- SUCCESS POPUP -->
<%
    String successMessage = null;

    if(session != null){
        successMessage =
                (String) session.getAttribute("successMessage");
    }

    if(successMessage != null){
%>

<div id="success-popup" class="success-popup">
    <%= successMessage %>
</div>

<%
        session.removeAttribute("successMessage");
    }
%>

<section class="auth-page">

    <div class="auth-card">

        <h1>Login</h1>

        <p>
            Welcome back! Login to continue shopping with FashionStore.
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

        <!-- LOGIN FORM -->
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

        <!-- DIVIDER -->
        <div class="divider">
            <span>OR</span>
        </div>

        <!-- GOOGLE LOGIN -->
        <div class="social-login">

            <a class="google-login"
               href="${pageContext.request.contextPath}/google-login">

                <img src="https://cdn-icons-png.flaticon.com/512/281/281764.png"
                     alt="Google">

                <span>Continue with Google</span>

            </a>

        </div>

        <!-- REGISTER LINK -->
        <p class="auth-link">
            Don’t have an account?

            <a href="${pageContext.request.contextPath}/register">
                Register
            </a>
        </p>

    </div>

</section>

<!-- AUTO HIDE POPUP -->
<script>
setTimeout(function () {
    let popup = document.getElementById("success-popup");

    if (popup) {
        popup.style.opacity = "0";

        setTimeout(function () {
            popup.style.display = "none";
        }, 500);
    }
}, 3000);
</script>

</body>
</html>