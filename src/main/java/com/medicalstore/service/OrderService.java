package com.medicalstore.service;

import com.medicalstore.model.Order;
import com.medicalstore.util.FileUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private static final String ORDER_FILE = "src/main/resources/data/orders.txt";

    public void placeOrder(Order order) {
        String data = order.getOrderId() + "," +
                order.getUserId() + "," +
                order.getMedicineId() + "," +
                order.getQuantity() + "," +
                order.getTotalPrice() + "," +
                order.getStatus();

        FileUtil.appendToFile(ORDER_FILE, data);
        System.out.println("Order placed successfully.");
    }

    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(ORDER_FILE))) {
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

    public Order getOrderById(String orderId) {
        try (BufferedReader reader = new BufferedReader(new FileReader(ORDER_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 6 && parts[0].equals(orderId)) {
                    return new Order(
                            parts[0],
                            parts[1],
                            parts[2],
                            Integer.parseInt(parts[3]),
                            Double.parseDouble(parts[4]),
                            parts[5]
                    );
                }
            }
        } catch (IOException e) {
            System.out.println("Error searching order: " + e.getMessage());
        }

        return null;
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
            FileUtil.writeAllLines(ORDER_FILE, updatedLines);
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
            FileUtil.writeAllLines(ORDER_FILE, updatedLines);
        }

        return deleted;
    }
}