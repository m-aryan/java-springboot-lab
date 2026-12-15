package com.practice.lab.modules.corejava.interfaces.complexexample;


/*
Why to declare abstract class?
--> Look at these two variables
        1. transactionId
        2. amount
    Every payment method needs these properties. Instead of declaring them separately in UPI, Net Banking, Credit Card,
    they are declared once in the parent class


Why is processPayment() is declared as abstract method?
--> Each payment method processes payment differently. The parent class defines what must happen i.e. Payment Processing,
    the child define how it happens for each payment method.
*/


public abstract class Payment {
    protected String transactionId;
    protected double amount;

    public Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    // --- Common method to show transaction details ----------
    public void showPaymentDetails() {
        System.out.println("Transaction Id: " + transactionId);
        System.out.println("Amount: " + amount);
    }

    // --- Abstract Methods ----------
    public abstract void processPayment();
}
