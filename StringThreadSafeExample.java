package com.samples;

public class StringThreadSafeExample {
    public static void main(String[] args) throws InterruptedException {
        String message = "Hello";

        Runnable task = () -> {
            String newMsg = message.concat(" World");
            System.out.println(Thread.currentThread().getName() + " :- " + newMsg);
        };

        // Run multiple threads using the same String
        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

        t1.start();
        t2.start();
        t3.start();
        
        t1.join();
        t2.join();
        t3.join();
        
        System.err.println("Original String "+message);
    }
}