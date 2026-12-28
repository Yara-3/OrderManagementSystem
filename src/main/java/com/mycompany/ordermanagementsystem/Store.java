/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Ahmed abdelhafez
 */
public class Store {
    private final List<Product>catalog;
    private final List<Order>orders;
    private int nextOrderNumber;
    
    
    public Store(){
        this.catalog=new ArrayList<>();
        this.orders=new ArrayList<>();
        this.nextOrderNumber=1001;
        
        //////// Add Catalog
        catalog.add(new RegularProduct("P1", "Wireless Mouse", 350.00)); 
        catalog.add(new BulkProduct("P2", "USB-C Cable", 120.00, 5, 10));
        catalog.add(new FragileProduct("P3", "Glass Vase", 480.00, 30.00));
        catalog.add(new BulkProduct("P4", "Notebook A5", 45.00, 10, 15));
        catalog.add(new RegularProduct("P5", "Desk Lamp", 900.00));
        catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260.00, 20.00));
    }
    public List<Product>getCatalog(){
        
            return Collections.unmodifiableList(catalog);
    }
     public Product findProduct(String productId){
        if(productId==null || productId.trim().isEmpty()){
         throw new IllegalArgumentException("Product not found: " + productId);

        }
        String cleanId=productId.trim();
        for(Product p:catalog){
            if(p.getId().equalsIgnoreCase(cleanId)){
                return p;
            }
        }
              throw new IllegalArgumentException("Product not found: " + cleanId.toUpperCase());

    }
    public Order createOrder(String customerName){
        String newId="ORD-"+nextOrderNumber;
        Order neworder=new Order(newId,customerName);
        orders.add(neworder);
        nextOrderNumber++;
        return neworder;
    }
    public Order findOrder(String orderId){
        if(orderId==null || orderId.trim().isEmpty()){
     throw new IllegalArgumentException("Order not found: " + orderId);

        }
        
        String cleanId=orderId.trim();
        
        
    for (Order o : orders) {
            if (o.getOrderid().equalsIgnoreCase(cleanId)) {
                return o;
            }
        }
        throw new IllegalArgumentException("Order not found: " + cleanId.toUpperCase());
    }

 public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }}

