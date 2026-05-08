package com.medicalstore.service;

import com.medicalstore.model.User;
import com.medicalstore.util.FileUtil;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    private final String userFile;

    public UserService(String userFile) {
        this.userFile = userFile;
    }

    public void registerUser(User user) {

        String data =
                user.getId() + "," +
                        user.getName() + "," +
                        user.getEmail() + "," +
                        user.getPassword() + "," +
                        user.getRole();

        FileUtil.appendToFile(userFile, data);
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 5) {
                    users.add(new User(parts[0], parts[1], parts[2], parts[3], parts[4]));
                } else if (parts.length == 4) {
                    users.add(new User(parts[0], parts[1], parts[2], parts[3], "CUSTOMER"));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading users: " + e.getMessage());
        }

        return users;
    }

    public User login(String email, String password) {
        List<User> users = getAllUsers();

        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }
    public User getUserById(String userId) {
        for (User user : getAllUsers()) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    public boolean updateUser(String userId, String newName, String newEmail, String newPassword, String newRole) {
        List<User> users = getAllUsers();
        List<String> updatedLines = new ArrayList<>();
        boolean updated = false;

        for (User user : users) {
            if (user.getId().equals(userId)) {
                user.setName(newName);
                user.setEmail(newEmail);
                user.setPassword(newPassword);
                user.setRole(newRole);
                updated = true;
            }

            String line = user.getId() + "," +
                    user.getName() + "," +
                    user.getEmail() + "," +
                    user.getPassword() + "," +
                    user.getRole();

            updatedLines.add(line);
        }

        if (updated) {
            FileUtil.writeAllLines(userFile, updatedLines);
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
                    user.getPassword() + "," +
                    user.getRole();

            updatedLines.add(line);
        }

        if (deleted) {
            FileUtil.writeAllLines(userFile, updatedLines);
        }

        return deleted;
    }
    public boolean userIdExists(String userId) {
        for (User user : getAllUsers()) {
            if (user.getId().equalsIgnoreCase(userId)) {
                return true;
            }
        }
        return false;
    }

    public boolean emailExists(String email) {
        for (User user : getAllUsers()) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

    public String generateNextUserId() {

        List<User> users = getAllUsers();

        int max = 0;

        for (User user : users) {
            String id = user.getId(); // U001

            if (id.startsWith("U")) {
                try {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > max) {
                        max = num;
                    }
                } catch (Exception e) {
                    // ignore bad ids
                }
            }
        }

        return String.format("U%03d", max + 1);
    }
}
