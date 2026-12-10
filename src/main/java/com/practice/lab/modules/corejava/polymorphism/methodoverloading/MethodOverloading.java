package com.practice.lab.modules.corejava.polymorphism.methodoverloading;

// Method Overloading is also called as Compile Time Polymorphism
// Multiple Methods with same name but different arguments list
// Java enables the right method depending upon the arguments passed to it

import java.util.Scanner;

class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}


public class MethodOverloading {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.println("Enter Value for Number 1 : ");
        int num1 = sc.nextInt();

        System.out.println("Enter Value for Number 2 : ");
        int num2 = sc.nextInt();

        System.out.println("Want to add 3 numbers? \n 1. Yes\n 2. Add two Numbers");
        int choice = sc.nextInt();


        switch (choice) {
            case 1:
                System.out.println("Enter Value for Number 3 : ");
                int num3 = sc.nextInt();

                int threeValue = calc.add(num1, num2, num3);

                System.out.println("Sum of two given numbers is : " + threeValue);
                break;

            case 2:
                int twoValue = calc.add(num1, num2);

                System.out.println("Sum of two given numbers is : " + twoValue);
                break;

            default:
                System.out.println("Invalid Choice! Please Start Again");
                break;
        }

        sc.close();
    }
}
