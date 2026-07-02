package com.fashion_store.dao;

import com.fashion_store.model.Order;
import java.util.List;

public interface OrderDAO {

    int placeOrder(Order order);

    Order getOrderById(int orderId);

    List<Order> getAllOrders();

    List<Order> getOrdersByUserId(int userId);

    List<Order> getOrdersByStatus(String status);

    boolean updateOrderStatus(int orderId, String status);

    boolean updatePaymentStatus(int orderId, String paymentStatus);

    boolean updateDeliveryStatus(int orderId, String deliveryStatus);

    boolean cancelOrder(int orderId);

    // 🔥 Utility methods

    double getTotalRevenue();

    int getOrderCountByUser(int userId);
}