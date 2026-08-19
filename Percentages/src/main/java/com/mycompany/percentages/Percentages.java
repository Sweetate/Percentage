/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author 25032541
 */
public class Percentages {
    public static void main(String[] args) {
        
        double num1 = 2.0;
        double num2 = 5.0;
        
        
        System.out.println("First call - original order:");
        computePercent(num1, num2);
        
        
        System.out.println("\nSecond call - reversed order:");
        computePercent(num2, num1);
    }
    
    public static void computePercent(double first, double second) {
        
        double percentage = (first / second) * 100;
        
        
        System.out.println(first + " is " + percentage + " percent of " + second + ".");
    }
 }