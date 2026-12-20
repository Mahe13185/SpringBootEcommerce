package com.ecommerce.SpringBoot_Ecommerce.Service;

import com.ecommerce.SpringBoot_Ecommerce.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    List<Category> categories = new ArrayList<>();
    long nextId = 1L;
    @Override
    public List<Category> getAllCategories() {
        return categories;
    }
    @Override
    public void createCategory(Category category) {
        category.setCategoryId(nextId++);
        categories.add(category);
    }
}
