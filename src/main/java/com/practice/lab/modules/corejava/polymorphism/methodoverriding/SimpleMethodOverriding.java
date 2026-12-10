package com.practice.lab.modules.corejava.polymorphism.methodoverriding;

// Method Overriding is also called as Runtime-Polymorphism
// It is also called as Dynamic Polymorphism


class Animal {
    public void sound() {
        System.out.println("Animal makes different sounds!");
    }
}

class Dog extends Animal {
    public void sound() {
        System.out.println("Dog : Barks");
    }
}

class Cat extends Animal {
    public void sound() {
        System.out.println("Cat : Meow");
    }
}

public class SimpleMethodOverriding {
    static void main() {

        Animal animal = new Animal();
        Animal animal1 = new Dog();
        Animal animal2 = new Cat();

        animal.sound();
        animal1.sound();
        animal2.sound();

    }
}


/*
OUTPUT:

Animal makes different sounds!
Dog : Barks
Cat : Meow

Process finished with exit code 0

*/