package com.ecommerce.SpringBoot_Ecommerce.Service;

import com.ecommerce.SpringBoot_Ecommerce.Model.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();
    void createCategory(Category category);

    String deleteCategory(Long categoryId);

    Category updateCategory(Category category,Long categoryId);


}
