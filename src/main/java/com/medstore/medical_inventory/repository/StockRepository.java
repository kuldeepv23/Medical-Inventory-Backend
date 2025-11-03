package com.medstore.medical_inventory.repository;

import com.medstore.medical_inventory.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {
    Optional<Stock> findByMedicineId(Long medicineId);
}
