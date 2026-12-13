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
public class Snack extends Product  {
    // Constructor with a specific expiry date
    public Snack(String name, double price, LocalDate expiryDate) {
        super(name, price, expiryDate);
    }

    // Constructor with default expiry date (180 days)
    public Snack(String name, double price) {
        super(name, price, LocalDate.now().plusDays(180));
    }

    @Override
    public double calculatePrice() {
        return getPrice();
    }

    @Override
    public boolean isExpired() {
        return getExpiryDate().isBefore(LocalDate.now());
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing snack: " + getName());
    }
    
    @Override
    public Product copy(){
        return new Snack(getName(), getPrice(), getExpiryDate());
    }
}
