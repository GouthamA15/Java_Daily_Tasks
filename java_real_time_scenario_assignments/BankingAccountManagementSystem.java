package com.Java_Daily_Tasks.java_real_time_scenario_assignments;

class Account {
    long accNumber;
    String accHolderName;
    double balance;

    Account(long accNumber, String accHolderName, double balance) {
        this.accNumber = accNumber;
        this.accHolderName = accHolderName;
        this.balance = balance;

        if(this.balance < 1000)
            System.out.println("Warning, Maintain Minimum Balance of 1,000/-, Deposit: "+(1000 - this.balance)+" Now");
    }

    public void deposit(double balance) {
        this.balance = this.balance + balance;
    }

    public void withdraw(double amount) {
        System.out.println("Withdrawing Amount: "+amount);
        if(this.balance < amount)
            System.out.println("Insufficient Amount,  Available Balance: "+this.balance);
        else
            this.balance -= amount;
    }

    public void accInfo() {
        System.out.println("Account Number: "+accNumber);
        System.out.println("Account Holder Name: "+accHolderName);
        System.out.println("Available Balance: "+balance);
    }
}



public class BankingAccountManagementSystem {
    static void main() {
        Account acc1 = new Account(9992828283L, "Goutham", 600);

        acc1.deposit(400);
        acc1.accInfo();
        acc1.withdraw(1100);
    }
}
