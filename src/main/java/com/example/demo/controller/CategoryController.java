package com.example.demo.controller;


import com.example.demo.dto.CategoryDto;
import com.example.demo.model.Category;
import com.example.demo.services.CategoryService;
import com.example.demo.util.ResponseUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> addCategory(@RequestBody CategoryDto categoryDto) {
        Category category = categoryService.addCategory(categoryDto);
        if (category != null) {
            return ResponseUtil.frameResponse("Category added successfully", HttpStatus.CREATED, category);
        }
        return ResponseUtil.frameResponse("Category adding failed", HttpStatus.BAD_REQUEST, category);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @RequestBody CategoryDto categoryDto) {
        CategoryDto category = categoryService.updateCategory(id, categoryDto);
        return ResponseUtil.frameResponse("Category updated successfully", HttpStatus.OK, category);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        boolean isDeleted = categoryService.deleteCategory(id);
        if (isDeleted) {
            return ResponseUtil.frameResponse("Category deleted successfully", HttpStatus.OK, id);
        }
        return ResponseUtil.frameResponse("Category not found", HttpStatus.BAD_REQUEST, id);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        CategoryDto category = categoryService.getCategoryById(id);

        try {
            return ResponseUtil.frameResponse("Category fetched successfully", HttpStatus.OK, category);
        } catch (RuntimeException e) {
            return ResponseUtil.frameResponse("Category not found", HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return ResponseUtil.frameResponse("Error while fetching category", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();
        return ResponseUtil.frameResponse("Categories fetched successfully", HttpStatus.OK, categories);
    }
}
