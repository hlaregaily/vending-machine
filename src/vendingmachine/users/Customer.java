/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.users;
import vendingmachine.machine.VendingMachine;
import vendingmachine.products.Product;
/**
 *
 * @author hlare
 */
public class Customer {
    private final VendingMachine machine;


public Customer(VendingMachine machine){
    this.machine = machine;
}

public void viewProducts(){
    machine.displayAllAvailableProducts();
}

public void insertMoney(double amount){
    machine.insertMoney(amount);
}

public void refund(){
    machine.refund();
}
public void endSession(){
    if(getBalance()>0){
        System.out.println("Returning remaining balance");
        refund();
    }
}

public void purchaseProduct(int slotNumber){
    machine.purchaseProduct(slotNumber);     
}

public Product selectProduct(int slotNumber){
    return machine.getProductBySlot(slotNumber);
}
public double getBalance(){
    return machine.getBalance();
}
}