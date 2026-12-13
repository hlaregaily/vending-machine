/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.users;
import vendingmachine.machine.VendingMachine;
import vendingmachine.machine.ProductSlot;
import vendingmachine.products.Product;

/**
 *
 * @author hlare
 */
public class Operator {
    private final VendingMachine machine;
    
    public Operator(VendingMachine machine){
        this.machine = machine;
    }
    
    public void restock(int slotNumber, Product product, int amount){
        machine.restockSlot(slotNumber, product, amount);
    }
    
    public void viewTotalSales(){
        System.out.println(machine.getTotalSales());
    }
    public void viewInventory(){
        machine.displayAllSlots();
    }
    public void addNewSlot(int slotNumber){
        ProductSlot slot = new ProductSlot(slotNumber);
        machine.addSlot(slot);
    }
    public void viewNumberOfSlots() {
        System.out.println("Total slots: " + machine.getNumberOfSlots());
    }
    
    public void removeExpiredProducts(){
        int expiredProducts=machine.removeAllExpiredProducts();
        if(expiredProducts==0){
            System.out.println("No expired products found.");
        }
        else{
            System.out.println(expiredProducts + " expired products were successfully removed.");
        }
    }

    
}

