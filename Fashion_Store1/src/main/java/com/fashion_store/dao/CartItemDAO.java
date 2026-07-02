package com.fashion_store.dao;

import com.fashion_store.model.CartItem;
import java.util.List;

public interface CartItemDAO {

    boolean addCartItem(CartItem item);

    CartItem getCartItemById(int cartItemId);

    List<CartItem> getItemsByCartId(int cartId);

    List<CartItem> getItemsByUserId(int userId);

    int getQuantityByVariantId(int variantId);

    boolean updateQuantityByVariantId(
            int variantId,
            int quantity
    );
    
    boolean updateCartItemQuantity(int cartItemId, int quantity);

    boolean removeCartItem(int cartItemId);

    boolean clearCartItemsByCartId(int cartId);

    // 🔥 Important utility methods

    boolean isItemExists(int cartId, int variantId);

    boolean updateQuantityIfExists(int cartId, int variantId, int quantity);

    int getTotalItemsCount(int cartId);
}