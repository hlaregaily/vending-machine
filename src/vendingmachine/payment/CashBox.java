/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.payment;
import vendingmachine.products.Product;
/**
 *
 * @author hlare
 */
public class CashBox {
     private double balance;
    private double totalSales;

    // Constructor
    public CashBox() {
        balance = 0;
        totalSales = 0;
    }

    // Accept banknotes
    public void insertMoney(double amount) {

        if (amount != 20 && amount != 50 &&
            amount != 100 && amount != 200) {

            System.out.println("Invalid banknote.");
            return;
        }

        balance += amount;

        System.out.println("Money inserted: " + amount);
        System.out.println("Current balance: " + balance);
    }

    // Check if customer has enough money
    public boolean hasEnoughMoney(double price) {
        return balance >= price;
    }

    // Process payment
    public boolean makePayment(double price) {

        if (price <= 0) {
            System.out.println("Invalid price.");
            return false;
        }

        if (!hasEnoughMoney(price)) {
            System.out.println("Insufficient money.");
            System.out.println("You need " + (price - balance) + " more.");
            return false;
        }

        double change = balance - price;

        totalSales += price;

        System.out.println("Payment successful!");
        System.out.println("Change: " + change);

        balance = 0;

        return true;
    }

    // Overloaded payment method using a Product object
    public boolean makePayment(Product product) {

        if (product == null) {
            System.out.println("Invalid product.");
            return false;
        }

        return makePayment(product.calculatePrice());
    }

    // Refund customer
    public double refund() {

        double refundedAmount = balance;

        balance = 0;

        System.out.println("Refund: " + refundedAmount);

        return refundedAmount;
    }

    // Getters
    public double getBalance() {
        return balance;
    }

    public double getTotalSales() {
        return totalSales;
    }
}
