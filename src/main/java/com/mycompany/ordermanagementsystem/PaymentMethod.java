/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.ordermanagementsystem;

/**
 *
 * @author Ahmed abdelhafez
 */
public interface PaymentMethod {
    String getName();
    
    double calculateFee(double orderTotal);
    boolean pay(double amount);
}
