package com.medstore.medical_inventory.mapper;

import com.medstore.medical_inventory.dto.MedicineDTO;
import com.medstore.medical_inventory.dto.StockDTO;
import com.medstore.medical_inventory.dto.SupplierDTO;
import com.medstore.medical_inventory.model.Medicine;
import com.medstore.medical_inventory.model.Stock;
import com.medstore.medical_inventory.model.Supplier;
import org.springframework.stereotype.Component;

@Component
public class EntityMapper {

    public MedicineDTO toMedicineDTO(Medicine medicine) {
        if (medicine == null) return null;

        Long supplierId = (medicine.getSupplier() != null) ? medicine.getSupplier().getId() : null;
        Integer quantity = (medicine.getStock() != null) ? medicine.getStock().getQuantity() : 0;

        return MedicineDTO.builder()
                .id(medicine.getId())
                .name(medicine.getName())
                .brand(medicine.getBrand())
                .category(medicine.getCategory())
                .batchNo(medicine.getBatchNo())
                .expiryDate(medicine.getExpiryDate())
                .price(medicine.getPrice())
                .supplierId(supplierId)
                .quantity(quantity)
                .build();
    }

    public Medicine toMedicineEntity(MedicineDTO dto) {
        if (dto == null) return null;

        return Medicine.builder()
                .id(dto.getId())
                .name(dto.getName())
                .brand(dto.getBrand())
                .category(dto.getCategory())
                .batchNo(dto.getBatchNo())
                .expiryDate(dto.getExpiryDate())
                .price(dto.getPrice())
                .build();
    }

    public SupplierDTO toSupplierDTO(Supplier supplier) {
        if (supplier == null) return null;

        return SupplierDTO.builder()
                .id(supplier.getId())
                .name(supplier.getName())
                .email(supplier.getEmail())
                .contact(supplier.getContact())
                .build();
    }

    public Supplier toSupplierEntity(SupplierDTO dto) {
        if (dto == null) return null;

        return Supplier.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .contact(dto.getContact())
                .build();
    }

    public StockDTO toStockDTO(Stock stock) {
        if (stock == null) return null;

        return StockDTO.builder()
                .id(stock.getId())
                .quantity(stock.getQuantity())
                .medicineId(stock.getMedicine() != null ? stock.getMedicine().getId() : null)
                .build();
    }

    public Stock toStockEntity(StockDTO dto, Medicine medicine) {
        if (dto == null) return null;

        return Stock.builder()
                .id(dto.getId())
                .quantity(dto.getQuantity())
                .medicine(medicine)
                .build();
    }
}
