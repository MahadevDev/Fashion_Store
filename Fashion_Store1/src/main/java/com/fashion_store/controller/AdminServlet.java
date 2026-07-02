package com.fashion_store.controller;

import com.fashion_store.dao.OrderDAO;
import com.fashion_store.dao.ProductDAO;
import com.fashion_store.dao.UserDAO;

import com.fashion_store.dao.impl.OrderDAOImpl;
import com.fashion_store.dao.impl.ProductDAOImpl;
import com.fashion_store.dao.impl.UserDAOImpl;

import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();
    private ProductDAO productDAO = new ProductDAOImpl();
    private OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user =
                (User) session.getAttribute("user");

        if (user == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        if (!"ADMIN".equals(user.getRole())) {

            response.sendRedirect(
                    request.getContextPath() + "/home"
            );
            return;
        }

        int totalUsers =
                userDAO.getAllUsers().size();

        int totalProducts =
                productDAO.getAllProducts().size();

        int totalOrders =
                orderDAO.getAllOrders().size();

        double totalRevenue =
                orderDAO.getTotalRevenue();

        request.setAttribute("totalUsers", totalUsers);

        request.setAttribute("totalProducts", totalProducts);

        request.setAttribute("totalOrders", totalOrders);

        request.setAttribute("totalRevenue", totalRevenue);

        request.getRequestDispatcher(
                "/WEB-INF/views/admin.jsp"
        ).forward(request, response);
    }
}