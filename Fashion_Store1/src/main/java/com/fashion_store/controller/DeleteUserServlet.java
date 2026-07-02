package com.fashion_store.controller;

import com.fashion_store.dao.UserDAO;
import com.fashion_store.dao.impl.UserDAOImpl;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/delete-user")
public class DeleteUserServlet extends HttpServlet {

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

        userDAO.deleteUser(userId);

        response.sendRedirect(
                request.getContextPath() + "/admin/users"
        );
    }
}