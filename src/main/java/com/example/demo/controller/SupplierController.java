package com.example.demo.controller;


import com.example.demo.dto.SupplierDto;
import com.example.demo.model.Supplier;
import com.example.demo.services.SupplierService;
import com.example.demo.util.ResponseUtil;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> addSupplier(@RequestBody SupplierDto supplierDto) {
        Supplier supplier = supplierService.addSupplier(supplierDto);
        if (supplier != null) {
            return ResponseUtil.frameResponse("Supplier added successfully", HttpStatus.CREATED, supplier);
        }
        return ResponseUtil.frameResponse("Supplier addition failed", HttpStatus.BAD_REQUEST, supplier);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSupplier(@PathVariable Long id, @RequestBody SupplierDto supplierDto) {
        SupplierDto updatedSupplier = supplierService.updateSupplier(id, supplierDto);
        return ResponseUtil.frameResponse("Supplier updated successfully", HttpStatus.OK, updatedSupplier);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSupplier(@PathVariable Long id) {
        boolean isDeleted = supplierService.deleteSupplier(id);
        if (isDeleted) {
            return ResponseUtil.frameResponse("Supplier deleted successfully", HttpStatus.OK, id);
        }
        return ResponseUtil.frameResponse("Supplier not found", HttpStatus.BAD_REQUEST, id);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getSupplierById(@PathVariable Long id) {
        try {
            SupplierDto supplier = supplierService.getSupplierById(id);
            return ResponseUtil.frameResponse("Supplier fetched successfully", HttpStatus.OK, supplier);
        } catch (RuntimeException e) {
            return ResponseUtil.frameResponse("Supplier not found", HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return ResponseUtil.frameResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<?> getAllSuppliers() {
        List<Supplier> suppliers = supplierService.getAllSuppliers();
        return ResponseUtil.frameResponse("Suppliers fetched successfully", HttpStatus.OK, suppliers);
    }
}
