package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {

	    private Long id;

		private String productName;
	    	    
	    private Double price;
	    
	    private Integer quantity;
	    
	    private String description;
	    
	    private Long categoryId;   // ID of the category

	    private Long supplierId;   // ID of the supplier

	    private Long userId;       // ID of the user
	    
	   
	    
}
