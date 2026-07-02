package com.fashion_store.controller;

import com.fashion_store.model.User;
import com.fashion_store.util.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/update-cart")
public class UpdateCartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String variantParam = request.getParameter("variantId");
        String action = request.getParameter("action");

        if (variantParam == null || action == null) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        int variantId = Integer.parseInt(variantParam);

        String sql = "";

        if ("plus".equals(action)) {
            sql =
                "UPDATE cart_items ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "SET ci.quantity = ci.quantity + 1 " +
                "WHERE c.user_id = ? AND ci.variant_id = ?";
        } else if ("minus".equals(action)) {
            sql =
                "UPDATE cart_items ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "SET ci.quantity = ci.quantity - 1 " +
                "WHERE c.user_id = ? AND ci.variant_id = ? AND ci.quantity > 1";
        } else {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user.getUserId());
            ps.setInt(2, variantId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/cart");
    }
}