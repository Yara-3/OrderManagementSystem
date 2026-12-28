/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

import static com.mycompany.ordermanagementsystem.OrderStatus.PENDING;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Ahmed abdelhafez
 */
public class Order {
    private final String orderid;
    private final String customerName;
    private final List<OrderItem>items;
    private OrderStatus status;
    private String PaymentMethodName;
    private double paymentfee;
    private double amountpaid;

    public Order(String orderid, String customerName) {
        if(orderid==null || orderid.trim().isEmpty()){
      throw new IllegalArgumentException("Order ID cannot be null or blank.");

        }
        
        if(customerName==null || customerName.trim().isEmpty()){
      throw new IllegalArgumentException("Customer name cannot be empty.");

        }
        
        
        this.orderid = orderid.trim();
        this.customerName = customerName.trim();
        this.items=new ArrayList<>();
        this.status=OrderStatus.PENDING;
        this.PaymentMethodName="";
        this.paymentfee=0.0;
        this.amountpaid=0.0;
        
    }

    public String getOrderid() {
        return orderid;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
    return Collections.unmodifiableList(items);

        
        
    }

    public OrderStatus getStatus() {
        return status;
        
        
    }

    public String getPaymentMethodName() {
        return PaymentMethodName;
    }

    public double getPaymentfee() {
        return paymentfee;
    }

    public double getAmountpaid() {
        return amountpaid;
    }
    
    public void ensurecanMoveTo(OrderStatus nextstatus){
        if(!status.canMoveTo(nextstatus)){
      throw new IllegalStateException("Cannot move order " + orderid + " from " + status + " to " + nextstatus + ".");

        }}
        
         public OrderItem addItem(Product product, int quantity) {
            if(status!=PENDING) {
             
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: ");
            }
            if( product==null){
           throw new IllegalStateException("product must be not null: ");

            }
            
if(quantity<1 || quantity>50){
   throw new IllegalArgumentException("Quantity must be between 1 and 50.");

}
for (OrderItem item : items) {
    if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {
        item.increaseQunatity(quantity); 
        return item;
    }}
      
OrderItem newItem=new OrderItem(product,quantity);
items.add(newItem);
return newItem;
         }
public void removeItmem(String productId){
    
    if(status!= OrderStatus.PENDING){
                    throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: ");
        
    }
   if(productId==null || productId.trim().isEmpty()){
    throw new IllegalArgumentException("Product ID cannot be blank.");

   }
   String targetId=productId.trim();
   for(int i=0;i<items.size();i++){
    if(items.get(i).getProduct().getId().equalsIgnoreCase(targetId)){
        items.remove(i);
        return;
    }   
   }
        

            throw new IllegalArgumentException("Product " + targetId.toUpperCase() + " is not in order " + orderid + ".");

}
public double calculateTotal(){
    double total=0.0;
    for(OrderItem item:items){
        total+=item.getTotal();
        
    }  
    return total;
}
    public boolean pay(PaymentMethod method){
        if(method==null ){
            
                        throw new IllegalArgumentException("Payment method cannot be null.");

        }
      ensurecanMoveTo(OrderStatus.PAID);  
    
    if(items.isEmpty()){
                    throw new IllegalStateException("Cannot pay for an empty order.");
    }

    double total=calculateTotal();
    double fee=method.calculateFee(total);
    double totalToPay=total+fee;
if (method.pay(totalToPay)) {
            this.PaymentMethodName = method.getName();
            this.paymentfee = fee;
            this.amountpaid = totalToPay;
            this.status = OrderStatus.PAID;
            return true;
        }
        return false;
    }
    public void ship(){
        ensurecanMoveTo(OrderStatus.SHIPPED);
        this.status = OrderStatus.SHIPPED;
    }
    
    
     public void deliver() {
        ensurecanMoveTo(OrderStatus.DELIVERED);
        this.status = OrderStatus.DELIVERED;
    }
    public double cancel(){
       

        ensurecanMoveTo(OrderStatus.CANCELLED);
        OrderStatus previousStatus = this.status;
        this.status = OrderStatus.CANCELLED;

        if (previousStatus == OrderStatus.PAID) {
            return calculateTotal(); // استرداد قيمة المنتجات فقط دون الرسوم
        }
        return 0.00;
    }

        
        
}
    
    
    
    
    
    
    
    
    
    
    
    

