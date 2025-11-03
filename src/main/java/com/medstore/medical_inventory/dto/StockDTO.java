package com.medstore.medical_inventory.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockDTO {
    private Long id;
    private int quantity;
    private Long medicineId;
}
