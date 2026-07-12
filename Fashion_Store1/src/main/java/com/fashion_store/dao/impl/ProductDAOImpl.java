package com.fashion_store.dao.impl;

import com.fashion_store.dao.ProductDAO;
import com.fashion_store.model.Product;
import com.fashion_store.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public boolean insertProduct(Product product) {

        String productSql =
                "INSERT INTO products(name, description, category_id, brand, image_url, is_active) " +
                "VALUES (?, ?, ?, ?, ?, 1)";

        String variantSql =
                "INSERT INTO product_variants(product_id, size, color, price, stock, is_active) " +
                "VALUES (?, ?, ?, ?, ?, 1)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(productSql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setInt(3, product.getCategoryId());
            ps.setString(4, product.getBrand());
            ps.setString(5, product.getImageUrl());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    int productId = rs.getInt(1);

                    try (PreparedStatement ps2 = con.prepareStatement(variantSql)) {
                        ps2.setInt(1, productId);
                        ps2.setString(2, "M");
                        ps2.setString(3, "Default");
                        ps2.setDouble(4, product.getPrice());
                        ps2.setInt(5, 10);

                        ps2.executeUpdate();
                    }

                    return true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateProduct(Product product) {

        String productSql =
                "UPDATE products SET name=?, description=?, category_id=?, brand=?, image_url=? " +
                "WHERE product_id=?";

        String variantSql =
                "UPDATE product_variants SET price=? WHERE product_id=?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(productSql);

            ps.setString(1, product.getName());
            ps.setString(2, product.getDescription());
            ps.setInt(3, product.getCategoryId());
            ps.setString(4, product.getBrand());
            ps.setString(5, product.getImageUrl());
            ps.setInt(6, product.getId());

            int productRows = ps.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(variantSql);

            ps2.setDouble(1, product.getPrice());
            ps2.setInt(2, product.getId());

            ps2.executeUpdate();

            return productRows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean deleteProduct(int id) {

        String sql =
                "UPDATE products SET is_active = 0 WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean reduceStock(int productId) {

        String sql =
                "UPDATE product_variants " +
                "SET stock = stock - 1 " +
                "WHERE product_id = ? AND stock > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Product> getAllProducts() {
        return filterProducts("", 0, 0, 9999999, "latest");
    }

    @Override
    public Product getProductById(int id) {

        String sql =
                "SELECT p.product_id, p.name, p.description, p.category_id, " +
                "c.category_name, p.brand, p.image_url, " +
                "MIN(v.variant_id) AS variant_id, " +
                "MIN(v.price) AS price, SUM(v.stock) AS stock " +
                "FROM products p " +
                "LEFT JOIN categories c ON p.category_id = c.category_id " +
                "LEFT JOIN product_variants v ON p.product_id = v.product_id " +
                "WHERE p.product_id = ? AND p.is_active = 1 " +
                "GROUP BY p.product_id, p.name, p.description, p.category_id, " +
                "c.category_name, p.brand, p.image_url";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapProduct(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Product> getProductsByCategory(int categoryId) {
        return filterProducts("", categoryId, 0, 9999999, "latest");
    }

    @Override
    public List<Product> searchProductsByName(String name) {
        return filterProducts(name, 0, 0, 9999999, "latest");
    }

    @Override
    public List<Product> getProductsWithPagination(int offset, int limit)
     {

        List<Product> list = new ArrayList<>();

        String sql =
                "SELECT p.product_id, p.name, p.description, p.category_id, " +
                "c.category_name, p.brand, p.image_url, " +
                "MIN(v.variant_id) AS variant_id, " +
                "MIN(v.price) AS price, SUM(v.stock) AS stock " +
                "FROM products p " +
                "LEFT JOIN categories c ON p.category_id = c.category_id " +
                "LEFT JOIN product_variants v ON p.product_id = v.product_id " +
                "WHERE p.is_active = 1 " +
                "GROUP BY p.product_id, p.name, p.description, p.category_id, " +
                "c.category_name, p.brand, p.image_url " +
                "ORDER BY p.product_id DESC " +
                "LIMIT ?, ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, offset);
            ps.setInt(2, limit);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapProduct(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Product> filterProducts(String search,
                                        int categoryId,
                                        double minPrice,
                                        double maxPrice,
                                        String sort) {

        List<Product> list = new ArrayList<>();

        String sql =
                "SELECT p.product_id, p.name, p.description, p.category_id, " +
                "c.category_name, p.brand, p.image_url, " +
                "MIN(v.variant_id) AS variant_id, " +
                "MIN(v.price) AS price, " +
                "SUM(v.stock) AS stock " +
                "FROM products p " +
                "LEFT JOIN categories c ON p.category_id = c.category_id " +
                "LEFT JOIN product_variants v ON p.product_id = v.product_id " +
                "WHERE p.is_active = 1 ";


        if(search != null && !search.trim().isEmpty()) {

            sql += "AND (p.name LIKE ? OR p.brand LIKE ? OR p.description LIKE ?) ";

        }


        if(categoryId > 0) {

            sql += "AND p.category_id = ? ";

        }


        sql +=
                "GROUP BY p.product_id, p.name, p.description, " +
                "p.category_id, c.category_name, p.brand, p.image_url " +
                "HAVING COALESCE(MIN(v.price),0) BETWEEN ? AND ? ";


        if("price_low_high".equals(sort)) {

            sql += "ORDER BY price ASC ";

        }
        else if("price_high_low".equals(sort)) {

            sql += "ORDER BY price DESC ";

        }
        else if("name_asc".equals(sort)) {

            sql += "ORDER BY p.name ASC ";

        }
        else {

            sql += "ORDER BY p.product_id DESC ";

        }



        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {


            int index = 1;


            if(search != null && !search.trim().isEmpty()) {

                ps.setString(index++, "%" + search + "%");
                ps.setString(index++, "%" + search + "%");
                ps.setString(index++, "%" + search + "%");

            }


            if(categoryId > 0) {

                ps.setInt(index++, categoryId);

            }


            ps.setDouble(index++, minPrice);
            ps.setDouble(index++, maxPrice);



            ResultSet rs = ps.executeQuery();


            while(rs.next()) {

                list.add(mapProduct(rs));

            }


        }
        catch(Exception e) {

            e.printStackTrace();

        }


        return list;
    }



    // ===============================
    // ResultSet -> Product Object
    // ===============================

    private Product mapProduct(ResultSet rs) throws SQLException {


        Product product = new Product();


        product.setId(
                rs.getInt("product_id")
        );


        product.setVariantId(
                rs.getInt("variant_id")
        );


        product.setName(
                rs.getString("name")
        );


        product.setDescription(
                rs.getString("description")
        );


        product.setCategoryId(
                rs.getInt("category_id")
        );


        product.setCategoryName(
                rs.getString("category_name")
        );


        product.setBrand(
                rs.getString("brand")
        );


        product.setImageUrl(
                rs.getString("image_url")
        );


        product.setPrice(
                rs.getDouble("price")
        );


        product.setStock(
                rs.getInt("stock")
        );


        return product;

    }

}
