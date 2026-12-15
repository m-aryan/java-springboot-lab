package com.practice.lab.modules.corejava.interfaces.complexexample;

public class PaymentMain {
    static void main() {
        // Credit Card
        CreditCardPayment creditCardPayment = new CreditCardPayment("TXN00232", 5000.00);
        System.out.println("\n\n------------------------------------- New Payment Method -------------------------------------");
        creditCardPayment.showPaymentDetails();
        creditCardPayment.processPayment();
        creditCardPayment.processRefund();
        creditCardPayment.sendNotification();


        // UPI
        UPIPayment upiPayment = new UPIPayment("TXN098374", 3498.29);
        System.out.println("\n\n------------------------------------- New Payment Method -------------------------------------");
        upiPayment.showPaymentDetails();
        upiPayment.processPayment();
        upiPayment.processRefund();
        upiPayment.sendNotification();


        // Net Banking
        NetBankingPayment netBankingPayment = new NetBankingPayment("TXN9823", 8923.93);
        System.out.println("\n\n------------------------------------- New Payment Method -------------------------------------");
        netBankingPayment.showPaymentDetails();
        netBankingPayment.processPayment();
        netBankingPayment.sendNotification();
    }
}


/*
OUTPUT:

------------------------------------- New Payment Method -------------------------------------
Transaction Id: TXN00232
Amount: 5000.0
Processing Credit Card Payment...
Refunding Credit Card Payment...
Sending Credit Card payment notification...


------------------------------------- New Payment Method -------------------------------------
Transaction Id: TXN098374
Amount: 3498.29
Processing UPI Payment...
Sending UPI Payment Notification...
Refunding UPI Payment...


------------------------------------- New Payment Method -------------------------------------
Transaction Id: TXN9823
Amount: 8923.93
Processing NetBanking Payment...
Sending NetBanking Notification...

Process finished with exit code 0
*/