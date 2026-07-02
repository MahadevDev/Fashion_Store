
package com.fashion_store.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/orderSuccess")
public class OrderSuccessServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check if user session exists
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Get order ID from session
        Integer orderId = (Integer) session.getAttribute("orderId");

        // If no order found, redirect to cart
        if (orderId == null) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        // Send order ID to success page
        request.setAttribute("orderId", orderId);

        // Remove order ID after showing success page
        session.removeAttribute("orderId");

        // Forward to JSP
        request.getRequestDispatcher("/WEB-INF/views/order-success.jsp")
               .forward(request, response);
    }
}

