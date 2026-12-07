package com.practice.lab.modules.corejava.classesnobjects;

public class CarsMain {
    static void main() {
        Car myCar = new Car();
        myCar.color = "red";
        myCar.type = "sedan";
        myCar.speed = 98;

        myCar.drive();
    }
}
