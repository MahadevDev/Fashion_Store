package com.fashion_store.model;

public class ProductVariant {

    private int id;
    private int productId;
    private String size;
    private String color;
    private double price;
    private int stock;
    private String sku;

    public ProductVariant() {}

    public ProductVariant(int id, int productId, String size,
                          String color, double price,
                          int stock, String sku) {

        this.id = id;
        this.productId = productId;
        this.size = size;
        this.color = color;
        this.price = price;
        this.stock = stock;
        this.sku = sku;
    }

    public ProductVariant(int productId, String size,
                          String color, double price,
                          int stock, String sku) {

        this.productId = productId;
        this.size = size;
        this.color = color;
        this.price = price;
        this.stock = stock;
        this.sku = sku;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getSku() { return sku; }   // ✅ FIX HERE
    public void setSku(String sku) { this.sku = sku; }

    @Override
    public String toString() {
        return "ProductVariant{" +
                "id=" + id +
                ", productId=" + productId +
                ", size='" + size + '\'' +
                ", color='" + color + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", sku='" + sku + '\'' +
                '}';
    }
}