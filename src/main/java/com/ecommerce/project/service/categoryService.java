package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface categoryService {

    List<Category> getAllCategories();

    String createCategory(Category category);

    String deleteCategory(Long categoryID);

    Category updateCategory(Category category, Long categoryID);
}
