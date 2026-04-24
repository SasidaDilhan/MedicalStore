package com.medicalstore.service;

import com.medicalstore.model.User;
import com.medicalstore.util.FileUtil;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    private static final String USER_FILE = "src/main/resources/data/users.txt";

    public void registerUser(User user) {
        String data = user.getId() + "," +
                user.getName() + "," +
                user.getEmail() + "," +
                user.getPassword();

        FileUtil.appendToFile(USER_FILE, data);
        System.out.println("User registered successfully.");
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 4) {
                    User user = new User(parts[0], parts[1], parts[2], parts[3]);
                    users.add(user);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading users: " + e.getMessage());
        }

        return users;
    }

    public User getUserById(String userId) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 4 && parts[0].equals(userId)) {
                    return new User(parts[0], parts[1], parts[2], parts[3]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error searching user: " + e.getMessage());
        }

        return null;
    }

    public boolean updateUser(String userId, String newName, String newEmail, String newPassword) {
        List<User> users = getAllUsers();
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (User user : users) {
            if (user.getId().equals(userId)) {
                user.setName(newName);
                user.setEmail(newEmail);
                user.setPassword(newPassword);
                updated = true;
            }

            String line = user.getId() + "," +
                    user.getName() + "," +
                    user.getEmail() + "," +
                    user.getPassword();

            updatedLines.add(line);
        }

        if (updated) {
            FileUtil.writeAllLines(USER_FILE, updatedLines);
        }

        return updated;
    }

    public boolean deleteUser(String userId) {
        List<User> users = getAllUsers();
        List<String> updatedLines = new ArrayList<>();
        boolean deleted = false;

        for (User user : users) {
            if (user.getId().equals(userId)) {
                deleted = true;
                continue;
            }

            String line = user.getId() + "," +
                    user.getName() + "," +
                    user.getEmail() + "," +
                    user.getPassword();

            updatedLines.add(line);
        }

        if (deleted) {
            FileUtil.writeAllLines(USER_FILE, updatedLines);
        }

        return deleted;
    }
}