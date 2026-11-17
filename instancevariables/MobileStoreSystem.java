package com.Java_Daily_Tasks.instancevariables;

/*
A mobile store sells different phone models. Each phone has a brand and price, but they are all sold by the same store. Your task:

1. Define a class Mobile with: A static variable storeName (same for all mobiles). Two instance variables brand and price (unique per phone). A method showDetails() to print phone details.

2. In main() , update the store name before creating mobile objects.
 */

public class MobileStoreSystem {
    static String storeName = "Aman Digital's";
    String brand;
    double price;

    public void setModel(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    public void showDetails() {
        System.out.println("Store Name: "+storeName);
        System.out.println("Brand: "+brand);
        System.out.println("Price: "+price);
    }

    static void main() {
        MobileStoreSystem m1 = new MobileStoreSystem();
        MobileStoreSystem m2 = new MobileStoreSystem();

        m1.setModel("Apple", 90000);
        m2.setModel("Samsung", 100000);

        m1.showDetails();
        System.out.println("============================");
        m2.showDetails();
    }
}
