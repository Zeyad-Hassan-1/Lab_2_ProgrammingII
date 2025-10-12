/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab2.lab2_p4;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

/**
 *
 * @author zeyad
 */
public class Lab2_p4 {

    static Scanner sc = new Scanner(System.in);
    private static ArrayList<Invoice> invoices = new ArrayList<>();

    public static void main(String[] args) {
        System.out.print("enter the name of the file to load the data:");
        String fileName = sc.nextLine();
        Invoice[] invoicesArray = readInvoiceDetailsFromFile(fileName);
        invoices.addAll(Arrays.asList(invoicesArray));
        Collections.sort(invoices, (invoice, anotherInvoice) -> Double.compare(anotherInvoice.calculateInvoice(), invoice.calculateInvoice()));
        int numberOfInvoices = invoices.size();
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(numberOfInvoices + "\n");
            for (Invoice invoice : invoices) {
                invoice.report();
                writer.write(invoice.getInvoiceNumber() + "," + invoice.getCustomerName() + "," + invoice.getPrices().length + "," + Arrays.toString(invoice.getPrices()).replace("[", "").replace("]", "").replace(" ", "") + "\n");
            }
        } catch (IOException e) {
            System.out.printf("An exception occurred %s", e.getMessage());
        }
        //write to the file
        System.out.println("Do you want to write new invoice record Y:N ? ");
        String choice = sc.next();
        if ("Y".equals(choice) || "y".equals(choice)) {
            writeToTheFile(fileName);
        }
    }

    public static void writeToTheFile(String fileName) {
        File file = new File(fileName);
        System.out.print("Invoice number: ");
        int invoiceNumber = sc.nextInt();
        System.out.print("Customer name: ");
        sc.nextLine();
        String customerName = sc.nextLine();
        System.out.print("Number of elements: ");
        int numOfElements = sc.nextInt();
        System.out.print("Prices: ");
        sc.nextLine();
        String pricesTextLine = sc.nextLine();
        String[] pricesArray = pricesTextLine.split(", ");
        double[] prices = new double[numOfElements];
        for (int i = 0; i < numOfElements; i++) {
            prices[i] = Double.parseDouble(pricesArray[i]);
        }
        Invoice newInvoice = new Invoice(invoiceNumber, customerName, prices);
        invoices.add(newInvoice);
        Collections.sort(invoices, (invoice, anotherInvoice) -> Double.compare(anotherInvoice.calculateInvoice(), invoice.calculateInvoice()));
        try (FileWriter writer = new FileWriter(file)) {
            int numberOfInvoices = invoices.size();
            writer.write(numberOfInvoices + "\n");
            for (Invoice invoice : invoices) {
                writer.write(invoice.getInvoiceNumber() + "," + invoice.getCustomerName() + "," + invoice.getPrices().length + "," + Arrays.toString(invoice.getPrices()).replace("[", "").replace("]", "").replace(" ", "") + "\n");
            }
        } catch (IOException e) {
            System.out.printf("An exception occurred %s", e.getMessage());
        }
    }

    public static Invoice[] readInvoiceDetailsFromFile(String fileName) {
        File file = new File(fileName);

        try (Scanner scanner = new Scanner(file)) {
            int numberOfInvoices = Integer.parseInt(scanner.nextLine());
            Invoice[] invoiceData = new Invoice[numberOfInvoices];
            int j = 0;
            while (scanner.hasNext() && j < numberOfInvoices) {
                String[] data = scanner.nextLine().split(",");
                String[] pricesTextArray = Arrays.copyOfRange(data, 3, data.length);
                double[] prices = new double[pricesTextArray.length];
                int i = 0;
                for (String price : pricesTextArray) {
                    prices[i] = Double.parseDouble(price);
                    i++;
                }
                invoiceData[j++] = new Invoice(Integer.parseInt(data[0]), data[1], prices);
            }
            return invoiceData;
        } catch (FileNotFoundException e) {
            System.out.println("No file found: " + fileName);
            return null;
        }
    }
}
