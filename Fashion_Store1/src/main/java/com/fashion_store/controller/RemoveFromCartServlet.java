package com.fashion_store.controller;

import com.fashion_store.model.User;
import com.fashion_store.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/remove-from-cart")
public class RemoveFromCartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String variantParam =
                request.getParameter("variantId");

        if (variantParam == null ||
                variantParam.trim().isEmpty()) {

            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        int variantId = Integer.parseInt(variantParam);

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "DELETE ci FROM cart_items ci " +
                    "JOIN cart c ON ci.cart_id = c.cart_id " +
                    "WHERE c.user_id=? AND ci.variant_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, user.getUserId());
            ps.setInt(2, variantId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/cart");
    }
}