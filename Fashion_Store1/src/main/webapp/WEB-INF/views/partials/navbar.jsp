<%@ page import="com.fashion_store.model.User" %>

<div class="navbar">

    <!-- LOGO -->
    <div class="logo">
        FASHION<span>STORE</span>
    </div>

    <!-- SEARCH -->
  <form class="search-container <%= session.getAttribute("user") != null ? "logged-in-search" : "" %>"
      action="${pageContext.request.contextPath}/products"
      method="get">

    <input type="text"
           name="search"
           placeholder="Search for products, brands and more"
           value="<%= request.getParameter("search") != null ? request.getParameter("search") : "" %>">

    <button type="submit">
        Search
    </button>

</form>

</form>
    <!-- MENU -->
    <div class="nav-menu">

        <%
            User loggedUser =
                    (User) session.getAttribute("user");

            String uri = request.getRequestURI();
        %>

        <!-- ADMIN NAVBAR -->
        <%
            if (loggedUser != null &&
                "ADMIN".equals(loggedUser.getRole())) {
        %>

        <a href="${pageContext.request.contextPath}/admin">
            Admin
        </a>

        <a href="#">
            <%= loggedUser.getName() %>
        </a>

        <a href="${pageContext.request.contextPath}/logout">
            Logout
        </a>

        <%
            } else {
        %>

        <!-- NORMAL USER NAVBAR -->

        <a href="${pageContext.request.contextPath}/home">
            Home
        </a>

        <!-- FILTER ONLY PRODUCTS PAGE -->
        <%
            if (uri.contains("/products")) {
        %>

        <div class="filter-dropdown">

            <button class="filter-btn">
                Filter ▼
            </button>

            <div class="filter-content">

                <form action="${pageContext.request.contextPath}/products"
                      method="get">

                    <input type="text"
                           name="search"
                           placeholder="Search products">

                    <select name="category">

                        <option value="0">
                            All Categories
                        </option>

                        <option value="1">
                            Men Clothing
                        </option>

                        <option value="2">
                            Women Clothing
                        </option>

                        <option value="3">
                            Footwear
                        </option>

                        <option value="4">
                            Accessories
                        </option>

                        <option value="5">
                            Sports Wear
                        </option>

                    </select>

                    <input type="number"
                           name="minPrice"
                           placeholder="Min Price">

                    <input type="number"
                           name="maxPrice"
                           placeholder="Max Price">

                    <select name="sort">

                        <option value="latest">
                            Latest
                        </option>

                        <option value="price_low_high">
                            Price Low → High
                        </option>

                        <option value="price_high_low">
                            Price High → Low
                        </option>

                        <option value="name_asc">
                            Name A-Z
                        </option>

                    </select>

                    <button type="submit"
                            class="apply-btn">

                        Apply Filter

                    </button>

                </form>

            </div>

        </div>

        <%
            }
        %>

        <!-- PRODUCTS -->
        <a href="${pageContext.request.contextPath}/products">
            Products
        </a>

        <!-- ONLY LOGGED USER -->
        <%
            if (loggedUser != null) {
        %>

        <a href="${pageContext.request.contextPath}/orders">
            Orders
        </a>

        <a href="${pageContext.request.contextPath}/cart">
            Cart
        </a>

        <a href="#">
           <%= loggedUser.getName().split(" ")[0] %>
        </a>

        <a href="${pageContext.request.contextPath}/logout">
            Logout
        </a>

        <%
            } else {
        %>

        <a href="${pageContext.request.contextPath}/login">
            Login
        </a>

        <%
            }
        %>

        <%
            }
        %>

    </div>

</div>