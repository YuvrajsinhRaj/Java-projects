package com.inventory;
import java.util.*;

public class Inventory<T>{
    private List<T> items;

    // constructor
    public Inventory(){
        items=new ArrayList<>();
    }

    // method to get items
    public void addItem(T item){
        try{
            if(item == null) {
                throw new IllegalArgumentException("Item cannot be null");
            }else{
                items.add(item);
                System.out.println("Item added successfully."+item);
            }
        }catch(Exception e){
            System.out.println("Error adding item: " + e.getMessage());
        }
    } 

    // remove item
    public void removeItem(T item) {
        try {
            if (!items.contains(item)) {
                throw new IllegalArgumentException("Item not found in inventory.");
            }
            items.remove(item);
            System.out.println("Item removed successfully: " + item);
        } catch (Exception e) {
            System.out.println("Error removing item: " + e.getMessage());
        }
    }

    // method to get all items
    public void viewItems() {
        if (items.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            System.out.println("Inventory items:");
            for (T item : items) {
                System.out.println(item);
            }
        }
    }

    // Getter method for items
    public List<T> getItems() {
        return items;
    } 
}