package com.medstore.medical_inventory.service;

import com.medstore.medical_inventory.dto.StockDTO;
import java.util.List;

public interface StockService {
    StockDTO addStock(StockDTO dto);
    StockDTO updateStock(Long id, int quantity);
    StockDTO getStockByMedicineId(Long medicineId);
    List<StockDTO> getAllStocks();
    void deleteStock(Long id);

}
