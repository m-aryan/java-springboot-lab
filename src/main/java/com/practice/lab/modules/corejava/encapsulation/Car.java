package com.practice.lab.modules.corejava.encapsulation;

public class Car {
    // This is called as Encapsulation
    // i.e. hiding things which needs to be hidden and extra layer of validation as per business logic
    // in the below code, how setSpeed setter is used to set the value with the help of setter and constructor in main()

    private int speed;
    private String color;


    // Default constructor is called whenever constructor is not created explicitly
    public Car(String color) {
        this.color = color;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
        if (speed < 0) {
            System.out.println("Not Possible");
        } else {
            System.out.println("Cruising at : " + speed);
        }
    }

    void drive() {
        System.out.println("Car is Driving...");
    }
}
