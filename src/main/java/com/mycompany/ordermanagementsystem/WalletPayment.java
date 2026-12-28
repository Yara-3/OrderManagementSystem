/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

/**
 *
 * @author Ahmed abdelhafez
 */
public class WalletPayment implements PaymentMethod {
    
    private final String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {
       
        if(phoneNumber==null || !phoneNumber.matches("01\\d{9}")){
                        throw new IllegalArgumentException("Phone number must be exactly 11 digits starting with 01.");

        }
        if(balance<0){
      throw new IllegalArgumentException("Wallet balance must be 0 or more.");

        }
        
        
        
        
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }
    
    
    
    

    @Override
    public String getName() {
        return "wallet"+phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0.00;
    }

    @Override
    public boolean pay(double amount) {
        if(balance>=amount){
            balance-=amount;
            return true;
        }
        return false;
    }
    
}
