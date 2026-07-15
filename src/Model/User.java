/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author acer
 */
public class User {
    private String id;
    private String name;
    private String contact;
    private String email;
    private String password;
    
    public User(String id, String name, String contact, String email, String password) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.password = password;
    }
    
    // Getters
    public String getId(){ 
        return id; 
    }
    public String getName(){ 
        return name; 
    }
    public String getContact(){ 
        return contact; 
    }
    public String getEmail(){ 
        return email; 
    }
    public String getPassword(){ 
        return password; 
    }
    
    // Setters
    public void setName(String name){ 
        this.name = name; 
    }
    public void setContact(String contact){ 
        this.contact = contact; 
    }
    public void setEmail(String email){ 
        this.email = email; 
    }
    public void setPassword(String password){ 
        this.password = password; 
    }
    
    // For binary search
    public int compareToByName(String otherName) {
        return this.name.compareToIgnoreCase(otherName);
    }
    
    // Validation
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".");
    }
    
    public boolean isValidContact() {
        return contact != null && contact.matches("\\d{10}");
    }
    
    @Override
    public String toString() {
        return id + "," + name + "," + contact + "," + email + "," + password;
    }
}