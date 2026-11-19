package com.Java_Daily_Tasks.blc_elc.online_shopping_system;

public class ShoppingCart_ELC {
    static void main() {
        Product_BLC product1 = new Product_BLC();
        Product_BLC product2 = new Product_BLC();

        product1.setProductId(1);
        product1.setProductName("Samsung F62");
        product1.setQuantity(1);
        product1.setPrice(24000);

        product2.setProductId(2);
        product2.setProductName("IQOO z9 5g");
        product2.setQuantity(1);
        product2.setPrice(19000);

        System.out.println("Product ID: "+product1.getProductId());
        System.out.println("Product Name: "+product1.getProductName());
        System.out.println("Product Price: "+product1.getPrice());
        System.out.println("Product Quantity: "+product1.getQuantity());
        System.out.println("==================================================");
        System.out.println("Product ID: "+product2.getProductId());
        System.out.println("Product Name: "+product2.getProductName());
        System.out.println("Product Price: "+product2.getPrice());
        System.out.println("Product Quantity: "+product2.getQuantity());
    }
}
