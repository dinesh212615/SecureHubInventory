package com.example.demo.controller;

import com.example.demo.dto.ProductDto;
import com.example.demo.model.Product;
import com.example.demo.services.ProductService;
import com.example.demo.util.ResponseUtil;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> addProduct(@RequestBody ProductDto productDto) {
    	Product product = productService.addProduct(productDto);
    	if(product!=null) {
        return ResponseUtil.frameResponse("Product added successfully", HttpStatus.CREATED, product);
    	}
        return ResponseUtil.frameResponse("Product added Failed", HttpStatus.BAD_REQUEST, product);

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
    	ProductDto product = productService.updateProduct(id, productDto);
        return ResponseUtil.frameResponse("Product updated successfully", HttpStatus.OK, product);
    }

    @DeleteMapping("/detele/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
      boolean isDeleted =   productService.deleteProduct(id);
      if(isDeleted) {
        return ResponseUtil.frameResponse("Product deleted successfully", HttpStatus.OK, id);
      }
      return ResponseUtil.frameResponse("Product Not Found", HttpStatus.BAD_REQUEST, id);

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
    	ProductDto product = productService.getProductById(id);
    	
    	try {
        return ResponseUtil.frameResponse("Product fetched successfully", HttpStatus.OK, product);
    	}
    	catch(RuntimeException e) {
            return ResponseUtil.frameResponse("Product Not Found", HttpStatus.BAD_REQUEST);	
    	}
    	catch(Exception e) {
            return ResponseUtil.frameResponse("Product Not Found", HttpStatus.INTERNAL_SERVER_ERROR);	

    	}
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseUtil.frameResponse("Products fetched successfully", HttpStatus.OK, products);
    }
}

