/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

/**
 *
 * @author Ahmed abdelhafez
 */
public class BulkProduct extends Product {
   
    private final int bulkThreshold;
    
    private final double discountParcent;
    

    public BulkProduct(String id, String name, double basePrice,int bulkThreshold,double discountParcent) {
        super(id, name, basePrice);
        if(bulkThreshold<2){
            System.out.println("bulkThreshold must be at least 2");
        }
        if (discountParcent<=0 || discountParcent>50){
            System.out.println("discountParcent must be greater than 0 and at most 50");
        }
        this.bulkThreshold=bulkThreshold;
        this.discountParcent=discountParcent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
          validateQuntity(quantity); 
          double total=getBasePrice()*quantity;
if(quantity>=bulkThreshold){
    total=total-(total*(discountParcent/100.0));
 
}
   return total;     
        
    }

    @Override
    public String getPricingNote() {
        
         String percentText;

    
    if (discountParcent % 1 == 0) {
        percentText = String.valueOf((int) discountParcent);
    } else {
        
        percentText = String.valueOf(discountParcent);
    }

    return percentText + "% off when buying " + bulkThreshold + " or more";
        
        
    }
    
    
    
    
}
