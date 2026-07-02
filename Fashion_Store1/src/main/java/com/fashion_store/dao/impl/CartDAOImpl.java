package com.fashion_store.dao.impl;

import com.fashion_store.dao.CartDAO;
import com.fashion_store.model.Cart;
import com.fashion_store.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAOImpl implements CartDAO {

    Connection conn = DBConnection.getConnection();

    // ➕ CREATE CART
    @Override
    public boolean createCart(Cart cart) {
        try {
            String sql = "INSERT INTO cart(user_id) VALUES (?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, cart.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔍 GET BY CART ID
    @Override
    public Cart getCartById(int cartId) {
        try {
            String sql = "SELECT * FROM cart WHERE cart_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, cartId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapCart(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 🔍 GET BY USER ID
    @Override
    public Cart getCartByUserId(int userId) {
        try {
            String sql = "SELECT * FROM cart WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapCart(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // 📋 GET ALL CARTS
    @Override
    public List<Cart> getAllCarts() {
        List<Cart> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM cart";
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapCart(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ❌ DELETE CART
    @Override
    public boolean deleteCart(int cartId) {
        try {
            String sql = "DELETE FROM cart WHERE cart_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, cartId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🧹 CLEAR CART BY USER
    @Override
    public boolean clearCartByUserId(int userId) {
        try {
            String sql = "DELETE FROM cart WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔥 GET CART ID BY USER ID
    @Override
    public int getCartIdByUserId(int userId) {
        try {
            String sql = "SELECT cart_id FROM cart WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("cart_id");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // 🔥 CHECK CART EXISTS
    @Override
    public boolean isCartExistsForUser(int userId) {
        try {
            String sql = "SELECT cart_id FROM cart WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🧠 MAPPER
    private Cart mapCart(ResultSet rs) throws SQLException {
        Cart c = new Cart();

        c.setCartId(rs.getInt("cart_id"));
        c.setUserId(rs.getInt("user_id"));
        c.setCreatedAt(rs.getTimestamp("created_at"));

        return c;
    }
}