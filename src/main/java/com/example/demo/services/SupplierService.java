package com.example.demo.services;

import com.example.demo.dto.SupplierDto;
import com.example.demo.model.Supplier;
import java.util.List;



public interface SupplierService {
	

    Supplier addSupplier(SupplierDto supplierDto);
    
    SupplierDto updateSupplier(Long id, SupplierDto supplierDto);
    
    boolean deleteSupplier(Long id);
    
    SupplierDto getSupplierById(Long id);
    
    List<Supplier> getAllSuppliers();
    
    
}
