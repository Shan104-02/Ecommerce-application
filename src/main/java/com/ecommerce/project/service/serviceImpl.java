package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class serviceImpl implements categoryService{

    private List<Category> categories= new ArrayList<>();

    @Override
    public List<Category> getAllCategories() {
        return categories;
    }

    @Override
    public String createCategory(Category category) {
        boolean isExists = categories.stream().anyMatch(c -> c.getCategoryName().equals(category.getCategoryName()));
        if(!isExists) {
            categories.add(category);
            return"category added successfully yeee";
        }
        else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "category already exists");
        }
    }

    @Override
    public String deleteCategory(Long categoryID) {

        Category category = categories.stream().filter(c -> c.getCategoryID().equals(categoryID)).findFirst().orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found"));
        categories.remove(category);
        return "category removed successfully";

    }

    @Override
    public Category updateCategory(Category category, Long categoryID) {
        Optional<Category> findCategory = categories.stream().filter(c -> c.getCategoryID().equals(categoryID)).findFirst();
        if(findCategory.isPresent()){
            Category categoryToUpdate = findCategory.get();
            categoryToUpdate.setCategoryName(category.getCategoryName());
            return categoryToUpdate;
        }else {
           throw new ResponseStatusException(HttpStatus.NOT_FOUND, "category not found");
        }
    }


}
