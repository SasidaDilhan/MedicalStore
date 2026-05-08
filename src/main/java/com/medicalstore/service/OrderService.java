package com.medicalstore.service;

import com.medicalstore.model.Order;
import com.medicalstore.util.FileUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class OrderService {

    private final String orderFile;

    public OrderService(String orderFile) {
        this.orderFile = orderFile;
    }

    public void placeOrder(Order order) {
        String data = order.getOrderId() + "," +
                order.getUserId() + "," +
                order.getMedicineId() + "," +
                order.getQuantity() + "," +
                order.getTotalPrice() + "," +
                order.getStatus();

        FileUtil.appendToFile(orderFile, data);
    }

    public String generateOrderId() {
        return "O" + UUID.randomUUID().toString().substring(0, 6);
    }

    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(orderFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 6) {
                    Order order = new Order(
                            parts[0],
                            parts[1],
                            parts[2],
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            parts[5]
                    );
                    orders.add(order);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading orders: " + e.getMessage());
        }

        return orders;
    }

    public boolean updateOrderStatus(String orderId, String newStatus) {
        List<Order> orders = getAllOrders();
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                order.setStatus(newStatus);
                updated = true;
            }

            String line = order.getOrderId() + "," +
                    order.getUserId() + "," +
                    order.getMedicineId() + "," +
                    order.getQuantity() + "," +
                    order.getTotalPrice() + "," +
                    order.getStatus();

            updatedLines.add(line);
        }

        if (updated) {
            FileUtil.writeAllLines(orderFile, updatedLines);
        }

        return updated;
    }

    public boolean deleteOrder(String orderId) {
        List<Order> orders = getAllOrders();
        List<String> updatedLines = new ArrayList<>();
        boolean deleted = false;

        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                deleted = true;
                continue;
            }

            String line = order.getOrderId() + "," +
                    order.getUserId() + "," +
                    order.getMedicineId() + "," +
                    order.getQuantity() + "," +
                    order.getTotalPrice() + "," +
                    order.getStatus();

            updatedLines.add(line);
        }

        if (deleted) {
            FileUtil.writeAllLines(orderFile, updatedLines);
        }

        return deleted;
    }
}