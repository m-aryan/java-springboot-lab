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
        SingleInheritance car = new SingleInheritance("BMW", "Black");

        car.setSpeed(120);     // Inherited setter
        car.setColor("White"); // Child class setter

        System.out.println("Brand: " + car.getBrand());
        System.out.println("Speed: " + car.getSpeed());
        System.out.println("Color: " + car.getColor());
    }
}
