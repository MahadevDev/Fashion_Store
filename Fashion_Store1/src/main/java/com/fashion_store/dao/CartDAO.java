package com.fashion_store.dao;

import com.fashion_store.model.Cart;
import java.util.List;

public interface CartDAO {

    boolean createCart(Cart cart);

    Cart getCartById(int cartId);

    Cart getCartByUserId(int userId);

    List<Cart> getAllCarts();

    boolean deleteCart(int cartId);

    boolean clearCartByUserId(int userId);

    // 🔥 Utility methods

    int getCartIdByUserId(int userId);

    boolean isCartExistsForUser(int userId);
}