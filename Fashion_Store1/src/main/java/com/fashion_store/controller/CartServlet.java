package com.fashion_store.controller;

import com.fashion_store.model.Product;
import com.fashion_store.model.User;
import com.fashion_store.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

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

        List<Product> cart = new ArrayList<>();

        String sql =
                "SELECT p.product_id, p.name, p.description, " +
                "p.category_id, p.brand, p.image_url, " +
                "v.variant_id, v.price, ci.quantity " +
                "FROM cart c " +
                "JOIN cart_items ci ON c.cart_id = ci.cart_id " +
                "JOIN product_variants v ON ci.variant_id = v.variant_id " +
                "JOIN products p ON v.product_id = p.product_id " +
                "WHERE c.user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user.getUserId());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();

                p.setId(rs.getInt("product_id"));
                p.setVariantId(rs.getInt("variant_id"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setCategoryId(rs.getInt("category_id"));
                p.setBrand(rs.getString("brand"));
                p.setImageUrl(rs.getString("image_url"));
                p.setPrice(rs.getDouble("price"));

                // quantity stored temporarily in stock
                p.setStock(rs.getInt("quantity"));

                cart.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("cart", cart);

        request.getRequestDispatcher("/WEB-INF/views/cart.jsp")
                .forward(request, response);
    }
}