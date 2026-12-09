package com.practice.lab.modules.corejava.inheritance;

/*
    |-------------------------------------------------------|
    |       Vehicle2 (Base Class || Grand Parent Class)     |
    |                            |                          |
    |                            |                          |
    |        Car2 (Intermediate Class || Parent Class)      |
    |                            |                          |
    |                            |                          |
    |         SportsCar (Derived Class || Child Class)      |
    |-------------------------------------------------------|
*/

// Vehicle Class
class Vehicle2 {
    private final String brand;
    private int newSpeed;

    public Vehicle2(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return newSpeed;
    }

    public void setSpeed(int newSpeed) {
        if (newSpeed >= 0) {
            this.newSpeed = newSpeed;
        } else {
            System.out.println("Invalid Speed");
        }
    }
}


// Car Class
class Car2 extends Vehicle2 {
    private final int numberOfDoors;

    public Car2(String brand, int numberOfDoors) {
        super(brand);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

}

// Equivalent to SportsCar Class
public class MultilevelInheritance extends Car2 {
    private final String model;

    public MultilevelInheritance(String brand, int numberOfDoors, String model) {
        super(brand, numberOfDoors);
        this.model = model;
    }

    public String getModel() {
        return model;
    }
}
