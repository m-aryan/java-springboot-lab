package com.practice.lab.modules.corejava.interfaces;

// Interface 1
interface Train {
    // Static Method
    static void showRailwayInfo() {
        System.out.println("Welcome to Indian Railways");
    }

    // Default Method
    default void showBookingStatus() {
        System.out.println("Checking train booking status...");
    }

    void bookTicket(String passengerName);

    void cancelTicket(String passengerName);
}


// Interface 2
interface TrainNotification {
    void sendNotification(String passengerName);

    //    Default Method
    default void sendBookingConfirmation() {
        System.out.println("Your train ticket has been booked!");
    }
}


// Class Implementing both the Interfaces --- Indirect Multiple Inheritance
class ExpressTrain implements Train, TrainNotification {


    @Override
    public void sendNotification(String passengerName) {
        System.out.println("Notification sent to " + passengerName);
    }

    // Overriding the default method
    @Override
    public void showBookingStatus() {
        System.out.println("Express Train: Booking is confirmed");
    }

    @Override
    public void bookTicket(String passengerName) {
        System.out.println(passengerName + " booked an Express Train Ticket.");
    }

    @Override
    public void cancelTicket(String passengerName) {
        System.out.println(passengerName + " cancelled the Express Train Ticket.");
    }
}


public class InterfaceMain {
    public static void main() {

        // Calling static method using interface name
        Train.showRailwayInfo();

        System.out.println("-----------------------------------------------------------------");

        // Creating an Object
        ExpressTrain train = new ExpressTrain();

        // Implement abstract methods
        train.bookTicket("Aryan");
        train.cancelTicket("David");
        train.sendNotification("Aryan");

        System.out.println("-----------------------------------------------------------------");

        // Calling Default Method
        // This method is overridden in ExpressTrain
        train.showBookingStatus();

        // Using default method from second interface
        train.sendBookingConfirmation();

    }
}
