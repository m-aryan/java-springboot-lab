package com.practice.lab.modules.corejava.interfaces.complexexample;

import com.practice.lab.modules.corejava.interfaces.complexexample.interfaces.Notifiable;
import com.practice.lab.modules.corejava.interfaces.complexexample.interfaces.Refundable;

public class UPIPayment extends Payment implements Refundable, Notifiable {

    public UPIPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI Payment...");
    }

    @Override
    public void processRefund() {
        System.out.println("Sending UPI Payment Notification...");
    }

    @Override
    public void sendNotification() {
        System.out.println("Refunding UPI Payment...");
    }
}
