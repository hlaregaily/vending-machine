/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.products;
import java.time.LocalDate;

/**
 *
 * @author hlare
 */
public class Drink extends Product {
     // Constructor with a specific expiry date
    public Drink(String name, double price, LocalDate expiryDate) {
        super(name, price, expiryDate);
    }

    // Constructor with default expiry date (365 days)
    public Drink(String name, double price) {
        super(name, price, LocalDate.now().plusDays(365));
    }

    @Override
    public double calculatePrice() {
        return getPrice() + 2;
    }

    @Override
    public boolean isExpired() {
        return getExpiryDate().isBefore(LocalDate.now());
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing drink: " + getName());
    }
    
    @Override
    public Product copy(){
        return new Drink(getName(), getPrice(), getExpiryDate());
    }
    
}
