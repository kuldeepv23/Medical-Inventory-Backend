package com.medstore.medical_inventory.controller;

import com.medstore.medical_inventory.dto.StockDTO;
import com.medstore.medical_inventory.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @PostMapping
    public ResponseEntity<StockDTO> addStock(@RequestBody StockDTO dto) {
        return ResponseEntity.ok(stockService.addStock(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockDTO> updateStock(@PathVariable Long id, @RequestParam int quantity) {
        return ResponseEntity.ok(stockService.updateStock(id, quantity));
    }

    @GetMapping
    public ResponseEntity<List<StockDTO>> getAllStocks() {
        return ResponseEntity.ok(stockService.getAllStocks());
    }

    @GetMapping("/medicine/{medicineId}")
    public ResponseEntity<StockDTO> getStockByMedicineId(@PathVariable Long medicineId) {
        return ResponseEntity.ok(stockService.getStockByMedicineId(medicineId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStock(@PathVariable Long id) {
        stockService.deleteStock(id);
        return ResponseEntity.noContent().build();
    }
}
