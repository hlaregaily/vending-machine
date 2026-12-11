/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.users;
import vendingmachine.machine.VendingMachine;
import vendingmachine.machine.ProductSlot;
import vendingmachine.payment.CashBox;
import vendingmachine.products.Product;

/**
 *
 * @author hlare
 */
public class Operator {
    private VendingMachine machine;
    private CashBox cashBox;
    
    public Operator(VendingMachine machine,CashBox cashBox){
        this.machine = machine;
        this.cashBox= cashBox;
    }
    
    public void restock(int slotNumber, Product product, int amount){
        machine.restockSlot(slotNumber, product, amount);
    }
    
    public void viewTotalSales(){
        System.out.println(cashBox.getTotalSales());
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
    

    
}

