package com.fashion_store.dao;

import com.fashion_store.model.ProductVariant;
import java.util.List;

public interface ProductVariantDAO {

    boolean insertVariant(ProductVariant variant);

    ProductVariant getVariantById(int id);

    List<ProductVariant> getAllVariants();

    List<ProductVariant> getVariantsByProductId(int productId);

    List<ProductVariant> getVariantsBySize(String size);

    List<ProductVariant> getVariantsByColor(String color);

    List<ProductVariant> getVariantsByProductAndSize(int productId, String size);

    List<ProductVariant> getVariantsByProductAndColor(int productId, String color);

    boolean updateVariant(ProductVariant variant);

    boolean updateStock(int variantId, int stock);

    boolean deleteVariant(int id);

    // 🔥 Important utility methods

    boolean isVariantExists(int productId, String size, String color);

    int getStock(int variantId);
}