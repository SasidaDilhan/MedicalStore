package com.medicalstore.model;

public class CartItem {
    private String cartId;
    private String userId;
    private String medicineId;
    private String medicineName;
    private int quantity;
    private double price;

    public CartItem() {
    }

    public CartItem(String cartId, String userId, String medicineId, String medicineName, int quantity, double price) {
        this.cartId = cartId;
        this.userId = userId;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getCartId() {
        return cartId;
    }

    public String getUserId() {
        return userId;
    }

    public String getMedicineId() {
        return medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getTotal() {
        return quantity * price;
    }
}