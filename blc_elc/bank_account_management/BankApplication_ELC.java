package com.Java_Daily_Tasks.blc_elc.bank_account_management;

public class BankApplication_ELC {
    static void main() {
        BankAccount_BLC product1 = new BankAccount_BLC();
        BankAccount_BLC product2 = new BankAccount_BLC();

        product1.setAccountNumber(9898982783782l);
        product1.setAccountHolderName("Goutham");
        product1.setBalance(50000);

        product2.setAccountNumber(9898982783222l);
        product2.setAccountHolderName("Prince");
        product2.setBalance(34000);

        System.out.println("Account Number: "+product1.getAccountNumber());
        System.out.println("Account Holder Name: "+product1.getAccountHolderName());
        System.out.println("Balance: "+product1.getBalance());
        System.out.println("==================================================");
        System.out.println("Account Number: "+product2.getAccountNumber());
        System.out.println("Account Holder Name: "+product2.getAccountHolderName());
        System.out.println("Balance: "+product2.getBalance());
    }
}
