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

public class AuthController {
    private DataStore dataStore;
    
    public AuthController(DataStore dataStore) {
        this.dataStore = dataStore;
    }
    
    // Login with username and password
    public User login(String username, String password) {
        try {
            // Validate inputs
            if (username == null || username.trim().isEmpty()) {
                System.out.println("Username cannot be empty");
                return null;
            }
            
            if (password == null || password.trim().isEmpty()) {
                System.out.println("Password cannot be empty");
                return null;
            }
            
            // Find user by username
            User user = dataStore.findUserByUsername(username);
            
            if (user == null) {
                System.out.println("User not found: " + username);
                return null;
            }
            
            // Check password
            if (!user.getPassword().equals(password)) {
                System.out.println("Incorrect password for user: " + username);
                return null;
            }
            
            System.out.println("Login successful: " + username);
            return user;
            
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return null;
        }
    }
    
    // Register new user
    public String register(String id, String name, String contact, String email, String password) {
        try {
            // Validate all fields
            if (id == null || id.trim().isEmpty() || 
                name == null || name.trim().isEmpty() || 
                contact == null || contact.trim().isEmpty() || 
                email == null || email.trim().isEmpty() || 
                password == null || password.trim().isEmpty()) {
                return "Error: All fields are required";
            }
            
            // Check ID format
            if (!id.matches("U\\d{3}")) {
                return "Error: User ID must be U001, U002, etc.";
            }
            
            // Check if ID already exists
            if (dataStore.findUserById(id) != null) {
                return "Error: User ID already exists";
            }
            
            // Check if username already exists
            if (dataStore.findUserByUsername(name) != null) {
                return "Error: Username already taken";
            }
            
            // Validate contact number
            if (!contact.matches("\\d{10}")) {
                return "Error: Contact must be 10 digits";
            }
            
            // Validate email
            if (!email.contains("@") || !email.contains(".")) {
                return "Error: Invalid email format";
            }
            
            // Validate password length
            if (password.length() < 6) {
                return "Error: Password must be at least 6 characters";
            }
            
            // Create and add user
            User newUser = new User(id, name, contact, email, password);
            boolean success = dataStore.addUser(newUser);
            
            return success ? "Registration successful!" : "Registration failed";
            
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}