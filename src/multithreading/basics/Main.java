package multithreading.basics;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println(Thread.currentThread().getName()); // main

        // Thread Class
        ThreadClass t1 = new ThreadClass();
        t1.start();

        // Runnable Interface
        RunnableInterface runnableInterface = new RunnableInterface();
        Thread t2 = new Thread(runnableInterface);
        t2.start();
    }
}

// Multithreading

// CPU: Brain of The Computer
// Core: Actual Thing Inside CPU That Executes Tasks. Like 2 Core, 4 Core, Etc.
// Program: Set of Instructions. It Can Be a Software Also Like MS Word, Chrome, etc.
// Process: Instance of A Process

// So When We Start a Program Eg Chrome, Then a Process is Also Instantiated Respective To It.
// Thread: Smallest Unit of Execution Within a Process. Process Can Have Multiple Threads, Sharing Same Resources But Can Run Independently.
// Example: Chrome Process Can Start as a Single Process, But Can Have 5 Tab Opened, For Which 5 Different Threads Will Be Created

// Multitasking: OS Can Run Multiple Tasks or Process. It Occurs on Multi-Core CPU's
// In Single Core, CPU Performs Multiple Tasks by Context Switching, But Works on Only 1 Program at a Time.
