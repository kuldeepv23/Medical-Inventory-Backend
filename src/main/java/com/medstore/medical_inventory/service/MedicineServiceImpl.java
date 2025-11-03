package com.medstore.medical_inventory.service;

import com.medstore.medical_inventory.dto.MedicineDTO;
import com.medstore.medical_inventory.exception.ResourceNotFoundException;
import com.medstore.medical_inventory.mapper.EntityMapper;
import com.medstore.medical_inventory.model.Medicine;
import com.medstore.medical_inventory.model.Stock;
import com.medstore.medical_inventory.model.Supplier;
import com.medstore.medical_inventory.repository.MedicineRepository;

import com.medstore.medical_inventory.repository.SupplierRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;
    private final SupplierRepository supplierRepository;
    private final EntityMapper mapper;

    @Override
    public MedicineDTO addMedicine(MedicineDTO dto) {
        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id " + dto.getSupplierId()));

        Medicine medicine = mapper.toMedicineEntity(dto);
        medicine.setSupplier(supplier);

        Stock stock = new Stock();
        stock.setQuantity(0);
        stock.setMedicine(medicine);
        medicine.setStock(stock);

        Medicine saved = medicineRepository.save(medicine);
        return mapper.toMedicineDTO(saved);
    }

    @Override
    public List<MedicineDTO> getAllMedicines() {
        return medicineRepository.findAll().stream().map(mapper::toMedicineDTO).toList();
    }

    @Override
    public MedicineDTO getMedicineById(Long id) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with id " + id));
        return mapper.toMedicineDTO(medicine);
    }

    @Override
    public MedicineDTO updateMedicine(Long id, MedicineDTO dto) {
        Medicine existing = medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with id " + id));

        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id " + dto.getSupplierId()));

        existing.setName(dto.getName());
        existing.setBrand(dto.getBrand());
        existing.setCategory(dto.getCategory());
        existing.setBatchNo(dto.getBatchNo());
        existing.setExpiryDate(dto.getExpiryDate());
        existing.setPrice(dto.getPrice());
        existing.setSupplier(supplier);

        return mapper.toMedicineDTO(medicineRepository.save(existing));
    }

    @Override
    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }
}
