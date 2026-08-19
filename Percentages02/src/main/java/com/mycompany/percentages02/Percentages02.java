/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages02;

/**
 *
 * @author 25032541
 */
import java.util.Scanner;

public class Percentages02 {
    public static void main(String[] args) {
    
        Scanner input = new Scanner(System.in);
        
    
        System.out.print("Enter the first number: ");
        double num1 = input.nextDouble();
        
       
        System.out.print("Enter the second number: ");
        double num2 = input.nextDouble();
        
       
        System.out.println("\nFirst call - original order:");
        computePercent(num1, num2);
        
     
        System.out.println("\nSecond call - reversed order:");
        computePercent(num2, num1);
        
      
        input.close();
    }
    
    public static void computePercent(double first, double second) {
    
        double percentage = (first / second) * 100;
        

        System.out.printf("%.1f is %.1f percent of %.1f.%n", first, percentage, second);
    }
}


