package com.fashion_store.model;

public class OrderItem {

    private int orderItemId;
    private int orderId;
    private int variantId;

    private int quantity;

    private double price;
    private double totalPrice;

    // PRODUCT DETAILS

    private String productName;
    private String brand;
    private String imageUrl;

    // DEFAULT CONSTRUCTOR

    public OrderItem() {
    }

    // FULL CONSTRUCTOR

    public OrderItem(int orderItemId,
                     int orderId,
                     int variantId,
                     int quantity,
                     double price,
                     double totalPrice) {

        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.variantId = variantId;
        this.quantity = quantity;
        this.price = price;
        this.totalPrice = totalPrice;
    }

    // INSERT CONSTRUCTOR

    public OrderItem(int orderId,
                     int variantId,
                     int quantity,
                     double price) {

        this.orderId = orderId;
        this.variantId = variantId;
        this.quantity = quantity;
        this.price = price;

        this.totalPrice = quantity * price;
    }

    // GETTERS & SETTERS

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getVariantId() {
        return variantId;
    }

    public void setVariantId(int variantId) {
        this.variantId = variantId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.totalPrice = this.quantity * this.price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        this.totalPrice = this.quantity * this.price;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // PRODUCT NAME

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    // BRAND

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    // IMAGE URL

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    // TOSTRING

    @Override
    public String toString() {

        return "OrderItem{" +
                "orderItemId=" + orderItemId +
                ", orderId=" + orderId +
                ", variantId=" + variantId +
                ", quantity=" + quantity +
                ", price=" + price +
                ", totalPrice=" + totalPrice +
                ", productName='" + productName + '\'' +
                ", brand='" + brand + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}