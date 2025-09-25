package com.example.demo.servicesimpl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {
	
	
    @Autowired
	CategoryRepository categoryRepository;
	
	
	@Override
	public Category addCategory(CategoryDto categoryDto) {
		
		if(categoryRepository.existsByName(categoryDto.getName())) {
            throw new RuntimeException("Category already exists");
        }
        Category category = new Category();
        
         category.setName(categoryDto.getName()); 
         category.setDescription( categoryDto.getDescription());
        return categoryRepository.save(category);
		
	}

	@Override
	public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {
		Category existing = categoryRepository.findById(id)
		.orElseThrow(() -> new RuntimeException("Category Not Found"));
		
		existing.setName(categoryDto.getName());
		existing.setDescription(categoryDto.getDescription());
		
		Category updated = categoryRepository.save(existing);
		return mapToResponse(updated);

		
	}

	@Override
	public boolean deleteCategory(Long id) {

		if(categoryRepository.existsById(id)) {
			categoryRepository.deleteById(id);
			return true;
		}
		return false;
	}

	@Override
	public CategoryDto getCategoryById(Long id) {
		Category cagetory = categoryRepository.findById(id)
				.orElseThrow(()  -> new  RuntimeException("Category not found"));
		 return mapToResponse(cagetory);
	}

	@Override
	public List<Category> getAllCategories() {
		return categoryRepository.findAll();
		
	}

	private CategoryDto mapToResponse(Category category ) {
        return new CategoryDto(
        		category.getId(),
        		category.getName(),
        		category.getDescription()
                
        );
    }
	
}
