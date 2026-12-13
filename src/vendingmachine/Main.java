/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vendingmachine;
import java.util.Scanner;
import vendingmachine.machine.VendingMachine;
import vendingmachine.machine.ProductSlot;
import vendingmachine.products.*;
import vendingmachine.users.Customer;
import vendingmachine.users.Operator;


    public class Main {

    
        public static int readInt(Scanner scan){
            while(true){
                if(scan.hasNextInt()){
                    int number= scan.nextInt();
                    return number;
                }
                else{
                    System.out.println("Invalid input. Please enter a whole number");
                    scan.next();
                }
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        VendingMachine machine = new VendingMachine(5);
        Customer customer = new Customer(machine);
        Operator operator = new Operator(machine);  
        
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
            
            mainChoice=readInt(scan);
            
            switch(mainChoice){
            case 1:
                do{
                System.out.println("==== CUSTOMER MENU ====");
                System.out.println("1. View all available products");
                System.out.println("2. Purchase a product");
                System.out.println("3. Return to main menu\n");
                
                customerChoice= readInt(scan);
                switch(customerChoice){
                    case 1: 
                    customer.viewProducts();
                        break;
                        
                    case 2: 
                    customer.viewProducts();
                    System.out.println("Enter your product's slot number: ");
                    int customerSlotNumber=readInt(scan);
                    Product selectedItem;
                    
                    try{
                        selectedItem= customer.selectProduct(customerSlotNumber); 
                    }
                    catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                        break;
                    }
                    if(selectedItem==null){
                        System.out.println("Product is unavailable.");
                        break;
                    }
                    double price= selectedItem.calculatePrice();
                    System.out.println("Selected product: "+  selectedItem.getName());
                    System.out.println("Price: "+ price+ "EGP\n");
                    boolean cancelled= false;
                    while(customer.getBalance()<price){
                        System.out.println("Remaining amount: " + (price - customer.getBalance())+ " EGP");
                        System.out.println("Insert a banknote (20, 50, 100, 200) or 0 to cancel:");
                        int amount= readInt(scan);
                        if(amount==0){
                            System.out.println("Purchase cancelled.");
                            customer.endSession();
                            cancelled=true;
                            break;
                        }
                        customer.insertMoney(amount); 
                    }
                    if(!cancelled){
                        customer.purchaseProduct(customerSlotNumber);
                    }
                    break;
                    case 3:
                    customer.endSession();
                    System.out.println("Returning to main menu...");
                        break;
                    default: 
                    System.out.println("Invalid choice, try again.");
                        break;
                        
                }
                }while(customerChoice!= 3);
            break;
            
            case 2:
                do{
                    System.out.println("====OPERATOR MENU");
                    System.out.println("1. View all inventory");
                    System.out.println("2. Restock a product");
                    System.out.println("3. Add a new slot");
                    System.out.println("4. View total sales");
                    System.out.println("5. View number of slots");
                    System.out.println("6. Remove expired products");
                    System.out.println("7. Return to main menu");
                    
                    operatorChoice= readInt(scan);
                    
                    switch(operatorChoice){
                    case 1:
                        operator.viewInventory();
                        break;
                    case 2:
                        System.out.println("Enter slot number:");
                        int slotNumber = readInt(scan);
                        System.out.println("Choose product type:");
                        System.out.println("1. Snack");
                        System.out.println("2. Drink");
                        System.out.println("3. Sandwich");
                        int productChoice= readInt(scan);
                        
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
                        int amount = readInt(scan);
                        try{
                        operator.restock(slotNumber,selectedProduct, amount );
                        System.out.println("Restocking operation completed.");
                        }
                        catch(IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }
                        break;
                        
                    case 3 : 
                        System.out.println("Enter new slot number:");
                        int newSlotNumber= readInt(scan);
                        try{
                            operator.addNewSlot(newSlotNumber);
                            System.out.println("New slot added successfully.");
                        }catch(IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }
                        break;
                          
                       
                    
                    case 4:
                        operator.viewTotalSales();
                        break;
                        
                    case 5: 
                        operator.viewNumberOfSlots();
                        break;
                    case 6: 
                        operator.removeExpiredProducts();
                        break;
                    case 7:
                        System.out.println("Returning to main menu...");
                        break;
                    default:
                        System.out.println("Invalid choice. ");
                        break;   
                    }        
                }while(operatorChoice!=7); 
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
