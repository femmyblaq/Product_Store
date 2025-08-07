/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;
import com.mycompany.oopstore.Product;
import java.util.*;

/**
 *
 * @author Chukwuemeka
 */
public class Store {   
    private List<Product> products = new ArrayList<>();
    
    
    public void addProduct(Product p) {
        products.add(p);
        System.out.println(p.getName() + " added to the store.");
    }
    
    public void displayProduct() {
        System.out.println("\n ----------- Product List -----------");
        
        
        for(int i = 0; i<products.size(); i++) {
            System.out.print((i + 1) + ". ");
            products.get(i).displayInfo();
        }
    }
    
    public List<Product> getProducts(){
        return products;
    }
}
