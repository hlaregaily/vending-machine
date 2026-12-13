/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.machine;
import java.util.ArrayList;
import vendingmachine.products.Product;
import vendingmachine.payment.CashBox;
/**
 *
 * @author hlare
 */
public class VendingMachine {
    private final ArrayList<ProductSlot> slots;
    private final CashBox cashBox = new CashBox();
    
    public void insertMoney(double amount){
        cashBox.insertMoney(amount);
    }
    public double getBalance(){
       return cashBox.getBalance();
    }
    public double getTotalSales(){
       return cashBox.getTotalSales();
    }
    public double refund(){
       return cashBox.refund();
    }
    
    public void purchaseProduct(int slotNumber){
        Product product= getProductBySlot(slotNumber);
        if(product==null){
            System.out.println("Product is unavailable.");
            return;
        }
        if(cashBox.makePayment(product)){
            dispenseProduct(slotNumber);
        }       
    }

    // Empty machine constructor
    public VendingMachine() {
        slots = new ArrayList<>();
    }

    // Constructor that creates a specific number of slots
    public VendingMachine(int numberOfSlots) {
        if (numberOfSlots <= 0) {
            throw new IllegalArgumentException("Number of slots must be positive.");
        }

        slots = new ArrayList<>();

        for (int i = 1; i <= numberOfSlots; i++) {
            slots.add(new ProductSlot(i));
        }
    }

    // Add a new slot
    public void addSlot(ProductSlot slot) {
        if (slot == null) {
            throw new IllegalArgumentException("Slot cannot be null.");
        }

        if (findSlot(slot.getSlotNumber()) != null) {
            throw new IllegalArgumentException("Slot number already exists.");
        }

        slots.add(slot);
    }

    // Find a slot using its number
    public ProductSlot findSlot(int slotNumber) {
        for (ProductSlot slot : slots) {
            if (slot.getSlotNumber() == slotNumber) {
                return slot;
            }
        }

        return null;
    }

    // Check product availability
    public boolean checkAvailability(int slotNumber) {
        ProductSlot slot = findSlot(slotNumber);

        return slot != null && slot.isAvailable();
    }

    // Restock a slot
    public void restockSlot(int slotNumber, Product product, int amount) {
        ProductSlot slot = findSlot(slotNumber);

        if (slot == null) {
            throw new IllegalArgumentException("Slot does not exist.");
        }

        slot.restock(product, amount);
    }

    // Dispense a product
    private Product dispenseProduct(int slotNumber) {
        ProductSlot slot = findSlot(slotNumber);

        if (slot == null) {
            System.out.println("Invalid slot number.");
            return null;
        }

        if (!slot.isAvailable()) {
            System.out.println("Product is unavailable.");
            return null;
        }

        return slot.dispenseOne();
    }

    // Display all slots
    public void displayAllSlots() {
        System.out.println("\n===== VENDING MACHINE =====");

        for (ProductSlot slot : slots) {
            slot.displaySlot();
        }
    }
    
    public void displayAllAvailableProducts(){
        System.out.println("\n==== AVAILABLE PRODUCTS ====");
        for(ProductSlot slot : slots){
            slot.displayCustomerSlot();
        }
    }

    // Get number of slots
    public int getNumberOfSlots() {
        return slots.size();
    }
    
    public Product getProductBySlot(int slotNumber){
        ProductSlot slot = findSlot(slotNumber);
        if(slot==null){
            throw new IllegalArgumentException("Slot does not exist.");
        }
        else{
            return slot.getNextAvailableProduct();
        }
    }
    
    public int removeAllExpiredProducts(){
        int totalRemoved =0;
        for(ProductSlot slot : slots){
            totalRemoved+= slot.removeExpiredProducts();
        }
        return totalRemoved;
    }
    
    
}
