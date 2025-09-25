package com.example.demo.servicesimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SupplierDto;
import com.example.demo.model.Supplier;
import com.example.demo.repository.SupplierRepository;
import com.example.demo.services.SupplierService;


@Service
public class SupplierServiceImpl implements SupplierService {

	@Autowired
	SupplierRepository supplierRepository;
	
	@Override
	public Supplier addSupplier(SupplierDto supplierDto) {
		
		Supplier supplier = new Supplier();
		
		supplier.setEmail(supplierDto.getEmail());
		supplier.setContactName(supplierDto.getContactName());
		supplier.setAddress(supplierDto.getAddress());
		supplier.setPhone(supplierDto.getPhone());
		supplier.setName(supplierDto.getName());

		return supplierRepository.save(supplier);
		
		
	}

	@Override
	public SupplierDto updateSupplier(Long id, SupplierDto supplierDto) {
		
		Supplier existing = supplierRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Supplier not found"));
		
		existing.setAddress(supplierDto.getAddress());
		existing.setContactName(supplierDto.getContactName());
		existing.setEmail(supplierDto.getEmail());
		existing.setName(supplierDto.getName());
		existing.setPhone(supplierDto.getPhone());
		
		Supplier updated = supplierRepository.save(existing);
		return mapResponse(updated);
	}

	@Override
	public boolean deleteSupplier(Long id) {
		if(supplierRepository.existsById(id)) {
			supplierRepository.deleteById(id);
			return true;
		}		
		return false;
	}

	@Override
	public SupplierDto getSupplierById(Long id) {
		Supplier supplier = supplierRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Supplier not found"));
				
				return mapResponse(supplier);
		
	}

	@Override
	public List<Supplier> getAllSuppliers() {
		return supplierRepository.findAll();
	}
	
	private SupplierDto mapResponse(Supplier supplier) {
		 return SupplierDto.builder()
		            .id(supplier.getId())
		            .address(supplier.getAddress())
		            .contactName(supplier.getContactName())
		            .email(supplier.getEmail())
		            .phone(supplier.getPhone())
		            .name(supplier.getName())
		            .build();
		
	}

}
