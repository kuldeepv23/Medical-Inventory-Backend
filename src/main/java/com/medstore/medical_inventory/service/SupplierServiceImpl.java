package com.medstore.medical_inventory.service;

import com.medstore.medical_inventory.dto.SupplierDTO;
import com.medstore.medical_inventory.exception.ResourceNotFoundException;
import com.medstore.medical_inventory.mapper.EntityMapper;
import com.medstore.medical_inventory.model.Supplier;
import com.medstore.medical_inventory.repository.SupplierRepository;
import com.medstore.medical_inventory.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;
    private final EntityMapper mapper;

    @Override
    public SupplierDTO addSupplier(SupplierDTO dto) {
        Supplier saved = supplierRepository.save(mapper.toSupplierEntity(dto));
        return mapper.toSupplierDTO(saved);
    }

    @Override
    public List<SupplierDTO> getAllSuppliers() {
        return supplierRepository.findAll().stream().map(mapper::toSupplierDTO).toList();
    }

    @Override
    public SupplierDTO getSupplierById(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id " + id));
        return mapper.toSupplierDTO(supplier);
    }

    @Override
    public SupplierDTO updateSupplier(Long id, SupplierDTO dto) {
        Supplier existing = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id " + id));

        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        existing.setContact(dto.getContact());

        Supplier updated = supplierRepository.save(existing);
        return mapper.toSupplierDTO(updated);
    }

    @Override
    public void deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
    }
}
