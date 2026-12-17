package com.practice.lab.modules.corejava.multithreadingbasics;


// Check the current thread
public class TestBasic {
    static void main() {
        System.out.println("-------------------------------------- Check the Current Thread --------------------------------------");

        String currentThread = Thread.currentThread().getName();
        System.out.println("The current thread is: " + currentThread);
    }
}
