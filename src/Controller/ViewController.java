/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author acer
 */

import javax.swing.*;

public class ViewController {
    
    // Show message dialog
    public static void showMessage(String message) {
        JOptionPane.showMessageDialog(null, message);
    }
    
    // Show error dialog
    public static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    // Show confirmation dialog
    public static boolean confirm(String message) {
        int result = JOptionPane.showConfirmDialog(null, message, "Confirm", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return result == JOptionPane.YES_OPTION;
    }
    
    // Clear text fields
    public static void clearFields(JTextField... fields) {
        for (JTextField field : fields) {
            field.setText("");
        }
    }
    
    // Get selected row ID from table
    public static String getSelectedId(JTable table) {
        int row = table.getSelectedRow();
        if (row >= 0 && row < table.getRowCount()) {
            return table.getValueAt(row, 0).toString(); // Column 0 is ID
        }
        return null;
    }
    
    // Validate if string is empty
    public static boolean isEmpty(String... strings) {
        for (String str : strings) {
            if (str == null || str.trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }
    
    // Validate price string
    public static boolean isValidPrice(String priceStr) {
        try {
            double price = Double.parseDouble(priceStr);
            return price > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}