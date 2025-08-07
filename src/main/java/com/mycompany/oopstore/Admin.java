/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopstore;

/**
 *
 * @author Chukwuemeka
 */
public class Admin extends User {
    
    public Admin(String username) {
        super(username);
    }
    
    
    @Override
    public void displayMenu() {
        System.out.println("\n----- Admin Menu -----");
        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Exit");
    }
}
