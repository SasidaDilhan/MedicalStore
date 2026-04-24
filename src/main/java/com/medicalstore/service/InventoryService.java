package com.medicalstore.service;

import com.medicalstore.model.Medicine;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {

    private final ProductService productService;

    public InventoryService(String productFilePath) {
        this.productService = new ProductService(productFilePath);
    }

    public List<Medicine> getAllInventory() {
        return productService.getAllMedicines();
    }

    public List<Medicine> getLowStockMedicines(int threshold) {
        List<Medicine> lowStockList = new ArrayList<>();
        List<Medicine> medicines = productService.getAllMedicines();

        for (Medicine medicine : medicines) {
            if (medicine.getStock() <= threshold) {
                lowStockList.add(medicine);
            }
        }

        return lowStockList;
    }

    public List<Medicine> getOutOfStockMedicines() {
        List<Medicine> outOfStockList = new ArrayList<>();
        List<Medicine> medicines = productService.getAllMedicines();

        for (Medicine medicine : medicines) {
            if (medicine.getStock() == 0) {
                outOfStockList.add(medicine);
            }
        }

        return outOfStockList;
    }

    public boolean restockMedicine(String medicineId, int addedQuantity) {
        Medicine medicine = productService.getMedicineById(medicineId);

        if (medicine != null) {
            int newStock = medicine.getStock() + addedQuantity;

            return productService.updateMedicine(
                    medicine.getId(),
                    medicine.getName(),
                    medicine.getPrice(),
                    newStock,
                    medicine.getExpiryDate()
            );
        }

        return false;
    }
}