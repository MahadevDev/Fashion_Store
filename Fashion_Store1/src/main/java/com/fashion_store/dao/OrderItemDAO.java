package com.fashion_store.dao;

import com.fashion_store.model.OrderItem;
import java.util.List;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem item);

    OrderItem getOrderItemById(int orderItemId);

    List<OrderItem> getAllOrderItems();

    List<OrderItem> getItemsByOrderId(int orderId);

    List<OrderItem> getItemsByVariantId(int variantId);

    boolean updateOrderItemQuantity(int orderItemId, int quantity);

    boolean deleteOrderItem(int orderItemId);

    boolean deleteItemsByOrderId(int orderId);

    // 🔥 Utility methods

    double getOrderTotalAmount(int orderId);

    int getTotalItemsInOrder(int orderId);
}