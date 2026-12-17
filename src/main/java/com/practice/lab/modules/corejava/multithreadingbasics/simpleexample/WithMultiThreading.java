package com.practice.lab.modules.corejava.multithreadingbasics.simpleexample;

public class WithMultiThreading {
    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();

        // Instance for : extends Thread
        NumberCounter thread1 = new NumberCounter();

        // Instance for : implements Runnable
        SumCalculator sumCalculator = new SumCalculator();
        Thread thread2 = new Thread(sumCalculator);

        // Starting both the threads
        thread1.start();
        thread2.start();

        // pausing the main thread for thread1 and thread2 to complete the task
        // since thread1.join() and thread2.join throws exceptions, we will use try-catch
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Time taken: " + (System.currentTimeMillis() - startTime) + " ms");
    }
}


// OUTPUT
//Sum: 500000000500000000
//Count of numbers ending in 7: 50000000
//Time taken: 1166 ms
//
//Process finished with exit code 0