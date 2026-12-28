/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

/**
 *
 * @author Ahmed abdelhafez
 */
public class CashOnDelivery implements PaymentMethod {

    @Override
    public String getName() {
        return "cash on delivery";
    }

    @Override
    public double calculateFee(double orderTotal) {
        
        return 25.00;
    }

    @Override
    public boolean pay(double amount) {
        
        if(amount<=5000){
            return true;
        }else{
            return false;
        }
            
    }
    
}
