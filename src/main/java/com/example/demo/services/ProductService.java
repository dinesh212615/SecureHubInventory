package com.example.demo.services;

import java.util.List;

import com.example.demo.dto.ProductDto;
import com.example.demo.model.Product;

public interface ProductService {

    	 Product addProduct(ProductDto productDto);
    	 
    	 ProductDto updateProduct(Long id, ProductDto productDto);
	     
	     boolean deleteProduct(Long id);
	     
	     ProductDto getProductById(Long id);
	     
	     List<Product> getAllProducts();
	
}
