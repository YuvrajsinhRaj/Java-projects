package com.inventory;

public class Item {
    private String name;
    private int quantity;
    private double price;

    // constructor
    public Item(String name,int quantity,double price){
        this.name=name;
        this.quantity=quantity;
        this.price=price;
    }

    // getters
    public String getName(){
        return name;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getPrice(){
        return price;
    }

    // setters
    public void setName(String name){
        this.name=name;
    }
    public void setQuantity(int quantity){
        this.quantity=quantity;
    }
    public void setPrice(double price){
        this.price=price;
    }

    @Override
    public String toString(){
        return "Item{name:"+name+", quantity:"+quantity+", price:"+price+"}";
    }
}
    