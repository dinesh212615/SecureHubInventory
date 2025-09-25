package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Data
public class Product {

	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name")
    private String productName;


    @Column(name = "price")
    private Double price;

    @Column(name = "quantity")
    private Integer quantity;
    
    @Column(name = "description")
    private String description;
    
    
 // Relationship with Category
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    @JsonBackReference   // 👈 Child side
    private Category category;

    // Relationship with Supplier
    @ManyToOne
    @JoinColumn(name = "supplier_id", nullable = false)
    private Supplier supplier;

    // Relationship with User (who created product)
    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "user_id", nullable = false)
    private User createdBy;
  
}

