package com.medstore.medical_inventory.service;

import com.medstore.medical_inventory.dto.MedicineDTO;
import java.util.List;

public interface MedicineService {
    MedicineDTO addMedicine(MedicineDTO medicineDTO);
    List<MedicineDTO> getAllMedicines();
    MedicineDTO getMedicineById(Long id);
    MedicineDTO updateMedicine(Long id, MedicineDTO medicineDTO);
    void deleteMedicine(Long id);
}
