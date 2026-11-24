package com.Java_Daily_Tasks.java_real_time_scenario_assignments;

import com.basics.SwitchStatements;

class Product {
    int productId;
    String productName;
    double price;
    int quantity;
    double total;
    double discount;
    double discountAmount;
    double totalBill;
    String discountPercentage;

    Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;

        this.total = this.price * this.quantity;

        //Discount Logic
        if(this.total > 1000 && this.total < 5000)
            this.discount = 0.05;
        else if(this.total > 5000 && this.total < 10000)
            this.discount = 0.10;
        else if(this.total > 10000)
            this.discount = 0.15;
        else
            this.discount = 0;

        this.discountAmount = this.total * this.discount;

        //Percentage
        if(discount == 0.05) discountPercentage = "5%";
        else if(discount == 0.10) discountPercentage = "10%";
        else if(discount == 0.15) discountPercentage = "15%";
        else discountPercentage = "0%";



        //Total Bill or Discount amount
        this.totalBill = this.total - this.discountAmount;

    }

    public void displayBill() {
        System.out.println("Product ID: "+productId);
        System.out.println("Product Name: "+productName);
        System.out.println("Price: "+price);
        System.out.println("Quantity: "+quantity);
        System.out.println("Total Amount: "+total);
        System.out.println("Discount: "+discountPercentage);
        System.out.println("Discount Amount: "+discountAmount);
        System.out.println("Final Amount: "+totalBill);
    }

}

public class ECommerceProductBillingSystem {
    static void main() {
        Product p1 = new Product(501, "Laptop Bag", 1200, 5);
        p1.displayBill();
    }
}
