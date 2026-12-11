package com.practice.lab.modules.corejava.abstraction;


// This is a simple example to understand Abstraction. A complex example is
// com/practice/lab/modules/corejava/polymorphism/methodoverriding/ComplexMethodOverriding.java

public class AbstractionMain {
    static void main() {
        System.out.println("\n\n------------------------------- DOG -------------------------------");
        System.out.println("------------------ Override Concrete Method (✔) ------------------");
        Dog dog = new Dog();
        dog.sayHello();
        dog.sleep();

        System.out.println("\n\n------------------------------- CAT -------------------------------");
        System.out.println("------------------ Override Concrete Method (✘) ------------------");
        Cat cat = new Cat();
        cat.sayHello();
        cat.sleep();
    }
}

abstract class Animal {
    abstract void sayHello();

    void sleep() {
        System.out.println("zzz...");
    }
}

class Cat extends Animal {

    @Override
    void sayHello() {
        System.out.println("Meow Meow");
    }
}


class Dog extends Animal {
    @Override
    void sayHello() {
        System.out.println("Woof Woof");
    }

    @Override
    void sleep() {
        System.out.println("Woof Sleep");
    }
}

