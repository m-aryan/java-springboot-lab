package com.practice.lab.modules.corejava.multithreadingbasics.simpleexample;

public class WithoutMultiThreading {
    static void main() {
        long startTime = System.currentTimeMillis();
        // Task 1
        long sum = 0;
        for (int i = 0; i <= 1000000000; i++) {
            sum += i;
        }
        System.out.println("Sum: " + sum);

        // Task 2
        int count = 0;
        for (int i = 1; i <= 500000000; i++) {
            if (i % 10 == 7) {
                count++;
            }
        }
        System.out.println("Count of numbers ending in 7: " + count);

        System.out.println("Time taken: " + (System.currentTimeMillis() - startTime) + " ms");
    }
}


// Since Task 1 and Task 2 are independent we can use Threads

// OUTPUT:
// Sum: 500000000500000000
// Count of numbers ending in 7: 50000000
// Time taken: 1634 ms
//
// Process finished with exit code 0