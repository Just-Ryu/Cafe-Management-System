/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author acer
 */

import Model.User;
import Model.DataStore;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class UserController {
    private DataStore dataStore;
    
    public UserController(DataStore dataStore) {
        this.dataStore = dataStore;
    }
    
    // CRUD for Admin (AHomepage)
    public String addUser(String id, String name, String contact, String email, String password) {
        try {
            // Validation
            if (id == null || id.trim().isEmpty()) {
                return "Error: User ID is required";
            }
            
            if (!id.matches("U\\d{3}")) {
                return "Error: User ID must be U001, U002, etc.";
            }
            
            if (name == null || name.trim().isEmpty()) {
                return "Error: Name is required";
            }
            
            if (contact == null || contact.trim().isEmpty()) {
                return "Error: Contact number is required";
            }
            
            if (!contact.matches("\\d{10}")) {
                return "Error: Contact must be 10 digits";
            }
            
            if (email == null || email.trim().isEmpty()) {
                return "Error: Email is required";
            }
            
            if (!email.contains("@") || !email.contains(".")) {
                return "Error: Invalid email format";
            }
            
            if (password == null || password.trim().isEmpty()) {
                return "Error: Password is required";
            }
            
            if (password.length() < 6) {
                return "Error: Password must be at least 6 characters";
            }
            
            // Create and add user
            User user = new User(id, name, contact, email, password);
            boolean success = dataStore.addUser(user);
            
            return success ? "User added successfully!" : "User ID already exists";
            
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String updateUser(String id, String name, String contact, String email, String password) {
        try {
            // Check if user exists
            User existingUser = dataStore.findUserById(id);
            if (existingUser == null) {
                return "Error: User not found";
            }
            
            // Validation
            if (name == null || name.trim().isEmpty()) {
                return "Error: Name is required";
            }
            
            if (contact == null || contact.trim().isEmpty()) {
                return "Error: Contact number is required";
            }
            
            if (!contact.matches("\\d{10}")) {
                return "Error: Contact must be 10 digits";
            }
            
            if (email == null || email.trim().isEmpty()) {
                return "Error: Email is required";
            }
            
            if (!email.contains("@") || !email.contains(".")) {
                return "Error: Invalid email format";
            }
            
            if (password == null || password.trim().isEmpty()) {
                return "Error: Password is required";
            }
            
            // Update user
            boolean success = dataStore.updateUser(id, name, contact, email, password);
            return success ? "User updated successfully!" : "Failed to update user";
            
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String deleteUser(String id) {
        try {
            boolean success = dataStore.deleteUser(id);
            return success ? "User deleted successfully!" : "User not found";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    // Load user table for Admin (AHomepage)
    public void loadUserTable(JTable table) {
        try {
            String[] columns = {"ID", "Name", "Contact", "Email", "Password"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            List<User> users = dataStore.getAllUsers();
            for (User user : users) {
                Object[] row = {
                    user.getId(),
                    user.getName(),
                    user.getContact(),
                    user.getEmail(),
                    user.getPassword()
                };
                model.addRow(row);
            }
            
            table.setModel(model);
            
        } catch (Exception e) {
            System.out.println("Error loading user table: " + e.getMessage());
        }
    }
    
    // Load user profile for Customer (CHomepage - User panel)
    public void loadUserProfile(JTable table, String username) {
        try {
            String[] columns = {"Field", "Value"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            User user = dataStore.findUserByUsername(username);
            if (user != null) {
                model.addRow(new Object[]{"Name", user.getName()});
                model.addRow(new Object[]{"Contact", user.getContact()});
                model.addRow(new Object[]{"Email", user.getEmail()});
                model.addRow(new Object[]{"Password", user.getPassword()});
            }
            
            table.setModel(model);
            
        } catch (Exception e) {
            System.out.println("Error loading user profile: " + e.getMessage());
        }
    }
    
    // Get user by ID
    public User getUserById(String id) {
        try {
            return dataStore.findUserById(id);
        } catch (Exception e) {
            System.out.println("Error getting user: " + e.getMessage());
            return null;
        }
    }
}
