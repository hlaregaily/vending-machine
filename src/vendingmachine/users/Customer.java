/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vendingmachine.users;
import vendingmachine.machine.VendingMachine;
import vendingmachine.payment.CashBox;
import vendingmachine.products.Product;
/**
 *
 * @author hlare
 */
public class Customer {
    private VendingMachine machine;
    private CashBox cashBox;


public Customer(VendingMachine machine, CashBox cashBox){
    this.machine = machine;
    this.cashBox = cashBox;
}

public void viewProducts(){
    machine.displayAllSlots();
}

public void insertMoney(double amount){
    cashBox.insertMoney(amount);
}

public void refund(){
    cashBox.refund();
}

public void purchaseProduct(int slotNumber){
    if(!machine.checkAvailability(slotNumber)){
        System.out.println("Product is unavailable.");
        return;
    }
    Product product = machine.findSlot(slotNumber).getStock().get(0);
    double price = product.calculatePrice(); 
    if(cashBox.makePayment(price)){
        machine.dispenseProduct(slotNumber);
    }
}
}