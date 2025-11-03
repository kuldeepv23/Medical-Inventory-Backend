package com.medstore.medical_inventory.service;

import com.medstore.medical_inventory.dto.StockDTO;
import com.medstore.medical_inventory.exception.ResourceNotFoundException;
import com.medstore.medical_inventory.mapper.EntityMapper;
import com.medstore.medical_inventory.model.Medicine;
import com.medstore.medical_inventory.model.Stock;
import com.medstore.medical_inventory.repository.MedicineRepository;
import com.medstore.medical_inventory.repository.StockRepository;
import com.medstore.medical_inventory.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;
    private final MedicineRepository medicineRepository;
    private final EntityMapper mapper;

    @Override
    public StockDTO addStock(StockDTO dto) {
        Medicine medicine = medicineRepository.findById(dto.getMedicineId())
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found with id " + dto.getMedicineId()));

        Stock stock = mapper.toStockEntity(dto, medicine);
        Stock saved = stockRepository.save(stock);
        return mapper.toStockDTO(saved);
    }

    @Override
    public StockDTO updateStock(Long id, int quantity) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found with id " + id));
        stock.setQuantity(quantity);
        return mapper.toStockDTO(stockRepository.save(stock));
    }

    @Override
    public StockDTO getStockByMedicineId(Long medicineId) {
        Stock stock = stockRepository.findByMedicineId(medicineId)
                .orElseThrow(() -> new ResourceNotFoundException("Stock not found for medicine id " + medicineId));
        return mapper.toStockDTO(stock);
    }

    @Override
    public List<StockDTO> getAllStocks() {
        return stockRepository.findAll().stream().map(mapper::toStockDTO).toList();
    }

    @Override
    public void deleteStock(Long id) {
        stockRepository.deleteById(id);
    }
}
