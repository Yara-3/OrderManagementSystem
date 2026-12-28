/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

/**
 *
 * @author Ahmed abdelhafez
 */
public class OrderItem {
    
    private final Product product;
    private int qunatity;

    public OrderItem(Product product, int qunatity) {
        
        if(product==null){
            
            System.out.println("product cannot be null");
        }
        
        if(qunatity<1 || qunatity>50){
            System.out.println("qunatity must be between 1 to 50");
        }
        
        
        this.product = product;
        this.qunatity = qunatity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQunatity() {
        return qunatity;
    }
    
    public double getTotal(){
        return product.calculateItemTotal(qunatity);
    }
    public void increaseQunatity(int extra){
        
        if(extra<1){
       throw new IllegalArgumentException("Extra quantity must be at least 1.");

        }
        if(this.qunatity+extra>50){
            
            
      throw new IllegalArgumentException("Combined quantity cannot exceed 50.");
            
        }
        
        
        
        this.qunatity+=extra;
    }
    
}
