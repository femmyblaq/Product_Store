/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oopstore;

/**
 *
 * @author Chukwuemeka
 */
public class Customer extends User {
    
    public Customer(String username) {
        super(username);
    }
    
    @Override
    public void displayMenu() {
        System.out.println("\n----- Customer Menu -----");
        System.out.println("1. View Products");
        System.out.println("2. Buy Product");
        System.out.println("3. Exit");
    }
}
