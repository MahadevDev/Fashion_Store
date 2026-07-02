package com.fashion_store.dao.impl;

import com.fashion_store.dao.ProductVariantDAO;
import com.fashion_store.model.ProductVariant;
import com.fashion_store.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    Connection conn = DBConnection.getConnection();

    // ➕ INSERT VARIANT
    @Override
    public boolean insertVariant(ProductVariant variant) {
        try {
        	String sql = "INSERT INTO product_variants " +
                    "(product_id, size, color, price, stock, sku) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setString(3, variant.getColor());
            ps.setDouble(4, variant.getPrice());
            ps.setInt(5, variant.getStock());
            ps.setString(6, variant.getSku());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public ProductVariant getVariantById(int id) {
        try {
            String sql = "SELECT * FROM product_variants WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapVariant(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<ProductVariant> getAllVariants() {
        List<ProductVariant> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM product_variants";
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapVariant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<ProductVariant> getVariantsByProductId(int productId) {
        List<ProductVariant> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM product_variants WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapVariant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<ProductVariant> getVariantsBySize(String size) {
        List<ProductVariant> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM product_variants WHERE size=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, size);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapVariant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<ProductVariant> getVariantsByColor(String color) {
        List<ProductVariant> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM product_variants WHERE color=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, color);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapVariant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<ProductVariant> getVariantsByProductAndSize(int productId, String size) {
        List<ProductVariant> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM product_variants WHERE product_id=? AND size=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, productId);
            ps.setString(2, size);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapVariant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<ProductVariant> getVariantsByProductAndColor(int productId, String color) {
        List<ProductVariant> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM product_variants WHERE product_id=? AND color=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, productId);
            ps.setString(2, color);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapVariant(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateVariant(ProductVariant variant) {
        try {
            String sql = "UPDATE product_variants SET product_id=?, size=?, color=?, price=?, stock=?, image_url=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, variant.getProductId());
            ps.setString(2, variant.getSize());
            ps.setString(3, variant.getColor());
            ps.setDouble(4, variant.getPrice());
            ps.setInt(5, variant.getStock());
            ps.setString(6, variant.getSku());
            ps.setInt(7, variant.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateStock(int variantId, int stock) {
        try {
            String sql = "UPDATE product_variants SET stock=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, stock);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteVariant(int id) {
        try {
            String sql = "DELETE FROM product_variants WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean isVariantExists(int productId, String size, String color) {
        try {
            String sql = "SELECT id FROM product_variants WHERE product_id=? AND size=? AND color=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, productId);
            ps.setString(2, size);
            ps.setString(3, color);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public int getStock(int variantId) {
        try {
            String sql = "SELECT stock FROM product_variants WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, variantId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("stock");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    private ProductVariant mapVariant(ResultSet rs) throws SQLException {

        ProductVariant v = new ProductVariant();

        v.setId(rs.getInt("variant_id"));   // IMPORTANT FIX
        v.setProductId(rs.getInt("product_id"));
        v.setSize(rs.getString("size"));
        v.setColor(rs.getString("color"));
        v.setPrice(rs.getDouble("price"));
        v.setStock(rs.getInt("stock"));
        v.setSku(rs.getString("sku"));

        return v;
    }
  }