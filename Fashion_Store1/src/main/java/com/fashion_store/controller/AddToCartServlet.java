package com.fashion_store.controller;

import com.fashion_store.model.Product;
import com.fashion_store.model.User;
import com.fashion_store.dao.ProductDAO;
import com.fashion_store.dao.impl.ProductDAOImpl;
import com.fashion_store.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/add-to-cart")
public class AddToCartServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAOImpl();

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

        int productId = Integer.parseInt(request.getParameter("id"));

        Product product = productDAO.getProductById(productId);

        if (product == null) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            int userId = user.getUserId();
            int variantId = product.getVariantId();

            int cartId = 0;

            String checkCart = "SELECT cart_id FROM cart WHERE user_id=?";

            PreparedStatement ps1 = con.prepareStatement(checkCart);
            ps1.setInt(1, userId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                cartId = rs.getInt("cart_id");
            } else {
                String createCart = "INSERT INTO cart(user_id) VALUES(?)";

                PreparedStatement ps2 =
                        con.prepareStatement(createCart, Statement.RETURN_GENERATED_KEYS);

                ps2.setInt(1, userId);
                ps2.executeUpdate();

                ResultSet keys = ps2.getGeneratedKeys();

                if (keys.next()) {
                    cartId = keys.getInt(1);
                }
            }

            String checkItem =
                    "SELECT cart_item_id FROM cart_items WHERE cart_id=? AND variant_id=?";

            PreparedStatement ps3 = con.prepareStatement(checkItem);
            ps3.setInt(1, cartId);
            ps3.setInt(2, variantId);

            ResultSet itemRs = ps3.executeQuery();

            if (itemRs.next()) {

                String update =
                        "UPDATE cart_items SET quantity = quantity + 1 " +
                        "WHERE cart_id=? AND variant_id=?";

                PreparedStatement ps4 = con.prepareStatement(update);
                ps4.setInt(1, cartId);
                ps4.setInt(2, variantId);

                ps4.executeUpdate();

            } else {

                String insert =
                        "INSERT INTO cart_items(cart_id, variant_id, quantity) " +
                        "VALUES(?,?,?)";

                PreparedStatement ps5 = con.prepareStatement(insert);
                ps5.setInt(1, cartId);
                ps5.setInt(2, variantId);
                ps5.setInt(3, 1);

                ps5.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        String buyNow = request.getParameter("buyNow");

        if ("true".equals(buyNow)) {
            response.sendRedirect(request.getContextPath() + "/checkout");
        } else {
            response.sendRedirect(request.getContextPath() + "/cart");
        }
    }
}