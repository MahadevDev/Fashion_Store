package com.fashion_store.controller;

import com.fashion_store.dao.UserDAO;
import com.fashion_store.dao.impl.UserDAOImpl;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users")
public class AdminUsersServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User admin =
                (User) session.getAttribute("user");

        if (admin == null ||
                !"ADMIN".equals(admin.getRole())) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        String search = request.getParameter("search");

        List<User> users;

        if (search != null && !search.trim().isEmpty()) {
            users = userDAO.searchUsersByName(search);
        } else {
            users = userDAO.getAllUsers();
        }

        request.setAttribute("users", users);

        request.getRequestDispatcher(
                "/WEB-INF/views/admin-users.jsp"
        ).forward(request, response);
    }
}