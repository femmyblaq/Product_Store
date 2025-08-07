/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopstore;

/**
 *
 * @author Chukwuemeka
 */
public class Product {
    private String pName;
    private double price;
    private int quantity;
    
    public Product(String name, double p, int quan) {
        this.pName = name;
        this.price = p;
        this.quantity = quan;
    }
    
    
    //Get attributes
    public String getName() {
        return pName;
    }
    public double getPrice() {return price;}
    public int getQuantity() {return quantity;}
    //Set attributes
    public String setName(String name) {
        return pName = name;
    }
    public int setQuantity(int q) {
        return quantity = q;
    }
    
    
    //Display Info
    
    public void displayInfo() {
        System.out.println(pName + " - $" + price + " qty: " + quantity);
    }
    
}
