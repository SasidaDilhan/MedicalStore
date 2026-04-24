package com.medicalstore.service;

import com.medicalstore.model.Medicine;
import com.medicalstore.util.FileUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private final String productFile;

    public ProductService(String productFile) {
        this.productFile = productFile;
    }

    public void addMedicine(Medicine medicine) {
        String data = medicine.getId() + "," +
                medicine.getName() + "," +
                medicine.getPrice() + "," +
                medicine.getStock() + "," +
                medicine.getExpiryDate();

        FileUtil.appendToFile(productFile, data);
        System.out.println("Medicine added successfully.");
    }

    public List<Medicine> getAllMedicines() {
        List<Medicine> medicines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(productFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    Medicine medicine = new Medicine(
                            parts[0],
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            parts[4]
                    );
                    medicines.add(medicine);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading medicines: " + e.getMessage());
        }

        return medicines;
    }

    public Medicine getMedicineById(String medicineId) {
        try (BufferedReader reader = new BufferedReader(new FileReader(productFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 5 && parts[0].equals(medicineId)) {
                    return new Medicine(
                            parts[0],
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            parts[4]
                    );
                }
            }
        } catch (IOException e) {
            System.out.println("Error searching medicine: " + e.getMessage());
        }

        return null;
    }

    public boolean updateMedicine(String medicineId, String newName, double newPrice, int newStock, String newExpiryDate) {
        List<Medicine> medicines = getAllMedicines();
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (Medicine medicine : medicines) {
            if (medicine.getId().equals(medicineId)) {
                medicine.setName(newName);
                medicine.setPrice(newPrice);
                medicine.setStock(newStock);
                medicine.setExpiryDate(newExpiryDate);
                updated = true;
            }

            String line = medicine.getId() + "," +
                    medicine.getName() + "," +
                    medicine.getPrice() + "," +
                    medicine.getStock() + "," +
                    medicine.getExpiryDate();

            updatedLines.add(line);
        }

        if (updated) {
            FileUtil.writeAllLines(productFile, updatedLines);
        }

        return updated;
    }

    public boolean deleteMedicine(String medicineId) {
        List<Medicine> medicines = getAllMedicines();
        List<String> updatedLines = new ArrayList<>();
        boolean deleted = false;

        for (Medicine medicine : medicines) {
            if (medicine.getId().equals(medicineId)) {
                deleted = true;
                continue;
            }

            String line = medicine.getId() + "," +
                    medicine.getName() + "," +
                    medicine.getPrice() + "," +
                    medicine.getStock() + "," +
                    medicine.getExpiryDate();

            updatedLines.add(line);
        }

        if (deleted) {
            FileUtil.writeAllLines(productFile, updatedLines);
        }

        return deleted;
    }
}