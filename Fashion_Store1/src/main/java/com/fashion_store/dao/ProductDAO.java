package com.fashion_store.dao;

import java.util.List;
import com.fashion_store.model.Product;

public interface ProductDAO {

    boolean insertProduct(Product product);

    boolean updateProduct(Product product);

    boolean deleteProduct(int id);
    boolean reduceStock(int productId);
    List<Product> getProductsWithPagination(int offset, int limit);
    
    Product getProductById(int id);

    List<Product> getProductsByCategory(int categoryId);

    List<Product> searchProductsByName(String name);

    List<Product> filterProducts(String search, int categoryId, double minPrice, double maxPrice, String sort);

	List<Product> getAllProducts();
}