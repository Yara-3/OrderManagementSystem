/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

/**
 *
 * @author Ahmed abdelhafez
 */
public class FragileProduct extends Product{
    private final double packagingfee;

    public FragileProduct(String id, String name, double basePrice,double packagingfee) {
        super(id, name, basePrice);
        if(packagingfee<0){
            System.out.println("packaging must be0 or more");
        }
       this.packagingfee= packagingfee;
    }

    @Override
    public double calculateItemTotal(int quantity) {
       validateQuntity(quantity);
        return (getBasePrice() + packagingfee) * quantity;
    }

    @Override
    public String getPricingNote() {
        
        return String.format("format", packagingfee);
    }
    
    
}
