package com.example.demo.services;


import java.util.List;

import com.example.demo.dto.CategoryDto;
import com.example.demo.model.Category;

public interface CategoryService {
	
	
    Category addCategory(CategoryDto categoryDto);
    
    CategoryDto updateCategory(Long id, CategoryDto categoryDto);
    
    boolean deleteCategory(Long id);
    
    CategoryDto getCategoryById(Long id);
    
    List<Category> getAllCategories();
    
    
}
