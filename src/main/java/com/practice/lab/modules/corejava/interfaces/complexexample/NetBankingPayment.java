package com.practice.lab.modules.corejava.interfaces.complexexample;

import com.practice.lab.modules.corejava.interfaces.complexexample.interfaces.Notifiable;


/*
Notice something important.
- NetBankingPayment does not implement Refundable. Hence, it doesn't need to provide a processRefund() implementation.
- This demonstrates why interfaces are useful. Classes can implement only the capabilities they support.
*/

public class NetBankingPayment extends Payment implements Notifiable {

    public NetBankingPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing NetBanking Payment...");
    }

    @Override
    public void sendNotification() {
        System.out.println("Sending NetBanking Notification...");
    }
}


