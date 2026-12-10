package com.practice.lab.modules.corejava.inheritance;

public class InheritanceMain {

    // Java does not support multiple inheritance of classes.
    // e.g. Camera, Phone, and MusicPlayer are three parent classes.
    // class SmartPhone extends Camera, Phone, MusicPlayer {} // Compilation error
    // If all three parent classes define on(), which implementation should SmartPhone.on() execute?
    // This creates method ambiguity, one of the reasons Java prohibits multiple class inheritance.
    // Solution: Implement multiple interfaces and override conflicting default methods.
    // Refer to: modules.corejava.interfaces
    static void main() {
        System.out.println("----------------------- Single Inheritance -----------------------");
        SingleInheritance car = new SingleInheritance("BMW", "Black");

        car.setSpeed(120);     // Inherited setter
        car.setColor("White"); // Child class setter

        System.out.println("Brand: " + car.getBrand());
        System.out.println("Speed: " + car.getSpeed());
        System.out.println("Color: " + car.getColor());

        System.out.println("\n\n----------------------- Multi-Level Inheritance -----------------------");

        MultilevelInheritance mCar = new MultilevelInheritance("BMW", 4, "M5 Competition");

        // Vehicle Class Method
        mCar.setSpeed(200);

        System.out.println("Brand: " + mCar.getBrand());
        System.out.println("Speed: " + mCar.getSpeed());

        // Car Class Method
        System.out.println("Doors: " + mCar.getNumberOfDoors());

        // SportsCar / MultilevelInheritance Class Method
        System.out.println("Model: " + mCar.getModel());


        System.out.println("\n\n----------------------- Multi-Level Inheritance -----------------------");

        Developer dev = new Developer("Aryan", 650000.00, "Java");
        dev.displayDevelopersDetails();

        Manager man = new Manager("Mr. Aryan", 700000.00, 15);
        man.displayManagersDetails();

        Designer des = new Designer("Clay", 65000.00, "Figma");
        des.displayDesignersDetails();

    }
}
