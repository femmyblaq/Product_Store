/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oopstore;
import java.util.*;
import services.Store;
/**
 *
 * @author Chukwuemeka
 */
public class Main {

    public static void main(String[] args) {
        Store store = new Store();
        Scanner input = new Scanner(System.in);
        
        System.out.println("Welcome to OOP Store!");
        store.addProduct(new Product("Freezer", 110.50, 5));
        store.addProduct(new Product("Washing Machine", 290.99, 3));
        store.addProduct(new Product("Samsung TV", 520.50, 15));
        store.addProduct(new Product("Power Bank", 40.00, 35));
        store.addProduct(new Product("Monitor", 150.00, 10));
        System.out.print("Enter username: ");
        String username = input.nextLine();
        
        
        System.out.println("Are you an Admin (a) or Customer (c)?");
        String role = input.nextLine();
        
        User user = null;
        if(role.equalsIgnoreCase("a")) {
            user = new Admin(username);       
        }else if(role.equalsIgnoreCase("c")) {
            user = new Customer(username);
        }else {
            System.out.println("Invalid choice enter (a / c).");
        }
        
        
        boolean exit = false;
        
        do{
            user.displayMenu();
            System.out.print("Enter an option: ");
            int ch = input.nextInt();
            
            if(user instanceof Admin) {
                switch(ch) {
                    case 1:
                        System.out.print("Product name: ");
                        String name = input.next();
                        System.out.print("Price: ");
                        double price = input.nextDouble();
                        System.out.print("Quatity: ");
                        int qty = input.nextInt();
                        
                        
                        store.addProduct(new Product(name, price, qty));
                        break;
                    case 2:
                        store.displayProduct();
                        break;
                    case 3:
                        exit = true;
                        break;
                }
                
            
                
            }else if(user instanceof Customer){
               switch(ch) {
                    case 1:
                        store.displayProduct();
                        break;
                    case 2:
                        store.displayProduct();
                        System.out.print("What product do you want to purchase: ");
//                        System.out.print("Product name: ");
                        int index = input.nextInt() - 1;
                        System.out.print("How many quantity would you like to get? ");
                        int qtyAmt = input.nextInt();
                        if(index >= 0 && index < store.getProducts().size()) {
                            Product p = store.getProducts().get(index);
                            if(p.getQuantity() > 0) {
                                p.setQuantity(p.getQuantity() - 1);
                                
                                System.out.println("You got "+ p.getName() + " from OOP STORE!!");
                            }else {
                                System.out.println("The product "+ p.getName() + " is out of stock..");
                            }
                        }else {
                            System.out.println("Invalid choice as no product has that index..");
                        }
//                        store.addProduct();
                        break;
                    case 3:
                        exit = true;
                        break;
                } 
            }
        }while(!exit);
     
        System.out.println("Thank you for using OOP STORE!!");
        input.close();
    }
}
