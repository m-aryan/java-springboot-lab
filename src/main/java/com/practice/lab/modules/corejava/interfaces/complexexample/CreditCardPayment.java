package com.practice.lab.modules.corejava.interfaces.complexexample;

import com.practice.lab.modules.corejava.interfaces.complexexample.interfaces.Notifiable;
import com.practice.lab.modules.corejava.interfaces.complexexample.interfaces.Refundable;


/*
   Let's understand this line
   > public class CreditCardPayment extends Payment implements Notifiable, Refundable {}

   It means:
   extends Payment: Inherits common properties and behavior
   implements Notifiable: Must implement processRefund()
   implements Refundable: Must implement sendNotification()
*/


public class CreditCardPayment extends Payment implements Notifiable, Refundable {

    public CreditCardPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card Payment...");
    }

    @Override
    public void processRefund() {
        System.out.println("Refunding Credit Card Payment...");
    }

    @Override
    public void sendNotification() {
        System.out.println("Sending Credit Card payment notification...");
    }
}
