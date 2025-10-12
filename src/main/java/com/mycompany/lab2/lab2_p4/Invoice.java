package com.mycompany.lab2.lab2_p4;

/**
 *
 * @author zeyad
 */
public class Invoice {

    private int invoiceNumber;
    private String customerName;
    private double[] prices;
    private double totalCost;

    public Invoice(int invoiceNumber, String customerName, double[] prices) {
        this.totalCost = 0;
        this.invoiceNumber = invoiceNumber;
        this.customerName = customerName;
        this.prices = prices;
        for (double price : this.prices) {
            totalCost += price;
        }
    }

    public void report() {
        System.out.println("Account number: " + this.invoiceNumber);
        System.out.println("Name: " + this.customerName);
        System.out.println("Total cost: " + this.totalCost);
        System.out.printf("The total cost after discount = %.2f%n", this.calculateInvoice());
    }

    public double calculateInvoice() {
        int discountRate;

        if (this.totalCost >= 10000) {
            discountRate = 8;
        } else if (this.totalCost >= 8000) {
            discountRate = 6;
        } else if (this.totalCost >= 5000) {
            discountRate = 4;
        } else if (this.totalCost >= 1000) {
            discountRate = 1;
        } else {
            discountRate = 0;
        }

        return this.totalCost - this.totalCost * (discountRate / 100.0);
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getInvoiceNumber() {
        return invoiceNumber;
    }

    public double[] getPrices() {
        return prices;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setInvoiceNumber(int invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public void setPrices(double[] prices) {
        this.prices = prices;
    }

}
