package com.fashion_store.dao;

import com.fashion_store.model.Category;
import java.util.List;

public interface CategoryDAO {

    boolean insertCategory(Category category);

    Category getCategoryById(int id);

    List<Category> getAllCategories();

    List<Category> searchCategoryByName(String name);

    boolean updateCategory(Category category);

    boolean deleteCategory(int id);

    // 🔥 Optional useful methods

    boolean isCategoryExists(String name);
}