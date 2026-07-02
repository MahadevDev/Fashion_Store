package com.fashion_store.model;

import java.sql.Timestamp;

public class Cart {

    private int cartId;
    private int userId;
    private Timestamp createdAt;

    // Default constructor
    public Cart() {
    }

    // Constructor with all fields
    public Cart(int cartId, int userId, Timestamp createdAt) {
        this.cartId = cartId;
        this.userId = userId;
        this.createdAt = createdAt;
    }

    // Constructor without cartId (for insert)
    public Cart(int userId) {
        this.userId = userId;
    }

    // Getters and Setters
    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    // toString (for debugging)
    @Override
    public String toString() {
        return "Cart{" +
                "cartId=" + cartId +
                ", userId=" + userId +
                ", createdAt=" + createdAt +
                '}';
    }
}