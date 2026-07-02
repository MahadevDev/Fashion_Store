
package com.fashion_store.controller;

import com.fashion_store.dao.OrderDAO;
import com.fashion_store.dao.OrderItemDAO;
import com.fashion_store.dao.impl.OrderDAOImpl;
import com.fashion_store.dao.impl.OrderItemDAOImpl;
import com.fashion_store.model.Order;
import com.fashion_store.model.OrderItem;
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

@WebServlet("/place-order")
public class PlaceOrderServlet extends HttpServlet {

    private final OrderDAO orderDAO = new OrderDAOImpl();
    private final OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // User not logged in
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String[] selectedProducts =
                (String[]) session.getAttribute("selectedProducts");

        List<Product> cart =
                getSelectedCartProducts(user.getUserId(), selectedProducts);

        // Cart empty
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        // Calculate total amount
        double totalAmount = 0;
        for (Product product : cart) {
            totalAmount += product.getPrice() * product.getStock();
        }

        // Get form data
        String deliveryAddress = request.getParameter("deliveryAddress");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");
        String paymentMethod = request.getParameter("paymentMethod");
        String phone = request.getParameter("phone");

        // Create order
        Order order = new Order(
                user.getUserId(),
                totalAmount,
                paymentMethod,
                deliveryAddress,
                city,
                state,
                pincode,
                "India"
        );

        order.setPhone(phone);

        // Save order
        int orderId = orderDAO.placeOrder(order);

        if (orderId > 0) {

            // Save order items
            for (Product product : cart) {
                OrderItem item = new OrderItem(
                        orderId,
                        product.getVariantId(),
                        product.getStock(),
                        product.getPrice()
                );

                orderItemDAO.addOrderItem(item);
            }

            // Remove ordered items from cart
            clearSelectedCartItems(user.getUserId(), selectedProducts);

            // Clear session
            session.removeAttribute("selectedProducts");

            // Save order id in session
            session.setAttribute("orderId", orderId);

            // Redirect to ProcessingServlet (NOT JSP directly)
            response.sendRedirect(request.getContextPath() + "/processing");
            return;
        }

        // Failed order placement
        response.sendRedirect(request.getContextPath() + "/cart");
    }

    private List<Product> getSelectedCartProducts(
            int userId,
            String[] selectedProducts) {

        List<Product> cart = new ArrayList<>();

        if (selectedProducts == null || selectedProducts.length == 0) {
            return cart;
        }

        StringBuilder ids = new StringBuilder();

        for (int i = 0; i < selectedProducts.length; i++) {
            ids.append("?");

            if (i < selectedProducts.length - 1) {
                ids.append(",");
            }
        }

        String sql =
                "SELECT p.product_id, p.name, p.description, " +
                "p.category_id, p.brand, p.image_url, " +
                "v.variant_id, v.price, ci.quantity " +
                "FROM cart c " +
                "JOIN cart_items ci ON c.cart_id = ci.cart_id " +
                "JOIN product_variants v ON ci.variant_id = v.variant_id " +
                "JOIN products p ON v.product_id = p.product_id " +
                "WHERE c.user_id=? " +
                "AND ci.variant_id IN (" + ids + ")";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            int index = 2;

            for (String id : selectedProducts) {
                ps.setInt(index++, Integer.parseInt(id));
            }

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
                p.setStock(rs.getInt("quantity"));

                cart.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cart;
    }

    private void clearSelectedCartItems(
            int userId,
            String[] selectedProducts) {

        if (selectedProducts == null || selectedProducts.length == 0) {
            return;
        }

        StringBuilder ids = new StringBuilder();

        for (int i = 0; i < selectedProducts.length; i++) {
            ids.append("?");

            if (i < selectedProducts.length - 1) {
                ids.append(",");
            }
        }

        String sql =
                "DELETE ci FROM cart_items ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "WHERE c.user_id=? " +
                "AND ci.variant_id IN (" + ids + ")";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            int index = 2;

            for (String id : selectedProducts) {
                ps.setInt(index++, Integer.parseInt(id));
            }

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
