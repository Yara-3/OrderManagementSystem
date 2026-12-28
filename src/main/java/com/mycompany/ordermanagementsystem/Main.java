/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ordermanagementsystem;

import com.mycompany.ordermanagementsystem.Order;
import com.mycompany.ordermanagementsystem.OrderItem;
import com.mycompany.ordermanagementsystem.Product;
import com.mycompany.ordermanagementsystem.Store;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Ahmed abdelhafez
 */
public class Main {

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        Store store=new Store();
        
        while(true){
            printMune();
            System.out.println("choise your option: ");
            String choiseInput;
            choiseInput=input.nextLine().trim();
            
            int choice;
            try{
                choice=Integer.parseInt(choiseInput);
            }
            catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                continue;
            }
            if(choice==0){
                System.out.println("Goodbye!");
                break;
            }
            
            try{
                switch(choice){
                    case 1:
                        viewProducts(store);
                        break;
                    case 2:
                       createNewOrder(store,input);
                       break;
                    case 3:
                        addProductToOrder(store,input);
                        break;
                    case 4:
                        removeProductFromOrder(store,input);
                        break;
                    case 5:
                        viewOrderDetails(store,input);
                        break;
                    case 6:
                        payForOrder(store,input);
                        break;
                    case 7:
                        shipOrder(store,input);
                        break;
                    case 8:
                        markOrderAsDelivered(store,input);
                        break;
                    case 9:
                        cancelOrder(store,input);
                        break;
                    case 10:
                        viewAllOrders(store);
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            }catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        input.close();
    }

    private static void printMune() {
        
        
        System.out.println("\n===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
            
        
    }

    private static void viewProducts(Store store) {
        System.out.println(" \n View Catalog");   
        
        
        
        System.out.printf("%-6s %-18s %-10s %s%n", "ID", "Name", "Price", "Pricing");
        for (Product p : store.getCatalog()) {
            System.out.printf("%-6s %-18s %-10.2f %s%n",
                    p.getId(), p.getName(), p.getBasePrice(), p.getPricingNote());
        
        }
        
    }

    private static void createNewOrder(Store store, Scanner input) {
        
        System.out.println("Customer name:");
        String customerName=input.nextLine();
        Order order=store.createOrder(customerName);
        System.out.println("order"+order.getOrderid()+ " created for " + order.getCustomerName() + ". Status: " + order.getStatus());
        
        
        
        
    }

    private static void addProductToOrder(Store store, Scanner input) {
        System.out.println("Order ID:  ");
        
        Order order=store.findOrder(input.nextLine());
        
         System.out.print("Product ID: ");
        Product product = store.findProduct(input.nextLine());

        System.out.print("Quantity: ");
        int quantity;
        try {
            quantity = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
            return;
        }

        OrderItem line = order.addItem(product, quantity);
        
        
        
        
        
    }

    private static void removeProductFromOrder(Store store, Scanner input) {
        
        System.out.println("Order ID:  ");
        Order order=store.findOrder(input.nextLine());
        
        System.out.println("Product ID:  ");
        String productId=input.nextLine().trim();
        
        order.removeItmem(productId);
        
        
        System.out.printf("Removed %s from %s. New total: %.2f%n",
                productId.toUpperCase(), order.getOrderid(), order.calculateTotal()); 
        
    }

    private static void viewOrderDetails(Store store, Scanner input) {
         
        
        System.out.print("Order ID: ");
        Order order = store.findOrder(input.nextLine());

        System.out.println("--------------------------------------------------");
        System.out.printf("Order: %-15s Customer: %s%n", order.getOrderid(), order.getCustomerName());
        System.out.println("Status: " + order.getStatus() + " (" + order.getStatus().getLabel() + ")");

        List<OrderItem> items = order.getItems();
        if (items.isEmpty()) {
            System.out.println("(no items yet)");
        } else {
            System.out.printf("%-3s %-18s %-6s %s%n", "#", "Product", "Qty", "Line Total");
            for (int i = 0; i < items.size(); i++) {
                OrderItem item = items.get(i);
                System.out.printf("%-3d %-18s %-6d %.2f%n",
                        (i + 1), item.getProduct().getName(), item.getQunatity(), item.getTotal());
            }
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("Order Total: %.2f%n", order.calculateTotal());

        if (!order.getPaymentMethodName().isEmpty()) {
            System.out.println("Paid with: " + order.getPaymentMethodName());
            System.out.printf("Fee: %.2f | Amount charged: %.2f%n", order.getPaymentfee(), order.getAmountpaid());
        
        
        }
        
        
    }

    private static void payForOrder(Store store, Scanner input) {
         
        System.out.print("Order ID: ");
        Order order = store.findOrder(input.nextLine());

        System.out.printf("Order total: %.2f%n", order.calculateTotal());
        System.out.println("Payment method: 1. Cash on Delivery  2. Card  3. Wallet");
        System.out.print("Choose method: ");

        int methodChoice;
        try {
            methodChoice = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
            return;
        }
       PaymentMethod method;
        switch (methodChoice) {
            case 1:
                method = new CashOnDelivery();
                break;
            case 2:
                System.out.print("Card holder name: ");
                String holderName = input.nextLine();
                System.out.print("Card number: ");
                String cardNumber = input.nextLine().trim();
                System.out.print("Available limit: ");
                double limit;
                try {
                    limit = Double.parseDouble(input.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid number.");
                    return;
                }
                method = new CardPayment(holderName, cardNumber, limit);
                break;
        
        
        case 3:
                System.out.print("Phone number: ");
                String phone = input.nextLine().trim();
                System.out.print("Balance: ");
                double balance;
                try {
                    balance = Double.parseDouble(input.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid number.");
                    return;
                }
                method = new WalletPayment(phone, balance);
                break;
            default:
                System.out.println("Error: Invalid payment method choice.");
                return;
        }
     
        
        boolean success = order.pay(method);
        if (success) {
            System.out.println("Payment successful with " + method.getName() + ".");
            System.out.printf("Order total: %.2f | Fee: %.2f | Amount charged: %.2f%n",
                    order.calculateTotal(), order.getPaymentfee(), order.getAmountpaid());
            System.out.println("Order " + order.getOrderid() + " is now " + order.getStatus() + ".");
        } else {
            System.out.println("Payment declined by " + method.getName() + ". Order " + order.getOrderid() + " is still " + order.getStatus() + ".");
        }
        
    }

    private static void shipOrder(Store store, Scanner input) {
        
        
        System.out.print("Order ID: ");
        Order order = store.findOrder(input.nextLine());
        order.ship();
        System.out.println("Order " + order.getOrderid() + " is now " + order.getStatus() + ".");
        
        
        
    }

    private static void markOrderAsDelivered(Store store, Scanner input) {
        
        System.out.print("Order ID: ");
        Order order = store.findOrder(input.nextLine());
        order.deliver();
        System.out.println("Order " + order.getOrderid() + " is now " + order.getStatus() + ".");
        
        
        
        
    }

    private static void cancelOrder(Store store, Scanner input) {
       
         System.out.print("Order ID: ");
        Order order = store.findOrder(input.nextLine());

        double feeBeforeCancel = order.getPaymentfee();
        double refund = order.cancel();

        System.out.println("Order " + order.getOrderid() + " is now " + order.getStatus() + ".");
        if (refund > 0) {
            System.out.printf("Refund: %.2f (the payment fee of %.2f is not refunded)%n", refund, feeBeforeCancel);
        } else {
            System.out.println("No refund is needed.");
        }
    }

    

    private static void viewAllOrders(Store store) {
          
        List<Order> allOrders = store.getAllOrders();
        if (allOrders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        System.out.println("\n--- All Orders ---");
        System.out.printf("%-10s %-18s %-7s %-10s %s%n", "Order ID", "Customer", "Lines", "Total", "Status");
        for (Order o : allOrders) {
            System.out.printf("%-10s %-18s %-7d %-10.2f %s%n",
                    o.getOrderid(), o.getCustomerName(), o.getItems().size(), o.calculateTotal(), o.getStatus());
        }
    }
        
        
    }

