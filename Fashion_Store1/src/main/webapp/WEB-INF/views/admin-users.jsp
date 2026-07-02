<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.fashion_store.model.User" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Users</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/navbar.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/admin-users.css">
</head>

<body>

<jsp:include page="partials/navbar.jsp" />

<section class="admin-users-page">

    <h1>Manage Users</h1>
    <%
    String success = (String) session.getAttribute("success");

    if (success != null) {
%>

<div class="success-message">
    <%= success %>
</div>

<%
        session.removeAttribute("success");
    }
%>
<form class="admin-search-form"
      action="${pageContext.request.contextPath}/admin/users"
      method="get">

    <input type="text"
       name="search"
       placeholder="Search users by name, email or phone"
       value="<%= request.getParameter("search") != null ? request.getParameter("search") : "" %>">

    <button type="submit">
        Search
    </button>

</form>
    <div class="admin-users-table">

        <table>

            <thead>

            <tr>

                <th>User ID</th>

                <th>Name</th>

                <th>Email</th>

                <th>Phone</th>

                <th>Role</th>

                <th>Status</th>

                <th>User Control</th>

                <th>Delete</th>

            </tr>

            </thead>

            <tbody>

            <%
                List<User> users =
                        (List<User>) request.getAttribute("users");

                if (users != null && !users.isEmpty()) {

                    for (User user : users) {
            %>

            <tr>

                <td><%= user.getUserId() %></td>

                <td><%= user.getName() %></td>

                <td><%= user.getEmail() %></td>

                <td><%= user.getPhone() %></td>

                <td><%= user.getRole() %></td>

                <td>
                    <%= user.isActive() ? "ACTIVE" : "BLOCKED" %>
                </td>

                <!-- BLOCK / UNBLOCK -->

                <td>

                    <% if (user.isActive()) { %>

                        <a class="block-user-btn"
                           href="${pageContext.request.contextPath}/admin/update-user-status?id=<%= user.getUserId() %>&active=false"
                           onclick="return confirm('Block this user?');">

                            Block

                        </a>

                    <% } else { %>

                        <a class="unblock-user-btn"
                           href="${pageContext.request.contextPath}/admin/update-user-status?id=<%= user.getUserId() %>&active=true"
                           onclick="return confirm('Unblock this user?');">

                            Unblock

                        </a>

                    <% } %>

                </td>

                <!-- DELETE -->

                <td>

                    <a class="delete-user-btn"
                       href="${pageContext.request.contextPath}/admin/delete-user?id=<%= user.getUserId() %>"
                       onclick="return confirm('Are you sure you want to delete this user?');">

                        Delete

                    </a>

                </td>

            </tr>

            <%
                    }

                } else {
            %>

            <tr>

                <td colspan="8">

                    No users found

                </td>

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