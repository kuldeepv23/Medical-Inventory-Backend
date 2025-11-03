package com.medstore.medical_inventory.dto;

import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicineDTO {
    private Long id;
    private String name;
    private String brand;
    private String category;
    private String batchNo;
    private LocalDate expiryDate;
    private Double price;
    private Long supplierId;
    private Long stockId;
    private Integer quantity;
}
