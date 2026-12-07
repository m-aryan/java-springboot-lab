package com.practice.lab.modules.corejava.inheritance;

class Vehicle {

    private String brand;
    private int speed;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        if (speed >= 0) {
            this.speed = speed;
        } else {
            System.out.println("Invalid speed");
        }
    }
}

public class SingleInheritance extends Vehicle {

    private String color;

    // The super keyword refers to the immediate parent class.
    // super() calls the parent class constructor.
    // super.variable accesses a parent class variable.
    // super.method() calls a parent class method.
    // Here, super(brand) calls the Vehicle constructor to initialize brand.
    // Note: super cannot directly access private members of the parent class.
    public SingleInheritance(String brand, String color) {
        super(brand);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}