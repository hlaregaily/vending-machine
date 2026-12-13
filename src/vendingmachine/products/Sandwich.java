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
public class Sandwich extends Product {
    // Constructor with a specific expiry date
    public Sandwich(String name, double price, LocalDate expiryDate) {
        super(name, price, expiryDate);
    }

    // Constructor with default expiry date (2 days)
    public Sandwich(String name, double price) {
        super(name, price, LocalDate.now().plusDays(2));
    }

    @Override
    public double calculatePrice() {
        return getPrice() + 5;
    }

    @Override
    public boolean isExpired() {
        return !getExpiryDate().isAfter(LocalDate.now());
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing sandwich: " + getName());
    }
    
    @Override
    public Product copy(){
        return new Sandwich(getName(), getPrice(), getExpiryDate());
    }
}
