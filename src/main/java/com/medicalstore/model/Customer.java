package com.medicalstore.model;

public class Customer extends User {
    private String address;

    public Customer() {}

    public Customer(String id, String name, String email, String password, String address) {
        super(id, name, email, password, "CUSTOMER");
        this.address = address;
    }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}