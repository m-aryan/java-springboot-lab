package com.practice.lab.modules.corejava.multithreadingbasics;

// synchronized is used while declaring a shared method/resource
// so that even in multithreading only one single thread can use the resource at once

public class SimpleExample extends Thread {
    private Counter counter;

    public SimpleExample(Counter counter) {
        this.counter = counter;
    }

    static void main() {
        Counter counter1 = new Counter();
        SimpleExample t1 = new SimpleExample(counter1);
        SimpleExample t2 = new SimpleExample(counter1);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception _) {
        }

        System.out.println(counter1.getCount());
    }

    @Override
    public void run() {
        for (int i = 0; i <= 10000; i++) {
            counter.increment();
        }
    }

}

class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}