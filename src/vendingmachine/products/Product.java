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
public abstract class Product implements Dispensible {
    private String name;
    private double price;
    private LocalDate expiryDate;

    // Constructor
    public Product(String name, double price, LocalDate expiryDate) {
        setName(name);
        setPrice(price);
        setExpiryDate(expiryDate);
    }
    
    

    // Getters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    // Setters with validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero.");
        }
        this.price = price;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        if (expiryDate == null) {
            throw new IllegalArgumentException("Expiry date cannot be null.");
        }
        this.expiryDate = expiryDate;
    }

    // Abstract methods
    public abstract double calculatePrice();

    public abstract boolean isExpired();
    @Override
    public abstract void dispense();
    public abstract Product copy();
    

    // Overloaded method for discounts
    public double calculatePrice(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Invalid discount percentage.");
        }

        return calculatePrice() * (1 - discountPercentage / 100);
    }

    // Display product information
    public void displayDetails() {
        System.out.println("Product: " + name);
        System.out.println("Price: " + calculatePrice());
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Expired: " + isExpired());
    }
}
