package com.practice.lab.modules.corejava.polymorphism.methodoverriding;

// This is same as Simple Runtime Polymorphism, this is just a complex example

// Method Overriding is also called as Runtime-Polymorphism
// It is also called as Dynamic Polymorphism

// This Code can also be used as a Complex Example for
// com/practice/lab/modules/corejava/abstraction/AbstractionMain.java


abstract class Payment {
    private String customerName;

    public Payment(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    protected boolean validateAmount(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid Payment Amount!!!");
            return false;
        }
        return true;
    }

    // Every Child Class Must Implement this Method
    public abstract boolean processPayment(double amount);
}


// UPI Payment
class UPIPayment extends Payment {
    private String upiId;

    public UPIPayment(String customerName, String upiId) {
        super(customerName);
        this.upiId = upiId;
    }

    @Override
    public boolean processPayment(double amount) {
        if (!validateAmount(amount)) {
            return false;
        }

        System.out.println("Processing UPI Payment...");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("UPI Payment Successful!");

        return true;
    }
}

// Card Payment
class CardPayment extends Payment {
    private String cardLastFourDigits;

    public CardPayment(String customerName, String cardLastFourDigits) {
        super(customerName);
        this.cardLastFourDigits = cardLastFourDigits;
    }

    @Override
    public boolean processPayment(double amount) {

        if (!validateAmount(amount)) {
            return false;
        }

        System.out.println("Processing Card Payment...");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Card ending with: " + cardLastFourDigits);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Card Payment Successful!");

        return true;
    }
}

// Net Banking Payment
class NetBankingPayment extends Payment {
    private String bankName;

    public NetBankingPayment(String customerName, String bankName) {
        super(customerName);
        this.bankName = bankName;
    }

    @Override
    public boolean processPayment(double amount) {
        if (!validateAmount(amount)) {
            return false;
        }

        System.out.println("Processing Net Banking Payment...");
        System.out.println("Customer: " + getCustomerName());
        System.out.println("Bank: " + bankName);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Net Banking Payment Successful!");
        return true;
    }
}

// Payment Service
class PaymentService {
    public void makePayment(Payment payment, double amount) {
        System.out.println("\n---------------------------- Starting Payment ----------------------------\n");
        boolean status = payment.processPayment(amount);

        if (status) {
            System.out.println("Order Payment Completed");
        } else {
            System.out.println("Order Payment Failed!!!");
        }
    }
}

public class ComplexMethodOverriding {
    public static void main() {
        PaymentService paymentService = new PaymentService();

        // UPI Payment
        Payment payment1 = new UPIPayment("Aryan", "aryan@upi");
        paymentService.makePayment(payment1, 15900);

        // Card Payment
        Payment payment2 = new CardPayment("Rahul", "4567");
        paymentService.makePayment(payment2, 2500);

        // Net Banking Payment
        Payment payment3 = new NetBankingPayment("Priya", "HDFC Bank");
        paymentService.makePayment(payment3, 5000);
    }
}


/*
OUTPUT:

---------------------------- Starting Payment ----------------------------

Processing UPI Payment...
Customer: Aryan
UPI ID: aryan@upi
Amount: Rs. 15900.0
UPI Payment Successful!
Order Payment Completed

---------------------------- Starting Payment ----------------------------

Processing Card Payment...
Customer: Rahul
Card ending with: 4567
Amount: Rs. 2500.0
Card Payment Successful!
Order Payment Completed

---------------------------- Starting Payment ----------------------------

Processing Net Banking Payment...
Customer: Priya
Bank: HDFC Bank
Amount: Rs. 5000.0
Net Banking Payment Successful!
Order Payment Completed

Process finished with exit code 0
*/