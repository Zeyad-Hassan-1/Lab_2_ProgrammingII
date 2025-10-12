/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2.lab2_p3;

import com.mycompany.lab2.lab2_p4.Invoice;
import java.util.Scanner;

/**
 *
 * @author zeyad
 */
public class Lab2_p3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account 1 data:");
        System.out.print("Invoice number: ");
        int invoiceNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Customer name: ");
        String customerName = sc.nextLine();
        System.out.print("Number of elements: ");
        int numOfElements = sc.nextInt();
        System.out.print("Prices: ");
        sc.nextLine();
        String pricesTextLine = sc.nextLine().replace(" ","");
        String[] pricesArray = pricesTextLine.split(",");
        double[] prices = new double[numOfElements];
        for (int i = 0; i < numOfElements; i++) {
            prices[i] = Double.parseDouble(pricesArray[i]);
        }
        Invoice invoiceOne = new Invoice(invoiceNumber, customerName, prices);
        
        System.out.println("Enter account 2 data:");
        System.out.print("Invoice number: ");
        int invoiceNumber2 = sc.nextInt();
        System.out.print("Customer name: ");
        sc.nextLine();
        String customerName2 = sc.nextLine();
        System.out.print("Number of elements: ");
        int numOfElements2 = sc.nextInt();
        System.out.print("Prices: ");
        sc.nextLine();
        String pricesTextLine2 = sc.nextLine().replace(" ","");
        sc.close();
        String[] pricesArray2 = pricesTextLine2.split(",");
        double[] prices2 = new double[numOfElements2];
        for (int i = 0; i < numOfElements2; i++) {
            prices2[i] = Double.parseDouble(pricesArray2[i]);
        }
        Invoice invoiceTwo = new Invoice(invoiceNumber2, customerName2, prices2);
        
        System.out.println("The data of the first account:");
        invoiceOne.report();
        System.out.println("The data of the second account:");
        invoiceTwo.report();
    }
}
