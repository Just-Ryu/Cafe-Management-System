/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author acer
 */

import Controller.*;
import Model.DataStore;

public class Main {
    private static final DataStore dataStore;
    private static final AuthController authController;
    private static final UserController userController;
    private static final MenuController menuController;
    
    // Initialize everything
    static {
        dataStore = new DataStore();
        authController = new AuthController(dataStore);
        userController = new UserController(dataStore);
        menuController = new MenuController(dataStore);
    }
    
    public static void main(String[] args) {
        // Show login page
        java.awt.EventQueue.invokeLater(() -> {
            new LoginPage().setVisible(true);
        });
    }
    
    public static DataStore getDataStore() {
        return dataStore;
    }
    
    public static AuthController getAuthController() {
        return authController;
    }
    
    public static UserController getUserController() {
        return userController;
    }
    
    public static MenuController getMenuController() {
        return menuController;
    }
}
