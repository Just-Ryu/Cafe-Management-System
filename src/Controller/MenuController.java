/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author acer
 */

import Model.MenuItem;
import Model.DataStore;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class MenuController {
    private DataStore dataStore;
    
    public MenuController(DataStore dataStore) {
        this.dataStore = dataStore;
    }
    
    // CRUD for Admin 
    public String addMenuItem(String id, String name, String priceStr, String category) {
        try {
            // Validation
            if (id == null || id.trim().isEmpty()) {
                return "Error: Menu ID is required";
            }
            
            if (!id.matches("M\\d{3}")) {
                return "Error: Menu ID must be M001, M002, etc.";
            }
            
            if (name == null || name.trim().isEmpty()) {
                return "Error: Item name is required";
            }
            
            if (priceStr == null || priceStr.trim().isEmpty()) {
                return "Error: Price is required";
            }
            
            // Parse price
            double price;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                return "Error: Price must be a number";
            }
            
            if (price <= 0) {
                return "Error: Price must be greater than 0";
            }
            
            if (category == null || category.trim().isEmpty()) {
                return "Error: Category is required";
            }
            
            if (!category.equals("Drink") && !category.equals("Snack") && !category.equals("Dessert")) {
                return "Error: Category must be Drink, Snack, or Dessert";
            }
            
            // Create and add menu item
            MenuItem item = new MenuItem(id, name, price, category);
            boolean success = dataStore.addMenuItem(item);
            
            return success ? "Menu item added successfully!" : "Menu ID already exists";
            
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String updateMenuItem(String id, String name, String priceStr, String category) {
        try {
            // Check if item exists
            if (dataStore.findMenuItemById(id) == null) {
                return "Error: Menu item not found";
            }
            
            // Validation
            if (name == null || name.trim().isEmpty()) {
                return "Error: Item name is required";
            }
            
            double price;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                return "Error: Price must be a number";
            }
            
            if (price <= 0) {
                return "Error: Price must be greater than 0";
            }
            
            if (!category.equals("Drink") && !category.equals("Snack") && !category.equals("Dessert")) {
                return "Error: Category must be Drink, Snack, or Dessert";
            }
            
            // Update item
            boolean success = dataStore.updateMenuItem(id, name, price, category);
            return success ? "Menu item updated successfully!" : "Failed to update item";
            
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    public String deleteMenuItem(String id) {
        try {
            boolean success = dataStore.deleteMenuItem(id);
            return success ? "Menu item deleted successfully!" : "Menu item not found";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
    
    // Load menu table for Admin & Customer
    public void loadMenuTable(JTable table) {
        try {
            String[] columns = {"ID", "Name", "Price", "Category"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            List<MenuItem> items = dataStore.getAllMenuItems();
            for (MenuItem item : items) {
                Object[] row = {
                    item.getId(),
                    item.getName(),
                    String.format("$%.2f", item.getPrice()),
                    item.getCategory()
                };
                model.addRow(row);
            }
            
            table.setModel(model);
            
        } catch (Exception e) {
            System.out.println("Error loading menu table: " + e.getMessage());
        }
    }
    
    // For Customer Bubble Sort by price
    public void sortMenuByPrice(JTable table, boolean ascending) {
        try {
            String[] columns = {"ID", "Name", "Price", "Category"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            List<MenuItem> sortedItems = dataStore.bubbleSortByPrice(ascending);
            for (MenuItem item : sortedItems) {
                Object[] row = {
                    item.getId(),
                    item.getName(),
                    String.format("$%.2f", item.getPrice()),
                    item.getCategory()
                };
                model.addRow(row);
            }
            
            table.setModel(model);
            
            // Show message
            String message = ascending ? "Sorted by price (Low to High)" : "Sorted by price (High to Low)";
            System.out.println(message);
            
        } catch (Exception e) {
            System.out.println("Error sorting menu: " + e.getMessage());
        }
    }
    
    // For Customer - Filter by category
    public void filterByCategory(JTable table, String category) {
        try {
            String[] columns = {"ID", "Name", "Price", "Category"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            List<MenuItem> filteredItems = dataStore.filterByCategory(category);
            for (MenuItem item : filteredItems) {
                Object[] row = {
                    item.getId(),
                    item.getName(),
                    String.format("$%.2f", item.getPrice()),
                    item.getCategory()
                };
                model.addRow(row);
            }
            
            table.setModel(model);
            
            System.out.println("Showing " + category + " items: " + filteredItems.size() + " found");
            
        } catch (Exception e) {
            System.out.println("Error filtering menu: " + e.getMessage());
        }
    }
    
    // For Customer (CHomepage) - Search by keyword (Linear Search)
    public void searchMenu(JTable table, String keyword) {
        try {
            String[] columns = {"ID", "Name", "Price", "Category"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            List<MenuItem> searchResults = dataStore.searchMenuItems(keyword);
            for (MenuItem item : searchResults) {
                Object[] row = {
                    item.getId(),
                    item.getName(),
                    String.format("$%.2f", item.getPrice()),
                    item.getCategory()
                };
                model.addRow(row);
            }
            
            table.setModel(model);
            
            System.out.println("Search results for '" + keyword + "': " + searchResults.size() + " items");
            
        } catch (Exception e) {
            System.out.println("Error searching menu: " + e.getMessage());
        }
    }
    
    // For Admin - Load history tables
    public void loadHistoryTables(JTable menuHistoryTable, JTable userHistoryTable) {
        try {
            // Load deleted menu items
            String[] menuColumns = {"ID", "Name", "Price", "Category"};
            DefaultTableModel menuModel = new DefaultTableModel(menuColumns, 0);
            
            List<Object[]> deletedMenuRows = dataStore.getDeletedMenuRows();
            for (Object[] row : deletedMenuRows) {
                menuModel.addRow(row);
            }
            menuHistoryTable.setModel(menuModel);
            
            // Load deleted users
            String[] userColumns = {"ID", "Name", "Contact", "Email", "Password"};
            DefaultTableModel userModel = new DefaultTableModel(userColumns, 0);
            
            List<Object[]> deletedUserRows = dataStore.getDeletedUserRows();
            for (Object[] row : deletedUserRows) {
                userModel.addRow(row);
            }
            userHistoryTable.setModel(userModel);
            
            System.out.println("History loaded: " + deletedMenuRows.size() + " menu deletions, " + 
                             deletedUserRows.size() + " user deletions");
            
        } catch (Exception e) {
            System.out.println("Error loading history: " + e.getMessage());
        }
    }
    
    // Binary Search 
    public MenuItem binarySearchMenuItem(String name) {
        try {
            return dataStore.binarySearchMenuItem(name);
        } catch (Exception e) {
            System.out.println("Error in binary search: " + e.getMessage());
            return null;
        }
    }
    
    // Get recent items for homepage
    public void loadRecentItems(JTable table) {
        try {
            String[] columns = {"ID", "Name", "Price", "Category"};
            DefaultTableModel model = new DefaultTableModel(columns, 0);
            
            List<MenuItem> recentItems = dataStore.getRecentMenuItems();
            for (MenuItem item : recentItems) {
                Object[] row = {
                    item.getId(),
                    item.getName(),
                    String.format("$%.2f", item.getPrice()),
                    item.getCategory()
                };
                model.addRow(row);
            }
            
            table.setModel(model);
            
        } catch (Exception e) {
            System.out.println("Error loading recent items: " + e.getMessage());
        }
    }
}
