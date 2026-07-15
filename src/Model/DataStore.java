/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author acer
 */


import java.util.*;

public class DataStore {
    public List<User> users = new ArrayList<>();
    public List<MenuItem> menuItems = new ArrayList<>();
    public LinkedList<MenuItem> recentMenuItems = new LinkedList<>();
    public Queue<Object[]> deletedMenuRows = new LinkedList<>(); 
    public Queue<Object[]> deletedUserRows = new LinkedList<>();
    
 
    public DataStore() {
        loadSampleData();
    }
    
    private void loadSampleData() {
        // Sample users
        users.add(new User("U001", "admin", "1234567890", "admin@amore.com", "admin123"));
        users.add(new User("U002", "john", "9876543210", "john@email.com", "john123"));
        users.add(new User("U003", "emma", "5551234567", "emma@email.com", "emma123"));
        
        // Sample menu items
        menuItems.add(new MenuItem("M001", "Cappuccino", 4.50, "Drink"));
        menuItems.add(new MenuItem("M002", "Espresso", 3.50, "Drink"));
        menuItems.add(new MenuItem("M003", "Croissant", 3.20, "Snack"));
        menuItems.add(new MenuItem("M004", "Cheesecake", 6.80, "Dessert"));
        menuItems.add(new MenuItem("M005", "Iced Coffee", 4.00, "Drink"));
        
        // Add to recent items
        for (MenuItem item : menuItems) {
            addToRecentItems(item);
        }
    }
    
    //  USER METHODS
    public User findUserByUsername(String username) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(username)) {
                return user;
            }
        }
        return null;
    }
    
    public User findUserById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }
    
    public boolean addUser(User user) {
        if (findUserById(user.getId()) != null) {
            return false; // Duplicate ID
        }
        users.add(user);
        return true;
    }
    
    public boolean updateUser(String id, String name, String contact, String email, String password) {
        User user = findUserById(id);
        if (user != null) {
            user.setName(name);
            user.setContact(contact);
            user.setEmail(email);
            user.setPassword(password);
            return true;
        }
        return false;
    }
    
    public boolean deleteUser(String id) {
        User user = findUserById(id);
        if (user != null) {
           
            Object[] userRow = {
                user.getId(),
                user.getName(),
                user.getContact(),
                user.getEmail(),
                user.getPassword() 
            };
            deletedUserRows.add(userRow);
            
            if (deletedUserRows.size() > 10) {
                deletedUserRows.poll();
            }
            
            users.remove(user);
            return true;
        }
        return false;
    }
    
    //  MENU METHODS
    public MenuItem findMenuItemById(String id) {
        for (MenuItem item : menuItems) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
    
    public boolean addMenuItem(MenuItem item) {
        if (findMenuItemById(item.getId()) != null) {
            return false; // Duplicate ID
        }
        menuItems.add(item);
        addToRecentItems(item);
        return true;
    }
    
    public boolean updateMenuItem(String id, String name, double price, String category) {
        MenuItem item = findMenuItemById(id);
        if (item != null) {
            item.setName(name);
            item.setPrice(price);
            item.setCategory(category);
            return true;
        }
        return false;
    }
    
    public boolean deleteMenuItem(String id) {
        MenuItem item = findMenuItemById(id);
        if (item != null) {
            Object[] menuRow = {
                item.getId(),
                item.getName(),
                String.format("$%.2f", item.getPrice()),
                item.getCategory()
            };
            deletedMenuRows.add(menuRow);
           
            if (deletedMenuRows.size() > 10) {
                deletedMenuRows.poll();
            }
            
            menuItems.remove(item);
            recentMenuItems.remove(item);
            return true;
        }
        return false;
    }
    
    private void addToRecentItems(MenuItem item) {
        recentMenuItems.addFirst(item);
        if (recentMenuItems.size() > 5) {
            recentMenuItems.removeLast();
        }
    }
    
    // FOR CUSTOMER 
    public List<MenuItem> bubbleSortByPrice(boolean ascending) {
        List<MenuItem> sorted = new ArrayList<>(menuItems);
        int n = sorted.size();
        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                MenuItem current = sorted.get(j);
                MenuItem next = sorted.get(j + 1);
                
                boolean shouldSwap = ascending ? 
                    current.getPrice() > next.getPrice() : 
                    current.getPrice() < next.getPrice();
                
                if (shouldSwap) {
                    // Swap
                    sorted.set(j, next);
                    sorted.set(j + 1, current);
                }
            }
        }
        return sorted;
    }
    
    public List<MenuItem> filterByCategory(String category) {
        List<MenuItem> filtered = new ArrayList<>();
        for (MenuItem item : menuItems) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                filtered.add(item);
            }
        }
        return filtered;
    }
    
    // Binary Search 
    public MenuItem binarySearchMenuItem(String name) {
        List<MenuItem> sorted = new ArrayList<>(menuItems);
        sorted.sort((m1, m2) -> m1.getName().compareToIgnoreCase(m2.getName()));
        
        int left = 0;
        int right = sorted.size() - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            MenuItem midItem = sorted.get(mid);
            int comparison = midItem.getName().compareToIgnoreCase(name);
            
            if (comparison == 0) return midItem;
            if (comparison < 0) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }
    
    // Linear Search 
    public List<MenuItem> searchMenuItems(String keyword) {
        List<MenuItem> results = new ArrayList<>();
        String searchTerm = keyword.toLowerCase();
        
        for (MenuItem item : menuItems) {
            if (item.getName().toLowerCase().contains(searchTerm) ||
                item.getCategory().toLowerCase().contains(searchTerm)) {
                results.add(item);
            }
        }
        return results;
    }
    
    // GETTERS FOR DISPLAY 
    public List<MenuItem> getRecentMenuItems() {
        return new ArrayList<>(recentMenuItems);
    }
    
    // Get deleted menu rows for MenuRecords 
    public List<Object[]> getDeletedMenuRows() {
        // Convert Queue to List for display
        List<Object[]> menuHistory = new ArrayList<>();
        Queue<Object[]> temp = new LinkedList<>(deletedMenuRows);
        
        while (!temp.isEmpty()) {
            menuHistory.add(temp.poll());
        }
        return menuHistory;
    }
    
    // Get deleted user rows for UsersRecords 
    public List<Object[]> getDeletedUserRows() {
        List<Object[]> userHistory = new ArrayList<>();
        Queue<Object[]> temp = new LinkedList<>(deletedUserRows);
        
        while (!temp.isEmpty()) {
            userHistory.add(temp.poll());
        }
        return userHistory;
    }
    
    public List<MenuItem> getAllMenuItems() {
        return new ArrayList<>(menuItems);
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
    
    
}