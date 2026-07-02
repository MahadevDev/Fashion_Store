package com.fashion_store.controller;

import com.fashion_store.dao.UserDAO;
import com.fashion_store.dao.impl.UserDAOImpl;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/update-user-status")
public class UpdateUserStatusServlet extends HttpServlet {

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

        int userId =
                Integer.parseInt(request.getParameter("id"));

        boolean active =
                Boolean.parseBoolean(request.getParameter("active"));

        userDAO.updateUserStatus(userId, active);
        session.setAttribute(
                "success",
                "User status updated successfully"
        );
        response.sendRedirect(
                request.getContextPath() + "/admin/users"
        );
    }
}