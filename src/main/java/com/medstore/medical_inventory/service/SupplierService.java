package com.medstore.medical_inventory.service;

import com.medstore.medical_inventory.dto.SupplierDTO;
import java.util.List;

public interface SupplierService {
    SupplierDTO addSupplier(SupplierDTO supplierDTO);
    List<SupplierDTO> getAllSuppliers();
    SupplierDTO getSupplierById(Long id);
    SupplierDTO updateSupplier(Long id, SupplierDTO supplierDTO);
    void deleteSupplier(Long id);
}
