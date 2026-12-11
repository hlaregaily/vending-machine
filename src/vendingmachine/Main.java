/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vendingmachine;
import java.util.Scanner;
import vendingmachine.machine.VendingMachine;
import vendingmachine.machine.ProductSlot;
import vendingmachine.payment.CashBox;
import vendingmachine.products.*;
import vendingmachine.users.Customer;
import vendingmachine.users.Operator;


public class Main {

    
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        VendingMachine machine = new VendingMachine(5);
        CashBox cashBox = new CashBox();
        Customer customer = new Customer(machine, cashBox);
        Operator operator = new Operator(machine, cashBox);  
        
        machine.restockSlot(1, new Snack("Chips", 25), 5);
        machine.restockSlot(2, new Drink("Water", 15), 5);
        machine.restockSlot(3, new Sandwich("Chicken Sandwich", 50), 5);
        
        int mainChoice;
        int customerChoice;
        int operatorChoice;
        do{
            System.out.println("===== VENDING MACHINE ====");
            System.out.println("1. Customer");
            System.out.println("2. Operator");
            System.out.println("3. Exit");
            System.out.println("Choose an option");
            
            mainChoice=scan.nextInt();
            
            switch(mainChoice){
            case 1:
                do{
                System.out.println("==== CUSTOMER MENU ====");
                System.out.println("1. View all available products");
                System.out.println("2. Insert money");
                System.out.println("3. Purchase a product");
                System.out.println("4. Request a refund");
                System.out.println("5. Return to main menu");
                
                customerChoice= scan.nextInt();
                switch(customerChoice){
                    case 1: 
                    customer.viewProducts();
                        break;
                        
                    case 2: 
                    System.out.println("Enter your amount");
                    double customerAmount = scan.nextDouble();
                    customer.insertMoney(customerAmount);
                        break;
                    
                    case 3: 
                    System.out.println("Enter the slot number of the product");
                    int customerSlotNumber = scan.nextInt();
                    customer.purchaseProduct(customerSlotNumber);
                        break;
                        
                    case 4:  
                    customer.refund();
                        break;
                    case 5:
                    System.out.println("Returning to main menu...");
                        break;
                    default: 
                    System.out.println("Invalid choice, try again.");
                        break;
                        
                }
                }while(customerChoice!= 5);
            break;
            
            case 2:
                do{
                    System.out.println("====OPERATOR MENU");
                    System.out.println("1. View all inventory");
                    System.out.println("2. Restock a product");
                    System.out.println("3. Add a new slot");
                    System.out.println("4. View total sales");
                    System.out.println("5. View number of slots");
                    System.out.println("6. Return to main menu");
                    
                    operatorChoice= scan.nextInt();
                    
                    switch(operatorChoice){
                    case 1:
                        operator.viewInventory();
                        break;
                    case 2:
                        System.out.println("Enter slot number:");
                        int slotNumber = scan.nextInt();
                        System.out.println("Choose product type:");
                        System.out.println("1. Snack");
                        System.out.println("2. Drink");
                        System.out.println("3. Sandwich");
                        int productChoice= scan.nextInt();
                        
                        Product selectedProduct =null;
                        
                        switch(productChoice){
                        case 1:
                            selectedProduct= new Snack("Chips", 25);
                            break;
                        case 2:
                            selectedProduct= new Drink("Water", 15);
                            break;
                        case 3:
                            selectedProduct= new Sandwich("Chicken Sandwich", 50);
                            break;
                        default:
                            System.out.println("Invalid product choice.");
                            break;
                        }
                        if(selectedProduct == null){
                            break;
                        }
                        
                        System.out.println("Enter quantity:");
                        int amount = scan.nextInt();
                        operator.restock(slotNumber,selectedProduct, amount );
                        System.out.println("Restocking operation completed.");
                        break;
                        
                    case 3 : 
                        System.out.println("Enter new slot number:");
                        int newSlotNumber= scan.nextInt();
                        operator.addNewSlot(newSlotNumber);
                        break;
                    
                    case 4:
                        operator.viewTotalSales();
                        break;
                        
                    case 5: 
                        operator.viewNumberOfSlots();
                        break;
                    case 6: 
                        System.out.println("Returning to main menu...");
                        break;
                    default:
                        System.out.println("Invalid choice. ");
                        break;   
                    }        
                }while(operatorChoice!=6); 
                break;
                
            case 3:
                System.out.println("Goodbye!");
                break;
            default:
                System.out.println("Invalid choice.");
                break;
            }
        } while(mainChoice !=3);   
    }  
}
