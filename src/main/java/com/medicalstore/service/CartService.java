package com.medicalstore.service;

import com.medicalstore.model.CartItem;
import com.medicalstore.util.FileUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CartService {

    private final String cartFile;

    public CartService(String cartFile) {
        this.cartFile = cartFile;
    }

    public void addToCart(String userId, String medicineId, String medicineName, int quantity, double price) {
        List<CartItem> items = getAllCartItems();
        List<String> lines = new ArrayList<>();
        boolean exists = false;

        for (CartItem item : items) {
            if (item.getUserId().equals(userId) && item.getMedicineId().equals(medicineId)) {
                int newQuantity = item.getQuantity() + quantity;
                lines.add(item.getCartId() + "," + item.getUserId() + "," + item.getMedicineId() + "," +
                        item.getMedicineName() + "," + newQuantity + "," + item.getPrice());
                exists = true;
            } else {
                lines.add(item.getCartId() + "," + item.getUserId() + "," + item.getMedicineId() + "," +
                        item.getMedicineName() + "," + item.getQuantity() + "," + item.getPrice());
            }
        }

        if (!exists) {
            String cartId = "C" + UUID.randomUUID().toString().substring(0, 6);
            lines.add(cartId + "," + userId + "," + medicineId + "," + medicineName + "," + quantity + "," + price);
        }

        FileUtil.writeAllLines(cartFile, lines);
    }

    public List<CartItem> getAllCartItems() {
        List<CartItem> cartItems = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(cartFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 6);

                if (parts.length == 6) {
                    cartItems.add(new CartItem(
                            parts[0],
                            parts[1],
                            parts[2],
                            parts[3],
                            Integer.parseInt(parts[4]),
                            Double.parseDouble(parts[5])
                    ));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading cart: " + e.getMessage());
        }

        return cartItems;
    }

    public boolean updateQuantity(String cartId, int newQuantity) {
        List<CartItem> items = getAllCartItems();
        List<String> lines = new ArrayList<>();
        boolean updated = false;

        for (CartItem item : items) {
            if (item.getCartId().equals(cartId)) {
                lines.add(item.getCartId() + "," + item.getUserId() + "," + item.getMedicineId() + "," +
                        item.getMedicineName() + "," + newQuantity + "," + item.getPrice());
                updated = true;
            } else {
                lines.add(item.getCartId() + "," + item.getUserId() + "," + item.getMedicineId() + "," +
                        item.getMedicineName() + "," + item.getQuantity() + "," + item.getPrice());
            }
        }

        FileUtil.writeAllLines(cartFile, lines);
        return updated;
    }

    public boolean removeCartItem(String cartId) {
        List<CartItem> items = getAllCartItems();
        List<String> lines = new ArrayList<>();
        boolean removed = false;

        for (CartItem item : items) {
            if (item.getCartId().equals(cartId)) {
                removed = true;
                continue;
            }

            lines.add(item.getCartId() + "," + item.getUserId() + "," + item.getMedicineId() + "," +
                    item.getMedicineName() + "," + item.getQuantity() + "," + item.getPrice());
        }

        FileUtil.writeAllLines(cartFile, lines);
        return removed;
    }

    public void clearCart() {
        FileUtil.writeAllLines(cartFile, new ArrayList<>());
    }
}