package com.fashion_store.controller;

import com.fashion_store.dao.OrderDAO;
import com.fashion_store.dao.impl.OrderDAOImpl;
import com.fashion_store.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/update-order-status")
public class UpdateOrderStatusServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String status = request.getParameter("status");
        String deliveryStatus = request.getParameter("deliveryStatus");

        orderDAO.updateOrderStatus(orderId, status);
        orderDAO.updateDeliveryStatus(orderId, deliveryStatus);

        response.sendRedirect(request.getContextPath() + "/admin/orders");
    }
}