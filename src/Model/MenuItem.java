/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author acer
 */

public class MenuItem {
    private String id;
    private String name;
    private double price;
    private String category; 
    
    public MenuItem(String id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }
    
    // Getters
    public String getId(){ 
        return id; 
    }
    public String getName(){ 
        return name; 
    }
    public double getPrice(){ 
        return price; 
    }
    public String getCategory(){ 
        return category; 
    }
    
    // Setters
    public void setName(String name){ 
        this.name = name; 
    }
    public void setPrice(double price){ 
        this.price = price; 
    }
    public void setCategory(String category){ 
        this.category = category; 
    }
    
    // For binary search
    public int compareToByName(String otherName) {
        return this.name.compareToIgnoreCase(otherName);
    }
    
    // For bubble sort
    public boolean isPriceGreaterThan(MenuItem other) {
        return this.price > other.price;
    }
    
    public boolean isPriceLessThan(MenuItem other) {
        return this.price < other.price;
    }
    
    @Override
    public String toString() {
        return id + "," + name + "," + price + "," + category;
    }
}