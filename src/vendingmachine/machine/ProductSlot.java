/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.machine;
import vendingmachine.products.Product;
import java.util.ArrayList;

/**
 *
 * @author hlare
 */
public class ProductSlot {
    private final int slotNumber;
    private final int capacity;
    private final ArrayList<Product> stock;

    // Constructor with default capacity
    public ProductSlot(int slotNumber) {
        this(slotNumber, 10);
    }

    // Constructor with custom capacity
    public ProductSlot(int slotNumber, int capacity) {
        if (slotNumber <= 0) {
            throw new IllegalArgumentException("Invalid slot number.");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        this.slotNumber = slotNumber;
        this.capacity = capacity;
        this.stock = new ArrayList<>();
    }

    // Getters
    public int getSlotNumber() {
        return slotNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public ArrayList<Product> getStock() {
        return new ArrayList<>(stock);
    }

    // Get total quantity
    public int getQuantity() {
        return stock.size();
    }

    // Get quantity of non-expired products
    public int getAvailableQuantity() {
        int count = 0;

        for (Product product : stock) {
            if (!product.isExpired()) {
                count++;
            }
        }

        return count;
    }
    public Product getNextAvailableProduct(){
        for(Product product : stock){
            if(!product.isExpired()){
                return product;
            }
        }
        return null;
    }

    // Check if slot is empty
    public boolean isEmpty() {
        return stock.isEmpty();
    }

    // Check if slot is full
    public boolean isFull() {
        return stock.size() >= capacity;
    }

    // Check if a product is available
    public boolean isAvailable() {
        return getNextAvailableProduct() !=null;
    }

    // Restock slot
    void restock(Product product, int amount) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }

        if (product.isExpired()) {
            throw new IllegalArgumentException("Cannot restock expired products.");
        }

        if (stock.size() + amount > capacity) {
            throw new IllegalArgumentException("Not enough space in slot.");
        }

        // Ensure the same product type and name
        if (!stock.isEmpty()) {
            Product existing = stock.get(0);

            if (!existing.getName().equalsIgnoreCase(product.getName())
                    || !existing.getClass().equals(product.getClass())) {
                throw new IllegalArgumentException(
                        "This slot already contains another product."
                );
            }
        }

        for (int i = 0; i < amount; i++) {
            stock.add(product.copy());
        }

        System.out.println(amount + " units added to slot " + slotNumber);
    }

    // Dispense one non-expired product
    Product dispenseOne() {
        for (int i = 0; i < stock.size(); i++) {
            Product product = stock.get(i);

            if (!product.isExpired()) {
                stock.remove(i);
                product.dispense();
                return product;
            }
        }

        System.out.println("No available products in this slot.");
        return null;
    }

    // Display slot information
    public void displaySlot() {
        System.out.println("\nSlot Number: " + slotNumber);

        if (stock.isEmpty()) {
            System.out.println("Slot is empty.");
        } else {
            System.out.println("Product: " + stock.get(0).getName());
            System.out.println("Total Quantity: " + getQuantity());
            System.out.println("Available Quantity: " + getAvailableQuantity());
            System.out.println("Capacity: " + capacity);
        }
    }
    
    public void displayCustomerSlot(){
        Product product= getNextAvailableProduct();
        if(product==null){
            System.out.println("Slot "+ slotNumber+ " - Unavailable");
        }
        else{
            System.out.println("Slot "+ slotNumber);
            System.out.println("Product:" + product.getName());
            System.out.println("Price:"+ product.calculatePrice()+ " EGP\n  ");
        }
    }      
    
    int removeExpiredProducts(){
        int originalQuantity= stock.size();
        stock.removeIf(product -> product.isExpired());
        int removedQuantity = originalQuantity - stock.size();
        return removedQuantity;
    }
}
