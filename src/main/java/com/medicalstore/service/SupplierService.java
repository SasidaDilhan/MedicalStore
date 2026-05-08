package com.medicalstore.service;

import com.medicalstore.model.Supplier;
import com.medicalstore.util.FileUtil;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierService {

    private final String supplierFile;

    public SupplierService(String supplierFile) {
        this.supplierFile = supplierFile;
    }

    public void addSupplier(Supplier supplier) {

        String data =
                supplier.getId() + "," +
                        supplier.getName() + "," +
                        supplier.getCompany() + "," +
                        supplier.getPhone() + "," +
                        supplier.getEmail();

        FileUtil.appendToFile(supplierFile, data);
    }

    public List<Supplier> getAllSuppliers() {

        List<Supplier> suppliers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(supplierFile))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length == 5) {

                    suppliers.add(new Supplier(
                            parts[0],
                            parts[1],
                            parts[2],
                            parts[3],
                            parts[4]
                    ));
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading suppliers: " + e.getMessage());
        }

        return suppliers;
    }
    public Supplier getSupplierById(String supplierId) {
        for (Supplier supplier : getAllSuppliers()) {
            if (supplier.getId().equals(supplierId)) {
                return supplier;
            }
        }
        return null;
    }

    public boolean updateSupplier(String supplierId, String name, String company, String phone, String email) {
        List<Supplier> suppliers = getAllSuppliers();
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (Supplier supplier : suppliers) {
            if (supplier.getId().equals(supplierId)) {
                supplier.setName(name);
                supplier.setCompany(company);
                supplier.setPhone(phone);
                supplier.setEmail(email);
                updated = true;
            }

            String line = supplier.getId() + "," +
                    supplier.getName() + "," +
                    supplier.getCompany() + "," +
                    supplier.getPhone() + "," +
                    supplier.getEmail();

            updatedLines.add(line);
        }

        if (updated) {
            FileUtil.writeAllLines(supplierFile, updatedLines);
        }

        return updated;
    }

    public boolean deleteSupplier(String supplierId) {
        List<Supplier> suppliers = getAllSuppliers();
        List<String> updatedLines = new ArrayList<>();
        boolean deleted = false;

        for (Supplier supplier : suppliers) {
            if (supplier.getId().equals(supplierId)) {
                deleted = true;
                continue;
            }

            String line = supplier.getId() + "," +
                    supplier.getName() + "," +
                    supplier.getCompany() + "," +
                    supplier.getPhone() + "," +
                    supplier.getEmail();

            updatedLines.add(line);
        }

        if (deleted) {
            FileUtil.writeAllLines(supplierFile, updatedLines);
        }

        return deleted;
    }
}