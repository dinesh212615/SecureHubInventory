package com.example.demo.servicesimpl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductDto;
import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.model.Supplier;
import com.example.demo.model.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.SupplierRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.services.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;
    private final UserRepository userRepository;

    public ProductServiceImpl(ProductRepository productRepository,CategoryRepository categoryRepository,SupplierRepository supplierRepository,UserRepository userRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.supplierRepository = supplierRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Product addProduct(ProductDto productDto) {
        Product product = new Product();

        product.setProductName(productDto.getProductName());
        product.setPrice(productDto.getPrice());
        product.setDescription(productDto.getDescription());

        // Fetch Category entity
        Category category = categoryRepository.findById(productDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);

        // Fetch Supplier entity
        Supplier supplier = supplierRepository.findById(productDto.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        product.setSupplier(supplier);

        // Fetch User entity
        User user = userRepository.findById(productDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        product.setCreatedBy(user);

        return productRepository.save(product);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto productDto) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setProductName(productDto.getProductName());
        existing.setPrice(productDto.getPrice());
        existing.setQuantity(productDto.getQuantity());
        existing.setDescription(productDto.getDescription());

        // Fetch and set Category
        Category category = categoryRepository.findById(productDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        existing.setCategory(category);

        // Fetch and set Supplier
        Supplier supplier = supplierRepository.findById(productDto.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        existing.setSupplier(supplier);

        // Fetch and set User
        User user = userRepository.findById(productDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        existing.setCreatedBy(user);

        Product updated = productRepository.save(existing);
        return mapToResponse(updated);
    }


    @Override
    public boolean deleteProduct(Long id) {
    	if(productRepository.existsById(id)) {
        productRepository.deleteById(id);
        return true;
    	}
    	return false;
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToResponse(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }    

    private ProductDto mapToResponse(Product product) {
        return ProductDto.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .categoryId(product.getCategory().getId())
                .supplierId(product.getSupplier().getId())
                .userId(product.getCreatedBy().getId())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .description(product.getDescription())
                .build();
    }

}