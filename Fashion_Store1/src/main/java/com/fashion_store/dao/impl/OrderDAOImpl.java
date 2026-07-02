package com.fashion_store.dao.impl;

import com.fashion_store.dao.OrderDAO;
import com.fashion_store.model.Order;
import com.fashion_store.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    // PLACE ORDER
    @Override
    public int placeOrder(Order order) {

        int orderId = 0;

        String sql =
        	    "INSERT INTO orders " +
        	    "(user_id,total_amount,status,payment_method,payment_status," +
        	    "delivery_address,city,state,pincode,country,phone," +
        	    "tracking_number,delivery_status) " +
        	    "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        	ps.setInt(1, order.getUserId());
        	ps.setDouble(2, order.getTotalAmount());
        	ps.setString(3, order.getStatus());
        	ps.setString(4, order.getPaymentMethod());
        	ps.setString(5, order.getPaymentStatus());
        	ps.setString(6, order.getDeliveryAddress());
        	ps.setString(7, order.getCity());
        	ps.setString(8, order.getState());
        	ps.setString(9, order.getPincode());
        	ps.setString(10, order.getCountry());
        	ps.setString(11, order.getPhone());
        	ps.setString(12, order.getTrackingNumber());
        	ps.setString(13, order.getDeliveryStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            System.out.println("Order placed ID = " + orderId);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }

    // GET ORDER BY ID
    @Override
    public Order getOrderById(int orderId) {

        String sql = "SELECT * FROM orders WHERE order_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapOrder(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // GET ALL ORDERS
    @Override
    public List<Order> getAllOrders() {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders ORDER BY order_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapOrder(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // GET ORDERS BY USER
    @Override
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE user_id=? ORDER BY order_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapOrder(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // GET ORDERS BY STATUS
    @Override
    public List<Order> getOrdersByStatus(String status) {

        List<Order> list = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE status=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapOrder(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // UPDATE ORDER STATUS
    @Override
    public boolean updateOrderStatus(int orderId,
                                     String status) {

        String sql =
                "UPDATE orders SET status=? WHERE order_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // UPDATE PAYMENT STATUS
    @Override
    public boolean updatePaymentStatus(int orderId, String paymentStatus) {

        String sql = "UPDATE orders SET payment_status=? WHERE order_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, paymentStatus);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // UPDATE DELIVERY STATUS
    @Override
    public boolean updateDeliveryStatus(int orderId, String deliveryStatus) {

        String sql = "UPDATE orders SET delivery_status=? WHERE order_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, deliveryStatus);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // CANCEL ORDER
    @Override
    public boolean cancelOrder(int orderId) {

        String sql = "UPDATE orders SET status='CANCELLED' WHERE order_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // TOTAL REVENUE
    @Override
    public double getTotalRevenue() {

        String sql = "SELECT SUM(total_amount) FROM orders WHERE payment_status='PAID'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // ORDER COUNT BY USER
    @Override
    public int getOrderCountByUser(int userId) {

        String sql = "SELECT COUNT(*) FROM orders WHERE user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    // MAP ORDER
    private Order mapOrder(ResultSet rs) throws SQLException {

        Order o = new Order();

        o.setOrderId(rs.getInt("order_id"));
        o.setUserId(rs.getInt("user_id"));
        o.setTotalAmount(rs.getDouble("total_amount"));

        o.setStatus(rs.getString("status"));
        o.setPaymentMethod(rs.getString("payment_method"));
        o.setPaymentStatus(rs.getString("payment_status"));

        o.setDeliveryAddress(rs.getString("delivery_address"));
        o.setCity(rs.getString("city"));
        o.setState(rs.getString("state"));
        o.setPincode(rs.getString("pincode"));
        o.setCountry(rs.getString("country"));

        o.setTrackingNumber(rs.getString("tracking_number"));
        o.setDeliveryStatus(rs.getString("delivery_status"));

        o.setOrderDate(rs.getTimestamp("order_date"));
        o.setUpdatedAt(rs.getTimestamp("updated_at"));

        return o;
    }
}